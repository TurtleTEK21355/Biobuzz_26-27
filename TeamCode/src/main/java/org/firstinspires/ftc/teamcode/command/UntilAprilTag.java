package org.firstinspires.ftc.teamcode.command;

import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.libcode.library.commandsinternal.Command;
import org.firstinspires.ftc.libcode.library.internal.Pose2D;
import org.firstinspires.ftc.libcode.library.internal.telemetry.TelemetryString;
import org.firstinspires.ftc.libcode.library.sensor.localization.Pinpoint;
import org.firstinspires.ftc.libcode.library.sensor.localization.Webcam;

public class UntilAprilTag extends Command {

    Webcam webcam;
    Pinpoint pinpoint;
    ElapsedTime timer;
    int maximumWait;
    public UntilAprilTag(Webcam webcam, Pinpoint pinpoint, int maximumWait) {
        this.webcam = webcam;
        this.pinpoint = pinpoint;
        this.maximumWait = maximumWait;
        timer = new ElapsedTime();
    }

    @Override
    public void init() {
        dataKey = "fallback";
        data = false;
        timer.reset();
    }

    @Override
    public void loop() {
        webcam.updateDetections();
        if (timer.milliseconds()>maximumWait) {
            data = true;
        } 
    }

    @Override
    public String telemetry() {
        TelemetryString string = new TelemetryString();
        //string.addData("label", var);
        return string.toString();
    }

    @Override
    public boolean isCompleted() {
        return (webcam.detectionExists());

    }

}