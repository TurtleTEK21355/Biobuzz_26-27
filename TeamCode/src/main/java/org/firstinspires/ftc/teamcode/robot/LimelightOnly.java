package org.firstinspires.ftc.teamcode.robot;

import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.libcode.library.internal.telemetry.TelemetryPasser;
import org.firstinspires.ftc.libcode.library.sensor.localization.LimelightColorBlob;

public class LimelightOnly {
    private LimelightColorBlob limelight;


    public LimelightOnly(LimelightColorBlob webcam) {
        this.limelight = limelight;
    }
    public void telemetry(){
        TelemetryPasser.telemetry.addData("Color Blob Angles: ", limelight.getAnglesOfBlob());
    }


    /**
     * this is for building the robot without having to copypaste this around everywhere
     * use like:
     * robot = StateRobot.build() in init
     * if new parts are added then change this
     *
     * @return the robot
     */
    public static LimelightOnly build(HardwareMap hardwareMap) {
        return new LimelightOnly(new LimelightColorBlob(
                hardwareMap.get(Limelight3A.class, "limelight")
        ));
    }
}
