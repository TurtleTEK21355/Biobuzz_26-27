package org.firstinspires.ftc.libcode.examples.command;

import com.qualcomm.robotcore.hardware.IMU;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.libcode.examples.robot.Constants;
import org.firstinspires.ftc.libcode.library.actuator.drivetrain.MechanumDrive;
import org.firstinspires.ftc.libcode.library.commandsinternal.Command;
import org.firstinspires.ftc.libcode.library.internal.Pose2D;
import org.firstinspires.ftc.libcode.library.internal.pid.PIDControllerHeading;
import org.firstinspires.ftc.libcode.library.internal.pid.PIDControllerSpeedLimit;
import org.firstinspires.ftc.libcode.library.internal.telemetry.TelemetryString;
import org.firstinspires.ftc.libcode.library.sensor.localization.Localizer;

public class MovePIDTimeLimitCommand extends Command {
    private Pose2D position;
    private IMU imu;
    double speed;
    MechanumDrive drivetrain;
    Localizer localizer;
    PIDControllerSpeedLimit yPID;
    PIDControllerSpeedLimit xPID;
    PIDControllerHeading hPID;
    int limit;
    ElapsedTime limitTimer;

    public String dataKey = "MovePIDCommand";


    /**
     * Regular general-purpose move PID
     * @param target Target position for movement
     * @param speed Maximum PID speed
     * @param drivetrain
     * @param localizer
     * @param tolerance
     * @param imu
     * @param limit
     */
    public MovePIDTimeLimitCommand(Pose2D target, double speed, MechanumDrive drivetrain, Localizer localizer, Pose2D tolerance, IMU imu, int limit) {
        this.drivetrain = drivetrain;
        this.localizer = localizer;
        this.speed = speed;
        this.imu = imu;
        this.limit = limit;
        yPID = new PIDControllerSpeedLimit(Constants.getLinearPIDConstants(), target.y, tolerance.y, speed);
        xPID = new PIDControllerSpeedLimit(Constants.getLinearPIDConstants(), target.x, tolerance.x, speed);
        hPID = new PIDControllerHeading(Constants.getAngularPIDConstants(), target.h, tolerance.h, speed);
    }

    @Override
    public void init() {
        limitTimer = new ElapsedTime();
        limitTimer.reset();
    }

    @Override
    public void loop() {
        position = localizer.getPosition();
//        localizer.setPosition(new Pose2D(position.x, position.y, imu.getRobotYawPitchRollAngles().getYaw(AngleUnit.DEGREES)));

        if (speed != 0) {
            double xCalc = xPID.calculate(position.x);
            double hCalc = hPID.calculate(position.h);
            double yCalc = yPID.calculate(position.y);
            drivetrain.fcControl(yCalc, xCalc, hCalc, position.h);
        }

    }

    @Override
    public String telemetry() {
        TelemetryString string = new TelemetryString();

        string.addData("yCalc: ", yPID.calculate(position.y));
        string.addData("xCalc:  ", xPID.calculate(position.x));
        string.addData("hCalc:  ", hPID.calculate(position.h));
        string.addData("yPID at Position: ", yPID.atTarget(position.y));
        string.addData("xPID at Position: ", xPID.atTarget(position.x));
        string.addData("hPID at Position: ", hPID.atTarget(position.h));
        string.addData("Robot Position: ", position);

        return string.toString();
    }

    @Override
    public boolean isCompleted() {
        return ((yPID.atTarget(position.y) && xPID.atTarget(position.x) && hPID.atTarget(position.h)) || limitTimer.milliseconds() > limit);
    }

}