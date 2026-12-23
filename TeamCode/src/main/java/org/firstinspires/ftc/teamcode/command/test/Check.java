package org.firstinspires.ftc.teamcode.command.test;

import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.libcode.library.commandsinternal.Command;
import org.firstinspires.ftc.libcode.library.internal.telemetry.TelemetryString;

public class Check extends Command {
    private ElapsedTime timer = new ElapsedTime();
    private final int milliseconds = 3000;
    public String dataKey = "TimerCommand";


    public Check() {
    }

    @Override
    public void init() {
        timer.reset();
    }

    @Override
    public void loop() {
        data = timer.milliseconds();
    }

    @Override
    public String telemetry() {
        TelemetryString string = new TelemetryString();
        string.addLine("Check command is running.");
        return string.toString();
    }

    @Override
    public boolean isCompleted() {
        return timer.milliseconds() >= milliseconds;
    }

}
