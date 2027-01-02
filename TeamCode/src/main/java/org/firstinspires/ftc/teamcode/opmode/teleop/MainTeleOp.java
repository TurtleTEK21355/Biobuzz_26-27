package org.firstinspires.ftc.teamcode.opmode.teleop;

//import com.bylazar.configurables.annotations.Configurable;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.libcode.library.commandsinternal.CommandScheduler;
import org.firstinspires.ftc.libcode.library.internal.telemetry.TelemetryPasser;
import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.teamcode.robot.Sting;

//@Configurable
@TeleOp(name = "The TeleOp", group = "1")
public class MainTeleOp extends OpMode {
    protected Sting robot;

    @Override
    public void init() {
        TelemetryPasser.telemetry = telemetry;
        robot = Sting.build(hardwareMap);
        robot.getFlywheel().setPIDFCoefficients(350, 0, 0, 0);
        telemetry.addLine("Controls here:\n");
        telemetry.addLine("Controller 1:");
        telemetry.addLine("Drivetrain: Joysticks");
        telemetry.addLine("Intake: Left/Right Bumper (Reverse/Forward)");
        telemetry.addLine("\nController 2:");
        telemetry.addLine("Shoot: Right Bumper");
        telemetry.addLine("Pollen Pusher: Right Trigger");
        telemetry.addLine("Intake: Left/Right Dpad (Reverse/Forward)");
        telemetry.addLine("Forward Augur: Left Bumper");
        telemetry.addLine("Reverse Augur: Up Dpad");

        telemetry.update();
    }

    @Override
    public void loop() {
        telemetry.addLine("Controls here:\n");
        telemetry.addLine("Controller 1:");
        telemetry.addLine("Drivetrain: Joysticks");
        telemetry.addLine("Intake: Left/Right Bumper (Reverse/Forward)");
        telemetry.addLine("\nController 2:");
        telemetry.addLine("Shoot: Right Bumper");
        telemetry.addLine("Pollen Pusher: Right Trigger");
        telemetry.addLine("Intake: Left/Right Dpad (Reverse/Forward)");
        telemetry.addLine("Reverse Augur: Left Bumper");
        telemetry.addLine("Stop Augur: Up Dpad\n");
        telemetry.addData("Position (Pinpoint)", robot.getPinpoint().getPosition());
        telemetry.addLine("\nFlywheel Velocity:");
        telemetry.addData("Pollen:", robot.getFlywheel().getVelocity());
        telemetry.addData("\nPollen Gate Position: ", robot.getGate().getGate().getPosition());


        robot.getDrivetrain().fcControl(-gamepad1.left_stick_y, gamepad1.left_stick_x, gamepad1.right_stick_x, robot.getIMU().getRobotYawPitchRollAngles().getYaw(AngleUnit.DEGREES));



        robot.getFlywheel().setVelocity(265);
        if (gamepad2.right_bumper) {
            if (robot.getFlywheel().getVelocity()>255)
                robot.getGate().open();
            robot.getAugur().setPower(0.8);
            robot.getIntake().setPower(0.7);
        } else {
            robot.getGate().close();
            robot.getPollenPusher().setPosition(gamepad1.right_trigger*0.55+0.45);
            if (gamepad2.left_bumper) {
                robot.getAugur().setPower(0.8);
            } else if (gamepad2.dpad_up) {
                robot.getAugur().setPower(-0.7);
            } else {
                robot.getAugur().setPower(0);
            }
            if (gamepad1.right_bumper || gamepad2.dpad_right) robot.getIntake().setPower(0.7);
            else if (gamepad1.left_bumper || gamepad2.dpad_left) robot.getIntake().setPower(-0.7);
            else robot.getIntake().setPower(0);
        }

        if (gamepad1.backWasPressed()) robot.getIMU().resetYaw();

        telemetry.update();
    }
}
