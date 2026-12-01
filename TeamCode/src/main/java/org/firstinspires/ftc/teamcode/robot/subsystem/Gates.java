package org.firstinspires.ftc.teamcode.robot.subsystem;

import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.teamcode.Constants;

public class Gates {
    private Servo pollen;
    private Servo nectar;

    private boolean isOpen;
    public Gates(Servo pollen, Servo nectar) {
        this.pollen = pollen;
        this.nectar = nectar;
        pollen.setDirection(Servo.Direction.REVERSE);
    }

    public boolean isOpen() {
        return isOpen;
    }

    public double getPollenPosition() {
        return pollen.getPosition();
    }

    public double getNectarPosition() {
        return nectar.getPosition();
    }
    public void open() {
        pollen.setPosition(1);
        nectar.setPosition(Constants.gateOpenPosition);
        isOpen=true;
    }
    public void close() {
        pollen.setPosition(0);
        nectar.setPosition(Constants.gateClosePosition);
        isOpen=false;
    }
    public void toggle() {
        if (isOpen) {close(); isOpen=false;}
        else        {open();  isOpen=true;}
    }
}
