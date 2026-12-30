package org.firstinspires.ftc.teamcode.command;

import org.firstinspires.ftc.libcode.examples.command.TimerCommand;
import org.firstinspires.ftc.libcode.library.commandsinternal.Command;
import org.firstinspires.ftc.libcode.library.commandsinternal.CommandScheduler;
import org.firstinspires.ftc.teamcode.robot.Sting;

import java.util.Arrays;

public class ShootCommand extends Command {
    protected final CommandScheduler commandScheduler = new CommandScheduler();
    public String dataKey = "SequentialCommand";


    public ShootCommand(Sting robot) {
        commandScheduler.add(new ServoSetPosition(robot.getPollenPusher(), 0.4));
        commandScheduler.add(new FlywheelSetVelocity(robot.getFlywheel(), 220));
        commandScheduler.add(new GatesOpen(robot.getGate()));
        commandScheduler.add(new MotorSetPower(robot.getAugur(), 0.5));
        commandScheduler.add(new MotorSetPower(robot.getIntake(), 0.65));
        commandScheduler.add(new TimerCommand(2500));
        commandScheduler.add(new GatesClose(robot.getGate()));
        commandScheduler.add(new MotorSetPower(robot.getAugur(), 0));
        commandScheduler.add(new MotorSetPower(robot.getIntake(), 0));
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

