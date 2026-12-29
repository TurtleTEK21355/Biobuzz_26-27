package org.firstinspires.ftc.libcode.library.commandsinternal;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.libcode.examples.command.TimerCommand;
import org.firstinspires.ftc.libcode.library.internal.telemetry.TelemetryPasser;

public abstract class LinearCommandOpMode extends LinearOpMode {
    protected CommandScheduler commandScheduler = new CommandScheduler();
    protected Boolean fallback = false;
    private boolean isCompleted;
    @Override
    public void runOpMode() {
        TelemetryPasser.telemetry = telemetry;
        initialize(); //where you put in commands and configuration
        waitForStart();
        isCompleted=commandScheduler.isCompleted();
        while (!isCompleted && opModeIsActive()) {
            commandScheduler.loop();
            if (!this.fallback) {commandScheduler.loop();}
            else {commandScheduler.fallbackLoop();}

            TelemetryPasser.telemetry.addLine(commandScheduler.getTelemetry());
            TelemetryPasser.telemetry.update();

            Object fallback = commandScheduler.getData("fallback");
            if (fallback!= null && fallback.getClass() == Boolean.class) {this.fallback = (Boolean) fallback;}

            if (!this.fallback){isCompleted=commandScheduler.isCompleted();}
            else {isCompleted=commandScheduler.isCompletedFallback();}
        }
        cleanup(); //for blackboard or resetting of odometry
    }

    public abstract void initialize();
    public abstract void cleanup();

    public void addCommand(Command command) {
        commandScheduler.add(command);
    }
    public void addFallbackCommand(Command command) {
        commandScheduler.addFallback(command);
    }

}
