package org.firstinspires.ftc.teamcode.opmode.test;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.util.ElapsedTime;

@TeleOp(name="DriveMotorTester", group="Linear OpMode")
public class MotorTester
        extends LinearOpMode {

    private ElapsedTime runtime = new ElapsedTime();
    private DcMotor lf = null;
    private DcMotor lb = null;
    private DcMotor rf = null;
    private DcMotor rb = null;

    @Override
    public void runOpMode() {
        lf = hardwareMap.get(DcMotor.class, "lf");
        lb = hardwareMap.get(DcMotor.class, "lb");
        rf = hardwareMap.get(DcMotor.class, "rf");
        rb = hardwareMap.get(DcMotor.class, "rb");

        // Set reverse direction for right-side motors
        rf.setDirection(DcMotorSimple.Direction.REVERSE);
        rb.setDirection(DcMotorSimple.Direction.REVERSE);

        telemetry.addData("Status", "Initialized. Hold buttons to test drive motors.");
        telemetry.update();

        waitForStart();

        while (opModeIsActive()) {
            // Stop all motors at the start of every loop cycle
            lf.setPower(0);
            lb.setPower(0);
            rf.setPower(0);
            rb.setPower(0);

            double power = -gamepad1.left_stick_y; // Push forward for positive power
            String activeMotor = "None (Idle)";

            // Check which button is held down
            if (gamepad1.a) {
                lf.setPower(power);
                activeMotor = "Left Front (lf) - A";
            } else if (gamepad1.b) {
                lb.setPower(power);
                activeMotor = "Left Back (lb) - B";
            } else if (gamepad1.x) {
                rf.setPower(power);
                activeMotor = "Right Front (rf) - X";
            } else if (gamepad1.y) {
                rb.setPower(power);
                activeMotor = "Right Back (rb) - Y";
            }

            // Telemetry feedback
            telemetry.addData("Active Motor", activeMotor);
            telemetry.addData("Applied Power", power);
            telemetry.addLine("----------------------------------------");
            telemetry.addData("LF Position / Velocity", "%d | %.1f", lf.getCurrentPosition(), ((DcMotorEx)lf).getVelocity());
            telemetry.addData("LB Position / Velocity", "%d | %.1f", lb.getCurrentPosition(), ((DcMotorEx)lb).getVelocity());
            telemetry.addData("RF Position / Velocity", "%d | %.1f", rf.getCurrentPosition(), ((DcMotorEx)rf).getVelocity());
            telemetry.addData("RB Position / Velocity", "%d | %.1f", rb.getCurrentPosition(), ((DcMotorEx)rb).getVelocity());
            telemetry.addLine("----------------------------------------");
            telemetry.addLine("Controls:");
            telemetry.addLine("Hold A : Left Front (lf)");
            telemetry.addLine("Hold B : Left Back (lb)");
            telemetry.addLine("Hold X : Right Front (rf)");
            telemetry.addLine("Hold Y : Right Back (rb)");
            telemetry.addLine("Left Stick Y : Motor Power");
            telemetry.update();
        }
    }
}