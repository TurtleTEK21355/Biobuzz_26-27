package org.firstinspires.ftc.teamcode.robot.subsystem;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.PIDCoefficients;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;

import org.firstinspires.ftc.libcode.library.internal.telemetry.TelemetryPasser;
import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;

/**
 * <div style="background-color: #0CA366; color: black;">
 * <h1>Flywheel</h1>
 * <hr/>
 * <p>It's a flywheel.</p>
 * </div>
 * @author Noah
 * @since October 2026
 * @version 0.1.3
 */
public class Flywheel {
    private final DcMotorEx flywheel;

    public Flywheel(DcMotorEx flywheel){
        this.flywheel = flywheel;
        this.flywheel.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        this.flywheel.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
    }

    /**
     * @param velocity velocity in Degrees per Second
     */
    public void setVelocity(double velocity){
        flywheel.setVelocity(velocity, AngleUnit.DEGREES);
    }

    /**
     * @return velocity in Degrees per Second
     */
    public double getVelocity(){
        return flywheel.getVelocity(AngleUnit.DEGREES);
    }

    /**
     * @param power (-1 to 1)
     */
    public void setPower(double power){
        flywheel.setPower(power);
    }

    /**
     * @return (-1 to 1)
     */
    public double getPower(){
        return flywheel.getPower();
    }
    public PIDFCoefficients getPIDFCoefficients(){
        return flywheel.getPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER);
    }
    public void setPIDFCoefficients(double P, double I, double D, double F) {
        flywheel.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, new PIDFCoefficients(P,I,D,F));
    }

    public void telemetry() {
        TelemetryPasser.telemetry.addLine()
                .addData("Flywheel Power: ", flywheel.getPower())
                .addData("Flywheel Velocity (Degrees per Second): ", flywheel.getVelocity(AngleUnit.DEGREES));
    }
    public void setDirection(DcMotorSimple.Direction direction) {
        flywheel.setDirection(direction);
    }
}