//package org.firstinspires.ftc.teamcode.opmode.auto.pid;
//
////import com.bylazar.configurables.annotations.Configurable;
//
//import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
//
//import org.firstinspires.ftc.libcode.examples.command.MovePIDCommand;
//import org.firstinspires.ftc.libcode.examples.command.MovePIDHoldTimeCommand;
//import org.firstinspires.ftc.libcode.examples.command.TimerCommand;
//import org.firstinspires.ftc.libcode.library.commandsinternal.LinearCommandOpMode;
//import org.firstinspires.ftc.libcode.library.internal.Pose2D;
//import org.firstinspires.ftc.libcode.library.internal.telemetry.TelemetryPasser;
//import org.firstinspires.ftc.teamcode.command.*;
//import org.firstinspires.ftc.teamcode.command.test.Check;
//import org.firstinspires.ftc.teamcode.command.test.EnableFallback;
//import org.firstinspires.ftc.teamcode.robot.Sting;
//
////@Configurable
//@Autonomous(name= "Shoot Path", group = "1")
//public class TestFallback extends LinearCommandOpMode {
//    //Robot Start
//
//    Sting robot;
//    Pose2D tolerance = new Pose2D(1.5,1.5,10);
//
//    @Override
//    public void initialize() {
//        TelemetryPasser.telemetry = telemetry;
//        robot = Sting.build(hardwareMap);
//        sleep(500);
//        robot.getPinpoint().setPosition(new Pose2D(48, 9, 180));
//        sleep(300);
//        robot.getPinpoint().positionTelemetry();
//        telemetry.update();
//        commands();
//    }
//
//    public void commands () {
//        addCommand(new EnableFallback());
//
//        fallbackCommands();
//    }
//
//    public void fallbackCommands(){
//        addFallbackCommand(new Check());
//    }
//
//    @Override
//    public void runOpMode() {
//        super.runOpMode();
//    }
//
//    @Override
//    public void cleanup() {
//
//    }
//}
//
