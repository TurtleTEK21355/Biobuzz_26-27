package org.firstinspires.ftc.teamcode.opmode.auto;

//import com.bylazar.configurables.annotations.Configurable;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

import org.firstinspires.ftc.libcode.examples.command.MovePIDCommand;
import org.firstinspires.ftc.libcode.examples.command.TimerCommand;
import org.firstinspires.ftc.libcode.library.commandsinternal.LinearCommandOpMode;
import org.firstinspires.ftc.libcode.library.internal.Pose2D;
import org.firstinspires.ftc.libcode.library.internal.telemetry.TelemetryPasser;
import org.firstinspires.ftc.teamcode.command.*;
import org.firstinspires.ftc.teamcode.robot.Sting;

//@Configurable
@Autonomous(name= "Shoot Path", group = "auto")
public class ShootPath extends LinearCommandOpMode {
    //Robot Start

    Sting robot;
    Pose2D tolerance = new Pose2D(1.5,1.5,5);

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
        addCommand(new ServoSetPosition(robot.getPollenPusher(), 0.4));
        addCommand(new FlywheelSetVelocity(robot.getFlywheelPollen(), 230));
        addCommand(new GatesOpen(robot.getGates()));
        addCommand(new MotorSetPower(robot.getAugur(), 0.7));
        addCommand(new MotorSetPower(robot.getIntake(), 0.65));

        addCommand(new TimerCommand(4000));
        addCommand(new GatesClose(robot.getGates()));
        addCommand(new MotorSetPower(robot.getAugur(), 0));
        addCommand(new MotorSetPower(robot.getIntake(), 0));


        addCommand(new ServoSetPosition(robot.getPollenPusher(), 0.1));

        addCommand(new MovePIDCommand(new Pose2D(12,12,180), 0.65   , robot.getDrivetrain(), robot.getPinpoint(), tolerance, robot.getIMU()));
        addCommand(new MovePIDCommand(new Pose2D(10,90,180), 0.55, robot.getDrivetrain(), robot.getPinpoint(), tolerance, robot.getIMU()));

    }

    @Override
    public void runOpMode() {
        super.runOpMode();
    }

    @Override
    public void cleanup() {

    }
}
