package org.firstinspires.ftc.teamcode.opmode.teleop;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.libcode.library.actuator.drivetrain.MechanumDrive;
import org.firstinspires.ftc.libcode.library.internal.telemetry.TelemetryPasser;
import org.firstinspires.ftc.teamcode.robot.Sting;
import org.firstinspires.ftc.teamcode.robot.subsystem.Flywheel;
import org.firstinspires.ftc.teamcode.robot.subsystem.Gates;

@TeleOp(name = "SimpleTeleOp", group = "teleop")
public class SimpleTeleOp extends OpMode {
    private static final double SLOW_DRIVE_SCALE = 0.4;
    private static final double INTAKE_PRESET_POWER = 0.8;
    private static final double FLYWHEEL_PRESET_VELOCITY = 300.0;
    private static final double FLYWHEEL_FINE_STEP = 50.0;
    private static final double FLYWHEEL_COARSE_STEP = 200.0;
    private static final double AUGUR_TRIGGER_DIVISOR = 2.5;
    private static final double STICK_DEADZONE = 0.05;

    private MechanumDrive drivetrain;
    private Flywheel flywheelPollen;
    private Flywheel flywheelNectar;
    private Gates gates;
    private DcMotor intake;
    private DcMotor augur;

    private double pollenTargetVelocity = 0.0;
    private double nectarTargetVelocity = 0.0;
    private boolean intakeLatched = false;

    @Override
    public void init() {
        TelemetryPasser.telemetry = telemetry;

        // Build all non-sensor mechanisms using Sting's hardware names and motor directions
        flywheelPollen = new Flywheel(hardwareMap.get(DcMotorEx.class, Sting.StingHardwareName.FLYWHEELPOLLEN.getName()));
        flywheelPollen.setDirection(DcMotorSimple.Direction.REVERSE);

        flywheelNectar = new Flywheel(hardwareMap.get(DcMotorEx.class, Sting.StingHardwareName.FLYWHEELNECTAR.getName()));

        gates = new Gates(
                hardwareMap.get(Servo.class, Sting.StingHardwareName.GATEPOLLEN.getName()),
                hardwareMap.get(Servo.class, Sting.StingHardwareName.GATENECTAR.getName())
        );

        augur = hardwareMap.get(DcMotor.class, Sting.StingHardwareName.AUGUR.getName());
        augur.setDirection(DcMotorSimple.Direction.REVERSE);

        drivetrain = new MechanumDrive(
                hardwareMap.get(DcMotor.class, Sting.StingHardwareName.FRONTLEFTDT.getName()),
                hardwareMap.get(DcMotor.class, Sting.StingHardwareName.FRONTRIGHTDT.getName()),
                hardwareMap.get(DcMotor.class, Sting.StingHardwareName.BACKLEFTDT.getName()),
                hardwareMap.get(DcMotor.class, Sting.StingHardwareName.BACKRIGHTDT.getName())
        );

        intake = hardwareMap.get(DcMotor.class, Sting.StingHardwareName.INTAKE.getName());

        telemetry.addLine("=== SimpleTeleOp Ready (No Sensors) ===");
        telemetry.addLine("Gamepad 1 (Driver):");
        telemetry.addLine("  Left Stick: Drive / Strafe | Right Stick X: Turn");
        telemetry.addLine("  Left Bumper (hold): Slow Drive (40%)");
        telemetry.addLine("  Right/Left Trigger: Intake Forward / Reverse");
        telemetry.addLine("  Right Bumper (hold) / A (toggle): Intake 80%");
        telemetry.addLine("Gamepad 2 (Mechanisms):");
        telemetry.addLine("  Left Stick Y: Augur Fwd/Rev | R/L Trigger: Augur Slow");
        telemetry.addLine("  D-Pad Up/Down (+/-50), Right/Left (+/-200): Nectar Flywheel");
        telemetry.addLine("  Y/A (+/-50), X/B (+/-200): Pollen Flywheel");
        telemetry.addLine("  Left Bumper: Toggle Both Flywheels (0 <-> 300 deg/s)");
        telemetry.addLine("  Right Bumper: Toggle Gates Open/Close");
        telemetry.update();
    }

    @Override
    public void start() {
        gates.close();
    }

    @Override
    public void loop() {
        // --- Gamepad 1: Drivetrain & Intake ---
        double driveScale = gamepad1.left_bumper ? SLOW_DRIVE_SCALE : 1.0;
        double driveY = applyDeadzone(-gamepad1.left_stick_y) * driveScale;
        double driveX = applyDeadzone(gamepad1.left_stick_x) * driveScale;
        double driveH = applyDeadzone(gamepad1.right_stick_x) * driveScale;
        drivetrain.control(driveY, driveX, driveH);

        if (gamepad1.aWasPressed()) {
            intakeLatched = !intakeLatched;
        }
        double intakeTriggerPower = gamepad1.right_trigger - gamepad1.left_trigger;
        double intakePower;
        if (Math.abs(intakeTriggerPower) > STICK_DEADZONE) {
            intakePower = intakeTriggerPower;
        } else if (gamepad1.right_bumper || intakeLatched) {
            intakePower = INTAKE_PRESET_POWER;
        } else {
            intakePower = 0.0;
        }
        intake.setPower(intakePower);

        // --- Gamepad 2: Augur, Flywheels & Gates ---
        double augurStick = applyDeadzone(-gamepad2.left_stick_y);
        double augurTrigger = (gamepad2.right_trigger - gamepad2.left_trigger) / AUGUR_TRIGGER_DIVISOR;
        double augurPower = (Math.abs(augurStick) > 0.0) ? augurStick : augurTrigger;
        augur.setPower(augurPower);

        if (gamepad2.dpadUpWasPressed()) {
            nectarTargetVelocity += FLYWHEEL_FINE_STEP;
        }
        if (gamepad2.dpadDownWasPressed()) {
            nectarTargetVelocity -= FLYWHEEL_FINE_STEP;
        }
        if (gamepad2.dpadRightWasPressed()) {
            nectarTargetVelocity += FLYWHEEL_COARSE_STEP;
        }
        if (gamepad2.dpadLeftWasPressed()) {
            nectarTargetVelocity -= FLYWHEEL_COARSE_STEP;
        }

        if (gamepad2.yWasPressed()) {
            pollenTargetVelocity += FLYWHEEL_FINE_STEP;
        }
        if (gamepad2.aWasPressed()) {
            pollenTargetVelocity -= FLYWHEEL_FINE_STEP;
        }
        if (gamepad2.xWasPressed()) {
            pollenTargetVelocity += FLYWHEEL_COARSE_STEP;
        }
        if (gamepad2.bWasPressed()) {
            pollenTargetVelocity -= FLYWHEEL_COARSE_STEP;
        }

        if (gamepad2.leftBumperWasPressed()) {
            if (pollenTargetVelocity != 0.0 || nectarTargetVelocity != 0.0) {
                pollenTargetVelocity = 0.0;
                nectarTargetVelocity = 0.0;
            } else {
                pollenTargetVelocity = FLYWHEEL_PRESET_VELOCITY;
                nectarTargetVelocity = FLYWHEEL_PRESET_VELOCITY;
            }
        }

        flywheelPollen.setVelocity(pollenTargetVelocity);
        flywheelNectar.setVelocity(nectarTargetVelocity);

        if (gamepad2.rightBumperWasPressed()) {
            gates.toggle();
        }

        // --- Telemetry ---
        telemetry.addData("Drive Slow Mode", gamepad1.left_bumper);
        drivetrain.powerTelemetry();
        telemetry.addData("Intake Power", "%.2f (Latched: %b)", intakePower, intakeLatched);
        telemetry.addData("Augur Power", "%.2f", augurPower);
        telemetry.addData("Gates", gates.isOpen() ? "OPEN" : "CLOSED");
        telemetry.addData("Pollen Flywheel (deg/s)", "Target: %.0f | Actual: %.1f | Power: %.2f",
                pollenTargetVelocity, flywheelPollen.getVelocity(), flywheelPollen.getPower());
        telemetry.addData("Nectar Flywheel (deg/s)", "Target: %.0f | Actual: %.1f | Power: %.2f",
                nectarTargetVelocity, flywheelNectar.getVelocity(), flywheelNectar.getPower());
        telemetry.update();
    }

    @Override
    public void stop() {
        drivetrain.control(0, 0, 0);
        intake.setPower(0);
        augur.setPower(0);
        flywheelPollen.setVelocity(0);
        flywheelNectar.setVelocity(0);
    }

    private double applyDeadzone(double value) {
        return Math.abs(value) < STICK_DEADZONE ? 0.0 : value;
    }
}
