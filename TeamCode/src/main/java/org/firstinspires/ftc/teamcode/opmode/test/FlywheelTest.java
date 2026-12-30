package org.firstinspires.ftc.teamcode.opmode.test;

//import com.acmerobotics.dashboard.telemetry.MultipleTelemetry;
//import com.bylazar.gamepad.PanelsGamepad;
//import com.bylazar.telemetry.PanelsTelemetry;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.libcode.library.internal.telemetry.TelemetryPasser;
import org.firstinspires.ftc.teamcode.robot.Sting;

@Disabled
@TeleOp(name = "Flywheel Test")
public class FlywheelTest extends LinearOpMode {
    Sting robot;

    @Override
    public void runOpMode() {
        TelemetryPasser.telemetry = telemetry;

        robot = Sting.build(hardwareMap);
        telemetry.update();

        double velocity = 0;
        waitForStart();
        robot.getGate().open();
        while(opModeIsActive()) {
            robot.getDrivetrain().control(-gamepad1.left_stick_y, gamepad1.left_stick_x, gamepad2.left_stick_x);

            robot.setIntakePower(gamepad1.left_trigger);


            if (gamepad1.aWasPressed()) {velocity -= 10;}
            if (gamepad1.yWasPressed()) {velocity += 10;}
            if (gamepad1.bWasPressed()) {velocity -= 200;}
            if (gamepad1.xWasPressed()) {velocity += 200;}

            robot.setFlywheelVelocity(velocity);
            robot.flywheelTelemetry();

            telemetry.update();
        }
    }
}