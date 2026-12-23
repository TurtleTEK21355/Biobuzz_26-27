package org.firstinspires.ftc.teamcode.robot;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.IMU;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.libcode.hardware.GoBildaPinpoint;
import org.firstinspires.ftc.libcode.library.actuator.drivetrain.MechanumDrive;
import org.firstinspires.ftc.libcode.library.internal.telemetry.TelemetryPasser;
import org.firstinspires.ftc.libcode.library.sensor.localization.Pinpoint;
import org.firstinspires.ftc.libcode.library.sensor.localization.Webcam;
import org.firstinspires.ftc.robotcore.external.hardware.camera.CameraName;
import org.firstinspires.ftc.teamcode.robot.subsystem.Flywheel;
import org.firstinspires.ftc.teamcode.robot.subsystem.Gate;

public class Sting {

    private Flywheel flywheel;
    private Gate gate;
    private MechanumDrive drivetrain;
    private DcMotor intake;
    private DcMotor augur;
    private Webcam webcam;
//    private LimelightColorBlob limelight;
    private Pinpoint pinpoint;
    private IMU imu;
    private Servo pollenPusher;


    public Sting(Flywheel flywheel, Gate gate, DcMotor augur, MechanumDrive drivetrain, DcMotor intake, Webcam webcam, Pinpoint pinpoint, IMU imu, Servo pollenPusher) {
        this.flywheel = flywheel;
        this.gate = gate;
        this.augur = augur;
        this.drivetrain = drivetrain;
        this.intake = intake;
        this.webcam = webcam;
//        this.limelight = limelight;
        this.pinpoint = pinpoint;
        this.imu = imu;
        this.pollenPusher = pollenPusher;
        flywheel.setDirection(DcMotorSimple.Direction.REVERSE);
        pinpoint.setPodDirections(GoBildaPinpoint.EncoderDirection.REVERSED, GoBildaPinpoint.EncoderDirection.FORWARD);
        augur.setDirection(DcMotorSimple.Direction.REVERSE);
        pollenPusher.setDirection(Servo.Direction.REVERSE);


    }
    public void setFlywheelVelocity(double velocity) { flywheel.setVelocity(velocity); }
    public void setIntakePower(double power) { intake.setPower(power); }
    public MechanumDrive getDrivetrain() { return drivetrain; }
    public Flywheel getFlywheel() { return flywheel; }

    public Webcam getWebcam() { return webcam; }
//    public LimelightColorBlob getLimelight() { return limelight; }
    public Pinpoint getPinpoint() { return pinpoint; }
    public Gate getGate() { return gate; }
    public DcMotor getIntake() { return intake; }
    public DcMotor getAugur() { return augur; }

    public void flywheelTelemetry(){
        flywheel.telemetry();

    }

    public void webcamTelemetry(){
        TelemetryPasser.telemetry.addData("robotPose: ", webcam.robotGlobalPositionFromTag());
        TelemetryPasser.telemetry.addData("ftcPose: ", webcam.robotRelativePositionFromTag());
    }


    /**
     * this is for building the robot without having to copypaste this around everywhere
     * use like:
     * robot = StateRobot.build() in init
     * if new parts are added then change this
     *
     * @return the robot
     */
    public static Sting build(HardwareMap hardwareMap) {
        return new Sting(
            new Flywheel(hardwareMap.get(DcMotorEx.class, StingHardwareName.FLYWHEEL.getName())),
            new Gate(hardwareMap.get(Servo.class, StingHardwareName.GATE.getName())),
            hardwareMap.get(DcMotor.class, StingHardwareName.AUGUR.getName()),
            new MechanumDrive(
                hardwareMap.get(DcMotor.class, StingHardwareName.FRONTLEFTDT.getName()),
                hardwareMap.get(DcMotor.class, StingHardwareName.FRONTRIGHTDT.getName()),
                hardwareMap.get(DcMotor.class, StingHardwareName.BACKLEFTDT.getName()),
                hardwareMap.get(DcMotor.class, StingHardwareName.BACKRIGHTDT.getName())),
            hardwareMap.get(DcMotor.class, StingHardwareName.INTAKE.getName()),
            new Webcam(hardwareMap.get(CameraName.class, StingHardwareName.WEBCAM.getName()), 0, 0, 0, 0, 45, 0),
//            new LimelightColorBlob(hardwareMap.get(Limelight3A.class, StingHardwareName.LIMELIGHT.getName())),
            new Pinpoint(hardwareMap.get(GoBildaPinpoint.class, StingHardwareName.PINPOINT.getName())),
            hardwareMap.get(IMU.class, "imu"),
            hardwareMap.get(Servo.class, StingHardwareName.POLLEN_PUSHER.getName())
        );
    }

    public IMU getIMU() {
        return imu;
    }

    public Servo getPollenPusher() {
        return pollenPusher;
    }

    public enum StingHardwareName {
        FLYWHEEL("flywheel"),
        GATE("gate"),
        AUGUR("augur"),
        BACKLEFTDT("lb"),
        BACKRIGHTDT("rb"),
        FRONTLEFTDT("lf"),
        FRONTRIGHTDT("rf"),
        INTAKE("intake"),
        WEBCAM("webcam"),
        LIMELIGHT("limelight"),
        POLLEN_PUSHER("pollen_pusher"),
        PINPOINT("pinpoint");

        private final String name;

        StingHardwareName(String name) {
            this.name = name;
        }

        public String getName() {
            return name;
        }

    }
}
