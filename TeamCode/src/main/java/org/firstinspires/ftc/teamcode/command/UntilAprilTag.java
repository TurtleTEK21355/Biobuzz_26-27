package org.firstinspires.ftc.teamcode.command;

import org.firstinspires.ftc.libcode.library.commandsinternal.Command;
import org.firstinspires.ftc.libcode.library.internal.Pose2D;
import org.firstinspires.ftc.libcode.library.internal.telemetry.TelemetryString;
import org.firstinspires.ftc.libcode.library.sensor.localization.Pinpoint;
import org.firstinspires.ftc.libcode.library.sensor.localization.Webcam;

public class UntilAprilTag extends Command {

    Webcam webcam;
    Pinpoint pinpoint;
    public UntilAprilTag(Webcam webcam, Pinpoint pinpoint) {
        this.webcam = webcam;
        this.pinpoint = pinpoint;
    }

    @Override
    public void loop() {
        webcam.updateDetections();
        Pose2D position = webcam.robotGlobalPositionFromTag();
        if (position!=null) pinpoint.setPosition(position);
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