package org.firstinspires.ftc.teamcode.opmode.test;

//import com.bylazar.configurables.annotations.Configurable;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.libcode.library.internal.telemetry.TelemetryPasser;
import org.firstinspires.ftc.teamcode.robot.LimelightOnly;

//@Configurable
@Disabled
@Autonomous(name= "Limelight Test", group = "test")
public class LimelightTest extends LinearOpMode {
    //Robot Start

    LimelightOnly limelight;

    public void initialize() {
        TelemetryPasser.telemetry = telemetry;
        limelight = LimelightOnly.build(hardwareMap);
    }

    public void runOpMode() {
        initialize();
        waitForStart();
        while(opModeIsActive()) {
            limelight.telemetry();
            telemetry.update();
        }
    }
}
