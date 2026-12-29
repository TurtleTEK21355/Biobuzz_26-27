package org.firstinspires.ftc.libcode.examples.command;

import org.firstinspires.ftc.libcode.library.commandsinternal.Command;
import org.firstinspires.ftc.libcode.library.commandsinternal.CommandScheduler;

import java.util.Arrays;

public class SequentialCommand extends Command {
    protected final CommandScheduler commandScheduler = new CommandScheduler();
    public String dataKey = "SequentialCommand";


    public SequentialCommand(Command... commands) {
        commandScheduler.addAll(Arrays.asList(commands));

    }

    @Override
    public void loop() {
        commandScheduler.loop();

    }

    @Override
    public String telemetry() {
        return commandScheduler.getTelemetry();
    }

    @Override
    public boolean isCompleted() {
        return commandScheduler.isCompleted();
    }
}

