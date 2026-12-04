package org.firstinspires.ftc.teamcode.command;


import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.libcode.library.commandsinternal.Command;

public class ServoSetPosition extends Command {
    Servo servo;
    double position;

    public ServoSetPosition(Servo motor, double position) {
        this.servo = motor;
        this.position = position;
    }

    @Override
    public void init() {
        servo.setPosition(position);
    }

    @Override
    public boolean isCompleted() {
        return (true);

    }

}