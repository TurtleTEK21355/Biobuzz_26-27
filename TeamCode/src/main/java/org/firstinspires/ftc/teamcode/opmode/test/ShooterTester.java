package org.firstinspires.ftc.teamcode.opmode.test;

import com.acmerobotics.dashboard.FtcDashboard;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.libcode.library.internal.telemetry.TelemetryPasser;
import org.firstinspires.ftc.teamcode.robot.Sting;

@TeleOp(name = "Test Shooting", group = "2")
public class ShooterTester extends OpMode {
    protected Sting robot;
    FtcDashboard dashboard;

    @Override
    public void init() {
        dashboard = FtcDashboard.getInstance();
        telemetry = dashboard.getTelemetry();
        TelemetryPasser.telemetry = telemetry;
        robot = Sting.build(hardwareMap);
        robot.getFlywheel().setPIDFCoefficients(350, 0, 0, 0);
    }

    @Override
    public void loop() {
        telemetry.addLine("A to shoot");
        telemetry.addData("Flywheel Velocity (D/S):", robot.getFlywheel().getVelocity());
        telemetry.addData("Flywheel Velocity (RPM):", robot.getFlywheel().getVelocity()/6);
        telemetry.addData("Flywheel PIDF:", robot.getFlywheel().getPIDFCoefficients());


        if (gamepad1.left_bumper) {
            robot.getAugur().setPower(0.8);
            robot.getIntake().setPower(0.7);
            robot.getPollenPusher().setPosition(0.4);
        } else {
            robot.getAugur().setPower(0);
            robot.getIntake().setPower(0);
        }
        robot.getFlywheel().setVelocity(265);

//        if (gamepad1.a) {if (robot.getFlywheel().getVelocity()>255)
            robot.getGate().open();
//    }
//        else robot.getGate().close();

        telemetry.update();
    }
}
