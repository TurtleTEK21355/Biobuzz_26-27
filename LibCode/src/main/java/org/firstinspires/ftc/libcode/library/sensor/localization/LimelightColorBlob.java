package org.firstinspires.ftc.libcode.library.sensor.localization;

import com.qualcomm.hardware.limelightvision.LLResult;
import com.qualcomm.hardware.limelightvision.LLResultTypes;
import com.qualcomm.hardware.limelightvision.Limelight3A;

import org.firstinspires.ftc.libcode.library.internal.Pose2D;
import org.firstinspires.ftc.libcode.library.internal.math.Coordinate2D;

public class LimelightColorBlob {
    // WIP !!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!
    private Limelight3A limelight;
    public LimelightColorBlob(Limelight3A limelight) {
        this.limelight = limelight;
        limelight.start();
    }

    public LLResult getLatestResult() {
        return limelight.getLatestResult();
    }

    public Coordinate2D getAnglesOfBlob() {
        LLResult result = limelight.getLatestResult();
        if (result.isValid()) {
            double degreesX = 0;
            double degreesY = 0;
            double area = 0;
            for(LLResultTypes.ColorResult llData : result.getColorResults()) {
                if (llData.getTargetArea() > area) {
                    degreesX = llData.getTargetXDegrees();
                    degreesY = llData.getTargetYDegrees();
                    area = llData.getTargetArea();
                }
            }
            if (area != 0) {
                return new Coordinate2D(degreesX, degreesY);
            }
        }
        return null;
    }

}
