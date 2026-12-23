package org.firstinspires.ftc.teamcode.command;


import org.firstinspires.ftc.libcode.library.commandsinternal.Command;
import org.firstinspires.ftc.teamcode.robot.subsystem.Gate;

public class GatesClose extends Command {
    Gate gates;
    public GatesClose(Gate gates) { this.gates = gates; }

    @Override
    public void init() { gates.close(); }

    @Override
    public boolean isCompleted() { return (true); }
}