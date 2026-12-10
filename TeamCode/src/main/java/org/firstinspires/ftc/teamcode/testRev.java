package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;

@Autonomous(name="SingleMotor_Auto")
public class testRev extends LinearOpMode {

    private DcMotor driveMotor;

    @Override
    public void runOpMode() {

        // Initialize motor
        driveMotor = hardwareMap.get(DcMotor.class, "DriveMotor");
        driveMotor.setDirection(DcMotor.Direction.FORWARD);

        // Reset encoder
        driveMotor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);

        // Prepare encoder
        driveMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

        // Wait for start
        waitForStart();

        if (opModeIsActive()) {

            // Set target
            driveMotor.setTargetPosition(300);
            driveMotor.setMode(DcMotor.RunMode.RUN_TO_POSITION);
            driveMotor.setPower(0.1);

            // Loop until target reached
            while (opModeIsActive() && driveMotor.isBusy()) {
                telemetry.addData("Target", 300);
                telemetry.addData("Current", driveMotor.getCurrentPosition());
                telemetry.update();
            }

            // Stop motor
            driveMotor.setPower(0);
        }
    }
}