package org.firstinspires.ftc.teamcode.command.test;

import org.firstinspires.ftc.libcode.library.commandsinternal.Command;
import org.firstinspires.ftc.libcode.library.internal.telemetry.TelemetryString;

public class EnableFallback extends Command {

    public EnableFallback() {
    }

    @Override
    public void init() {
        dataKey = "fallback";
        data = true;
    }

    @Override
    public void loop() {

    }

    @Override
    public String telemetry() {
        TelemetryString string = new TelemetryString();
        string.addLine("Enabled Fallback");
        return string.toString();
    }

    @Override
    public boolean isCompleted() {
        return (true);
    }

}