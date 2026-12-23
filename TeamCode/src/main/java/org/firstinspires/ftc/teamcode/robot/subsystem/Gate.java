package org.firstinspires.ftc.teamcode.robot.subsystem;

import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.teamcode.Constants;

public class Gate {
    private Servo gate;

    private boolean isOpen;
    public Gate(Servo gate) {
        this.gate = gate;
        gate.setDirection(Servo.Direction.REVERSE);

    }
    public Servo getGate() {return gate;}

    public boolean isOpen() {
        return isOpen;
    }
    public void open() {
        gate.setPosition(Constants.gateOpenPosition-0.2);
        isOpen=true;
    }
    public void close() {
        gate.setPosition(Constants.gateClosePosition-0.2);
        isOpen=false;
    }
    public void toggle() {
        if (isOpen) close();
        else        open ();
    }
}
