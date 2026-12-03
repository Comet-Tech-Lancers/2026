package org.firstinspires.ftc.teamcode;
    
//import
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;

@Autonomous (name = "Automous")
public class Automous extends LinearOpMode {
    @Override
    public void runOpMode() throws InterruptedException {
    
    //set up motors
    
    DcMotor frontLeftMotor = hardwareMap.dcMotor.get("frontLeft");
    DcMotor backLeftMotor = hardwareMap.dcMotor.get("backLeft");
    DcMotor frontRightMotor = hardwareMap.dcMotor.get("frontRight");
    DcMotor backRightMotor = hardwareMap.dcMotor.get("backRight");
    DcMotor intake = hardwareMap.dcMotor.get("intake");
    DcMotor launcher1 = hardwareMap.dcMotor.get("launcher1");
    DcMotor launcher2 = hardwareMap.dcMotor.get("launcher2");
    DcMotor feed = hardwareMap.dcMotor.get("feed");

    //Motor Direction !Important!
    backRightMotor.setDirection(DcMotorSimple.Direction.FORWARD);
    frontRightMotor.setDirection(DcMotorSimple.Direction.REVERSE);
    backLeftMotor.setDirection(DcMotorSimple.Direction.FORWARD);
    frontLeftMotor.setDirection(DcMotorSimple.Direction.REVERSE);
    intake.setDirection(DcMotorSimple.Direction.FORWARD);
    launcher1.setDirection(DcMotorSimple.Direction.FORWARD);
    launcher2.setDirection(DcMotorSimple.Direction.REVERSE);
    feed.setDirection(DcMotorSimple.Direction.FORWARD);
        
    //Zero pwr behaviour, you probably want to set it to brake
    frontRightMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
    backRightMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
    frontLeftMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
    backLeftMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
    intake.setDirection(DcMotor.ZeroPowerBehavior.BRAKE);
    launcher1.setDirection(DcMotor.ZeroPowerBehavior.BRAKE);
    launcher2.setDirection(DcMotor.ZeroPowerBehavior.BRAKE);
    feed.setDirection(DcMotor.ZeroPowerBehavior.BRAKE);

    
    //Autonomous
    
    //Drive Forward
    frontLeftMotor.setPower(50);
    frontRightMotor.setPower(50);
    backLeftMotor.setPower(50);
    backRightMotor.setPower(50);
    Thread.sleep(500);
    frontLeftMotor.setPower(0);
    frontRightMotor.setPower(0);
    backLeftMotor.setPower(0);
    backRightMotor.setPower(0);
    
    //Turn
    frontLeftMotor.setPower(0.5);
    frontRightMotor.setPower(-0.5);
    backLeftMotor.setPower(0.5);
    backRightMotor.setPower(-0.5);
    Thread.sleep(1000);
    frontLeftMotor.setPower(0);
    frontRightMotor.setPower(0);
    backLeftMotor.setPower(0);
    backRightMotor.setPower(0);
    
    //Shoot Power Up
    launcher1.setPower(4);
    launcher2.setPower(4);
    Thread.sleep(2000);
    
    //Feed balls up
    feed.setPower(100);
    Thread.sleep(5500);
    feed.setPower(0);
    launcher1.setPower(0);
    launcher2.setPower(0);
    
    //Turn Back
    frontLeftMotor.setPower(-0.5);
    frontRightMotor.setPower(0.5);
    backLeftMotor.setPower(-0.5);
    backRightMotor.setPower(0.5);
    Thread.sleep(1000);
    frontLeftMotor.setPower(0);
    frontRightMotor.setPower(0);
    backLeftMotor.setPower(0);
    backRightMotor.setPower(0);
    
    //Drive & Park
    frontLeftMotor.setPower(-50);
    frontRightMotor.setPower(-50);
    backLeftMotor.setPower(-50);
    backRightMotor.setPower(-50);
    Thread.sleep(500);
    frontLeftMotor.setPower(0);
    frontRightMotor.setPower(0);
    backLeftMotor.setPower(0);
    backRightMotor.setPower(0);
 }
}
