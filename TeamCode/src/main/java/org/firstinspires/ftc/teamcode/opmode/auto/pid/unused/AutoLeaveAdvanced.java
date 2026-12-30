package org.firstinspires.ftc.teamcode.opmode.auto.pid.unused;

//import com.bylazar.configurables.annotations.Configurable;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;

import org.firstinspires.ftc.libcode.examples.command.MovePIDCommand;
import org.firstinspires.ftc.libcode.library.commandsinternal.LinearCommandOpMode;
import org.firstinspires.ftc.libcode.library.internal.Pose2D;
import org.firstinspires.ftc.teamcode.robot.Sting;

//@Configurable
@Disabled
@Autonomous(name="YeahThisLeavesButFancy", group = "auto")
public class AutoLeaveAdvanced extends LinearCommandOpMode {
    //Robot Start

    double speed = 0.5;
    Pose2D tolerance = new Pose2D(1.5,1.5,0.2);
    Sting robot;
    @Override
    public void initialize() {
        robot = Sting.build(hardwareMap);
        robot.getPinpoint().setPosition(new Pose2D(56, 9, 90));
        commands();
    }



    //robot.move(56,10,h)
    public void commands () {

        double startX = 56;
        double startY = 9;
        double edge = 10;
        double flowerX = 50; //guess
        double flowerY = 132; //guess
        double shootY = 120;
        //Robot shoots the loaded pollen
        //new Shoot();

        //Robot picks up pollen from the garden
        addCommand(new MovePIDCommand(new Pose2D(edge,startY,0), speed, robot.getDrivetrain(), robot.getPinpoint(), tolerance, robot.getIMU()));

        //Robot moves to the other side
        addCommand(new MovePIDCommand(new Pose2D(36,shootY,270), speed, robot.getDrivetrain(), robot.getPinpoint(), tolerance, robot.getIMU()));
        addCommand(new MovePIDCommand(new Pose2D(startX,shootY,270), speed, robot.getDrivetrain(), robot.getPinpoint(), tolerance, robot.getIMU()));

        //Robot shoots the 4 pollen
        //new Shoot();
        //Robot intakes pollen from closest flower
        addCommand(new MovePIDCommand(new Pose2D(flowerX,flowerY,0), speed, robot.getDrivetrain(), robot.getPinpoint(), tolerance, robot.getIMU()));
        //new IntakeStart();
        //   new IntakeStop();
        addCommand(new MovePIDCommand(new Pose2D(startX,shootY,0), speed, robot.getDrivetrain(), robot.getPinpoint(), tolerance, robot.getIMU()));
        //Robot shoots the 4 pollen
        //new Shoot();

        //Robot parks
        addCommand(new MovePIDCommand(new Pose2D(edge,72,0), speed, robot.getDrivetrain(), robot.getPinpoint(), tolerance, robot.getIMU()));
    }

    @Override
    public void runOpMode() {
        super.runOpMode();
    }

    @Override
    public void cleanup() {

    }
}