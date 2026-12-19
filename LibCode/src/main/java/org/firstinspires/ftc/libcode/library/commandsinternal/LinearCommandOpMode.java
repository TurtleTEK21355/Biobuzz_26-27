package org.firstinspires.ftc.libcode.library.commandsinternal;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.libcode.library.internal.telemetry.TelemetryPasser;

public abstract class LinearCommandOpMode extends LinearOpMode {
    private CommandScheduler commandScheduler = new CommandScheduler();
    protected boolean fallback = false;
    @Override
    public void runOpMode() {
        TelemetryPasser.telemetry = telemetry;
        initialize(); //where you put in commands and configuration
        waitForStart();
        while (!commandScheduler.isCompleted() && opModeIsActive()) {
            commandScheduler.loop();
            TelemetryPasser.telemetry.addLine(commandScheduler.getTelemetry());
            TelemetryPasser.telemetry.update();
            if (commandScheduler.getData("fallback") instanceof Boolean) {
                if ((Boolean) commandScheduler.getData("fallback")) {
                    commandScheduler.emptyAll();
                    fallback = true;
                }
            }
        }
        cleanup(); //for blackboard or resetting of odometry
    }

    public abstract void initialize();
    public abstract void cleanup();

    public void addCommand(Command command) {
        commandScheduler.add(command);
    }

}
