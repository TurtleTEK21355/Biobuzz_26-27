package org.firstinspires.ftc.teamcode.opmode.auto.pid;

//import com.bylazar.configurables.annotations.Configurable;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

import org.firstinspires.ftc.libcode.examples.command.MovePIDCommand;
import org.firstinspires.ftc.libcode.examples.command.MovePIDHoldTimeCommand;
import org.firstinspires.ftc.libcode.examples.command.SimultaneousAnyCommand;
import org.firstinspires.ftc.libcode.examples.command.TimerCommand;
import org.firstinspires.ftc.libcode.library.commandsinternal.LinearCommandOpMode;
import org.firstinspires.ftc.libcode.library.internal.Pose2D;
import org.firstinspires.ftc.libcode.library.internal.telemetry.TelemetryPasser;
import org.firstinspires.ftc.teamcode.command.FlywheelSetVelocity;
import org.firstinspires.ftc.teamcode.command.GatesClose;
import org.firstinspires.ftc.teamcode.command.GatesOpen;
import org.firstinspires.ftc.teamcode.command.MotorSetPower;
import org.firstinspires.ftc.teamcode.command.ServoSetPosition;
import org.firstinspires.ftc.teamcode.command.UntilAprilTag;
import org.firstinspires.ftc.teamcode.robot.Sting;

//@Configurable
@Autonomous(name= "Opposite Shoot Path (TB-Tested)", group = "1")
public class OppositeShootPath extends LinearCommandOpMode {
    Sting robot;
    Pose2D tolerance = new Pose2D(1.5,1.5,10);

    @Override
    public void initialize() {
        TelemetryPasser.telemetry = telemetry;
        robot = Sting.build(hardwareMap);
        sleep(500);
        robot.getPinpoint().setPosition(new Pose2D(61, 132, 0));
        sleep(300);
        robot.getPinpoint().positionTelemetry();
        telemetry.update();
        commands();
    }

    public void commands () {
        addCommand(new UntilAprilTag(robot.getWebcam(), robot.getPinpoint(), 15000));
        addCommand(new ServoSetPosition(robot.getPollenPusher(), 0.4));
        addCommand(new FlywheelSetVelocity(robot.getFlywheelPollen(), 220));
        addCommand(new GatesOpen(robot.getGates()));
        addCommand(new MotorSetPower(robot.getAugur(), 0.5));
        addCommand(new MotorSetPower(robot.getIntake(), 0.65));

        addCommand(new TimerCommand(3500));
        addCommand(new GatesClose(robot.getGates()));
        addCommand(new MotorSetPower(robot.getAugur(), 0));
        addCommand(new MotorSetPower(robot.getIntake(), 0));

        addCommand(new MovePIDCommand(new Pose2D(61, 110, 0), 0.65, robot.getDrivetrain(), robot.getPinpoint(), tolerance, robot.getIMU()));
        addCommand(new MovePIDHoldTimeCommand(new Pose2D(44, 110, 0), 1000, 0.65, robot.getDrivetrain(), robot.getPinpoint(), tolerance, robot.getIMU()));
        addCommand(new ServoSetPosition(robot.getPollenPusher(), 1.0));
        addCommand(new TimerCommand(1000));
        addCommand(new MotorSetPower(robot.getIntake(), 0.65));

        addCommand(new SimultaneousAnyCommand(new MovePIDCommand(new Pose2D(44, 126, 0), 0.45, robot.getDrivetrain(), robot.getPinpoint(), tolerance, robot.getIMU()), new TimerCommand(1000)));
        addCommand(new SimultaneousAnyCommand(new MovePIDCommand(new Pose2D(51, 127, 0), 1, robot.getDrivetrain(), robot.getPinpoint(), tolerance, robot.getIMU()), new TimerCommand(750)));
        addCommand(new SimultaneousAnyCommand(new MovePIDCommand(new Pose2D(41, 127, 0), 1, robot.getDrivetrain(), robot.getPinpoint(), tolerance, robot.getIMU()), new TimerCommand(750)));
        addCommand(new SimultaneousAnyCommand(new MovePIDCommand(new Pose2D(51, 127, 0), 1, robot.getDrivetrain(), robot.getPinpoint(), tolerance, robot.getIMU()), new TimerCommand(750)));

        addCommand(new MovePIDHoldTimeCommand(new Pose2D(44, 110, 0), 1000, 0.75, robot.getDrivetrain(), robot.getPinpoint(), tolerance, robot.getIMU()));
        addCommand(new ServoSetPosition(robot.getPollenPusher(), 0.4));
        addCommand(new TimerCommand(1000));
        addCommand(new MovePIDCommand(new Pose2D(61, 120, 0), 0.75, robot.getDrivetrain(), robot.getPinpoint(), tolerance, robot.getIMU()));
        addCommand(new MovePIDCommand(new Pose2D(61, 132, 0), 0.75, robot.getDrivetrain(), robot.getPinpoint(), tolerance, robot.getIMU()));

        addCommand(new ServoSetPosition(robot.getPollenPusher(), 0.4));
        addCommand(new MotorSetPower(robot.getAugur(), -0.4));
        addCommand(new FlywheelSetVelocity(robot.getFlywheelPollen(), 270));
        addCommand(new GatesOpen(robot.getGates()));
        addCommand(new MotorSetPower(robot.getAugur(), 0.5));
        addCommand(new MotorSetPower(robot.getIntake(), 0.8));

        addCommand(new TimerCommand(2500));
        addCommand(new GatesClose(robot.getGates()));
        addCommand(new MotorSetPower(robot.getAugur(), 0));
        addCommand(new MotorSetPower(robot.getIntake(), 0));
        addCommand(new MovePIDCommand(new Pose2D(61, 124, 0), 0.75, robot.getDrivetrain(), robot.getPinpoint(), tolerance, robot.getIMU()));
        addCommand(new MovePIDHoldTimeCommand(new Pose2D(9, 124, 0), 2000, 0.65, robot.getDrivetrain(), robot.getPinpoint(), tolerance, robot.getIMU()));
        addFallbackCommand(new MotorSetPower(robot.getAugur(), 0));
        addFallbackCommand(new MotorSetPower(robot.getIntake(), 0));
        addFallbackCommand(new GatesClose(robot.getGates()));
        addFallbackCommand(new MovePIDCommand(new Pose2D(61,120,0), 0.65, robot.getDrivetrain(), robot.getPinpoint(), tolerance, robot.getIMU()));
        addFallbackCommand(new MovePIDHoldTimeCommand(new Pose2D(9,120,0), 2000, 0.65, robot.getDrivetrain(), robot.getPinpoint(), tolerance, robot.getIMU()));

    }

    @Override
    public void runOpMode() {
        super.runOpMode();
    }

    @Override
    public void cleanup() {

    }
}
