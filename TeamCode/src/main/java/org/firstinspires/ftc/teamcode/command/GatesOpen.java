package org.firstinspires.ftc.teamcode.command;


import org.firstinspires.ftc.libcode.library.commandsinternal.Command;
import org.firstinspires.ftc.teamcode.robot.subsystem.Gate;

public class GatesOpen extends Command {
    Gate gates;
    public GatesOpen(Gate gates) { this.gates = gates; }

    @Override
    public void init() { gates.open(); }

    @Override
    public boolean isCompleted() { return (true); }
}