package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.util.ElapsedTime;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

@Autonomous

public class ClankerCode_Auto extends LinearOpMode {

    private DcMotor LeftMotor;
    private DcMotor RightMotor;
    private DcMotor Output;
    private DcMotor Intake;
    private CRServo LeftSideIntake;
    private CRServo RightSideIntake;
    private CRServo Windmill;

    static final double HD_COUNTS_PER_REV=28;
    static final double DRIVE_GEAR_REDUCTION=20.15293;
    static final double WHEEL_CIRCUMFERENCE_MM=90*Math.PI;
    static final double DRIVE_COUNTS_PER_MM=(HD_COUNTS_PER_REV*DRIVE_GEAR_REDUCTION) / WHEEL_CIRCUMFERENCE_MM;
    static final double DRIVE_COUNTS_PER_IN = DRIVE_COUNTS_PER_MM * 25.4;

    @Override
    public void runOpMode() {

        LeftMotor = hardwareMap.get(DcMotor.class, "LeftMotor");
        RightMotor = hardwareMap.get(DcMotor.class, "RightMotor");
        Output = hardwareMap.get(DcMotor.class, "Output");
        Intake = hardwareMap.get(DcMotor.class, "Intake");
        LeftSideIntake = hardwareMap.get(CRServo.class, "LeftSideIntake");
        RightSideIntake = hardwareMap.get(CRServo.class, "RightSideIntake");
        Windmill = hardwareMap.get(CRServo.class, "Windmill");

        int rightTarget = 0;
        int leftTarget = 0;

        waitForStart();
        if (opModeIsActive()){              //ACTIVATING FUNCTIONS
            IntakeOn();
            driveForward(12);
            fire();

        }

    }
    private void driveForward(double inches){

        double distance=18.5*inches;

        LeftMotor.setPower(0.7);
        RightMotor.setPower(0.7);
        sleep((long)distance);
        LeftMotor.setPower(-1);
        RightMotor.setPower(-1);
        sleep(50);
        LeftMotor.setPower(0);
        RightMotor.setPower(0);
        sleep(10);
        RightMotor.setPower(0.1);
        sleep(10);
        RightMotor.setPower(0);

    }
    private void driveBackward(double inches){

        double distance=19.5*inches;

        LeftMotor.setPower(-0.7);
        RightMotor.setPower(-0.7);
        sleep((long)distance);
        LeftMotor.setPower(1);
        RightMotor.setPower(1);
        sleep(50);
        LeftMotor.setPower(0);
        RightMotor.setPower(0);
        sleep(10);
        RightMotor.setPower(-0.1);
        sleep(10);
        RightMotor.setPower(0);

    }
    private void turn(double angle){
        RightMotor.setPower(-1);
        LeftMotor.setPower(1);
        sleep((long)angle/2*8);
        RightMotor.setPower(1);
        LeftMotor.setPower(1);
    }
    private void fire(){
        OutPutOn();
        sleep(2500);
        WindmillOn();
        sleep(3000);
        WindmillOff();
        OutPutOff();

    }
    private void OutPutOn(){
        Output.setPower(0.55);
    }
    private void IntakeOn(){
        Intake.setPower(1);
        LeftSideIntake.setPower(1);
        RightSideIntake.setPower(1);
    }
    private void IntakeOff(){
        Intake.setPower(0);
        LeftSideIntake.setPower(0);
        RightSideIntake.setPower(0);
    }
    private void OutPutOff(){
        Output.setPower(0);
    }
    private void WindmillOn(){
        Windmill.setPower(1);
    }
    private void WindmillOff(){
        Windmill.setPower(0);
    }
}
