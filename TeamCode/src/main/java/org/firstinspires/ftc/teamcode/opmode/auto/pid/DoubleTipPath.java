package org.firstinspires.ftc.teamcode.opmode.auto.pid;

//import com.bylazar.configurables.annotations.Configurable;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

import org.firstinspires.ftc.libcode.examples.command.MovePIDCommand;
import org.firstinspires.ftc.libcode.examples.command.MovePIDHoldTimeCommand;
import org.firstinspires.ftc.libcode.examples.command.TimerCommand;
import org.firstinspires.ftc.libcode.library.commandsinternal.LinearCommandOpMode;
import org.firstinspires.ftc.libcode.library.internal.Pose2D;
import org.firstinspires.ftc.libcode.library.internal.telemetry.TelemetryPasser;
import org.firstinspires.ftc.teamcode.command.GatesClose;
import org.firstinspires.ftc.teamcode.command.MotorSetPower;
import org.firstinspires.ftc.teamcode.command.ServoSetPosition;
import org.firstinspires.ftc.teamcode.command.ShootCommand;
import org.firstinspires.ftc.teamcode.command.UntilAprilTag;
import org.firstinspires.ftc.teamcode.robot.Sting;

//@Configurable
@Autonomous(name= "Double Tip Path (TB-Tested)", group = "1")
public class DoubleTipPath extends LinearCommandOpMode {
    Sting robot;
    Pose2D tolerance = new Pose2D(1.5,1.5,10);

    @Override
    public void initialize() {
        TelemetryPasser.telemetry = telemetry;
        robot = Sting.build(hardwareMap);
        sleep(500);
        robot.getPinpoint().setPosition(new Pose2D(48, 9, 180));
        sleep(300);
        robot.getPinpoint().positionTelemetry();
        telemetry.update();
        commands();
    }

    public void commands () {
        addCommand(new ShootCommand(robot));

        addCommand(new MovePIDCommand(new Pose2D(12,12,180), 0.75, robot.getDrivetrain(), robot.getPinpoint(), tolerance, robot.getIMU()));
        addCommand(new MovePIDCommand(new Pose2D(12,12,270), 0.75, robot.getDrivetrain(), robot.getPinpoint(), tolerance, robot.getIMU()));
        addCommand(new MotorSetPower(robot.getIntake(), 0.6));
        addCommand(new MotorSetPower(robot.getAugur(), 0.6));

        addCommand(new MovePIDCommand(new Pose2D(9,9,270), 0.75, robot.getDrivetrain(), robot.getPinpoint(), tolerance, robot.getIMU()));
        addCommand(new MovePIDCommand(new Pose2D(27,57,0), 0.75, robot.getDrivetrain(), robot.getPinpoint(), tolerance, robot.getIMU()));
        addCommand(new MovePIDCommand(new Pose2D(27,106,0), 0.75, robot.getDrivetrain(), robot.getPinpoint(), tolerance, robot.getIMU()));
        addCommand(new MovePIDCommand(new Pose2D(61,106,0), 0.75, robot.getDrivetrain(), robot.getPinpoint(), tolerance, robot.getIMU()));
        addCommand(new MovePIDCommand(new Pose2D(61,132,0), 0.75, robot.getDrivetrain(), robot.getPinpoint(), tolerance, robot.getIMU()));

        addCommand(new ShootCommand(robot));

        addCommand(new MovePIDCommand(new Pose2D(61, 110, 0), 0.65, robot.getDrivetrain(), robot.getPinpoint(), tolerance, robot.getIMU()));
        addCommand(new MovePIDHoldTimeCommand(new Pose2D(44, 110, 0), 1000, 0.65, robot.getDrivetrain(), robot.getPinpoint(), tolerance, robot.getIMU()));
        addCommand(new ServoSetPosition(robot.getPollenPusher(), 1.0));
        addCommand(new TimerCommand(1000));
        addCommand(new MotorSetPower(robot.getIntake(), 0.65));

        addCommand(new MovePIDHoldTimeCommand(new Pose2D(44, 110, 0), 1000, 0.75, robot.getDrivetrain(), robot.getPinpoint(), tolerance, robot.getIMU()));
        addCommand(new ServoSetPosition(robot.getPollenPusher(), 0.4));
        addCommand(new TimerCommand(1000));
        addCommand(new MovePIDCommand(new Pose2D(61, 120, 0), 0.75, robot.getDrivetrain(), robot.getPinpoint(), tolerance, robot.getIMU()));
        addCommand(new MovePIDCommand(new Pose2D(61, 132, 0), 0.75, robot.getDrivetrain(), robot.getPinpoint(), tolerance, robot.getIMU()));

        addCommand(new ServoSetPosition(robot.getPollenPusher(), 0.4));
        addCommand(new MotorSetPower(robot.getAugur(), -0.4));
        addCommand(new ShootCommand(robot));

        addCommand(new MovePIDCommand(new Pose2D(61, 124, 0), 0.75, robot.getDrivetrain(), robot.getPinpoint(), tolerance, robot.getIMU()));

//        --------------------------------------------------------
//
//        addCommand(new MovePIDHoldTimeCommand(new Pose2D(9, 124, 0), 2000, 0.65, robot.getDrivetrain(), robot.getPinpoint(), tolerance, robot.getIMU()));
//        addFallbackCommand(new MotorSetPower(robot.getAugur(), 0));
//        addFallbackCommand(new MotorSetPower(robot.getIntake(), 0));
//        addFallbackCommand(new GatesClose(robot.getGate()));
//        addFallbackCommand(new MovePIDCommand(new Pose2D(61,120,0), 0.65, robot.getDrivetrain(), robot.getPinpoint(), tolerance, robot.getIMU()));
//        addFallbackCommand(new MovePIDHoldTimeCommand(new Pose2D(9,120,0), 2000, 0.65, robot.getDrivetrain(), robot.getPinpoint(), tolerance, robot.getIMU()));

    }

    @Override
    public void runOpMode() {
        super.runOpMode();
    }

    @Override
    public void cleanup() {

    }
}
