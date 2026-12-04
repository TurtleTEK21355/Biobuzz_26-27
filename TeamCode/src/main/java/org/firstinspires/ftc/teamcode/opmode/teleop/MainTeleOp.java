package org.firstinspires.ftc.teamcode.opmode.teleop;

//import com.bylazar.configurables.annotations.Configurable;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.libcode.examples.command.SimultaneousAllCommand;
import org.firstinspires.ftc.libcode.library.commandsinternal.Command;
import org.firstinspires.ftc.libcode.library.commandsinternal.CommandScheduler;
import org.firstinspires.ftc.libcode.library.internal.Pose2D;
import org.firstinspires.ftc.libcode.library.internal.telemetry.TelemetryPasser;
import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.teamcode.command.FlywheelSetVelocity;
import org.firstinspires.ftc.teamcode.command.GatesOpen;
import org.firstinspires.ftc.teamcode.robot.Sting;

//@Configurable
@TeleOp(name = "The TeleOp", group = "teleop")
public class MainTeleOp extends OpMode {
    protected Sting robot;
    private final CommandScheduler commandScheduler = new CommandScheduler();



    @Override
    public void init() {
        TelemetryPasser.telemetry = telemetry;
        robot = Sting.build(hardwareMap);

        telemetry.addLine("Controls here:\n");
        telemetry.addLine("Controller 1:");
        telemetry.addLine("Drivetrain: Joysticks");
        telemetry.addLine("Intake: Left/Right Bumper (Reverse/Forward)");
        telemetry.addLine("\nController 2:");
        telemetry.addLine("Shoot: Right Bumper");
        telemetry.addLine("Pollen Pusher: Right Trigger");
        telemetry.addLine("Intake: Left/Right Dpad (Reverse/Forward)");
        telemetry.addLine("Reverse Augur: Left Bumper");
        telemetry.addLine("Stop Augur: Up Dpad");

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
        telemetry.addLine("\nFlywheel Velocities:");
        telemetry.addData("Pollen:", robot.getFlywheelPollen().getVelocity());
        telemetry.addData("Nectar:", robot.getFlywheelNectar().getVelocity());
        telemetry.addData("\nPollen Gate Position: ", robot.getGates().getPositionPollen());


        robot.getDrivetrain().fcControl(-gamepad1.left_stick_y, gamepad1.left_stick_x, gamepad1.right_stick_x, robot.getIMU().getRobotYawPitchRollAngles().getYaw(AngleUnit.DEGREES));

        if (gamepad1.right_bumper || gamepad2.dpad_right) robot.getIntake().setPower(0.7);
        else if (gamepad1.left_bumper || gamepad2.dpad_left) robot.getIntake().setPower(-0.7);
        else robot.getIntake().setPower(0);

        robot.getFlywheelNectar().setVelocity(370);
        robot.getFlywheelPollen().setVelocity(270);
        if (gamepad2.right_bumper) {
            if (robot.getFlywheelNectar().getVelocity()>350 && robot.getFlywheelPollen().getVelocity()>250)
                robot.getGates().open();
            robot.getPollenPusher().setPosition(0.3);

        } else {
            robot.getGates().close();
            robot.getPollenPusher().setPosition(gamepad1.right_trigger*0.75+0.25);
        }

        if (gamepad2.left_bumper) {
            robot.getAugur().setPower(-0.7);
        } else if (gamepad2.dpad_up) {
            robot.getAugur().setPower(0);
        } else {
            robot.getAugur().setPower(0.8);
        }
        if (gamepad1.backWasPressed()) {
            robot.getIMU().resetYaw();
        }
        telemetry.update();
    }
}
