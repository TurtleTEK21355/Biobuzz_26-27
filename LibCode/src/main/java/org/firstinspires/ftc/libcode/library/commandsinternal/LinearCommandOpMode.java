package org.firstinspires.ftc.libcode.library.commandsinternal;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.libcode.examples.command.TimerCommand;
import org.firstinspires.ftc.libcode.library.internal.telemetry.TelemetryPasser;

public abstract class LinearCommandOpMode extends LinearOpMode {
    protected CommandScheduler commandScheduler = new CommandScheduler();
    protected boolean fallback = false;
    @Override
    public void runOpMode() {
        TelemetryPasser.telemetry = telemetry;
        initialize(); //where you put in commands and configuration
        waitForStart();
        while (!commandScheduler.isCompleted() && !commandScheduler.isCompletedFallback() && opModeIsActive()) {
            commandScheduler.loop();
//            if (!fallback) commandScheduler.loop();
//            else commandScheduler.fallbackLoop();
            TelemetryPasser.telemetry.addLine(commandScheduler.getTelemetry());
            TelemetryPasser.telemetry.update();
            if (commandScheduler.getData("fallback") instanceof Boolean) {
                fallback = (Boolean) commandScheduler.getData("fallback");
            } else {
                fallback = false;
            }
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
