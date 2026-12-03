package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.util.ElapsedTime;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;

/*To DO:

 * Make Turning and move forward and backwards smooth

 * Auto 1/2 done

 * Sound/Camera system

 * Cad to make bot look cool af

 */
@TeleOp


public class ClankerCode_TeleOP extends LinearOpMode {

    //Defining varibles

    private boolean IsOn = false;
    private DcMotor LeftMotor;
    private DcMotor RightMotor;
    private DcMotor Output;
    private DcMotor Intake;
    private CRServo LeftSideIntake;
    private CRServo RightSideIntake;
    private CRServo Windmill;
    private ElapsedTime intakeTimer = new ElapsedTime();
    private boolean outputIsPaused = false;



    @Override
    public void runOpMode() {

        //Defining varible names

        LeftMotor = hardwareMap.get(DcMotor.class, "LeftMotor");
        RightMotor = hardwareMap.get(DcMotor.class, "RightMotor");
        Output = hardwareMap.get(DcMotor.class, "Output");
        Intake = hardwareMap.get(DcMotor.class, "Intake");
        LeftSideIntake = hardwareMap.get(CRServo.class, "LeftSideIntake");
        RightSideIntake = hardwareMap.get(CRServo.class, "RightSideIntake");
        Windmill = hardwareMap.get(CRServo.class, "Windmill");


        double drive = -gamepad1.left_stick_y;
        double turn = gamepad1.right_stick_x;
        double outPutPwr = 0.55;

        //telementary

        telemetry.addData("Status", "Initialized");
        telemetry.addData("Left_Stick",gamepad1.left_stick_y);
        telemetry.addData("Output_Speed", outPutPwr);
        telemetry.update();


        double leftPower = drive + turn;
        double rightPower = drive - turn;

        waitForStart();

        //run untill end of match

        double tgtPower=0;
        while (opModeIsActive()) {



            telemetry.addData("Status", "Running");
            telemetry.addData("Left_Stick",-gamepad1.left_stick_y);
            telemetry.addData("Output_Speed", outPutPwr);
            telemetry.update();

            //setting diffrent values depending on stick movement

            drive=-gamepad1.left_stick_y;
            turn=-gamepad1.right_stick_x;

            leftPower = drive - turn;
            rightPower = drive + turn;

            //Setting motors to the power

            LeftMotor.setPower(leftPower);
            RightMotor.setPower(rightPower);

            //Intake and Outake

            if (gamepad1.bWasPressed() && outPutPwr >= 0.55 ){ //goes to 0.4
                outPutPwr= outPutPwr - 0.05;
            }
            else if (gamepad1.yWasPressed() && outPutPwr <= 1.05){ // goes to 1
                outPutPwr= outPutPwr + 0.05;

            }else if (gamepad1.aWasPressed() && outPutPwr >= 0.525){ // goes to 0.4
                outPutPwr= outPutPwr - 0.025;

            }else if (gamepad1.xWasPressed() && outPutPwr <= 1.025){ // goes to 1
                outPutPwr= outPutPwr + 0.025;
            }

            // Windmill Control (Separated from Intake)
            if (gamepad1.dpad_up) {
                Windmill.setPower(-0.5);     //Spins forward (acts as M)
            } else if (gamepad1.dpad_down) {
                Windmill.setPower(0.5);    // Spins backward (acts as M2)
            }
            else  {
                Windmill.setPower(0);     // Stops when no button is pressed
            }




            if (gamepad1.right_bumper){
                Output.setPower(outPutPwr);
            } else if (gamepad1.right_trigger > 0.25) {
                Output.setPower(-0.5);
            } else {
                Output.setPower(0);
            }

            if (gamepad1.left_bumper){
                Intake.setPower(1);
                LeftSideIntake.setPower(1);
                RightSideIntake.setPower(-1);
            } else if (gamepad1.left_trigger > 0.25) {
                Intake.setPower(-1);
                LeftSideIntake.setPower(-1);
                RightSideIntake.setPower(1);
            } else{
                Intake.setPower(0);
                LeftSideIntake.setPower(0);
                RightSideIntake.setPower(0);
            }
        }
    }
}
