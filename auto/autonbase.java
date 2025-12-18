package org.firstinspires.ftc.teamcode.auto;




import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;




@Autonomous(name="autonbase", group="autonbase")
public class autonbase extends LinearOpMode {




   // Motor variables
   public DcMotor FL, FR, BL, BR;




   // Conversion constants
   public static double TICKS_PER_CM = 14.0;       // For straight driving
   public static double TICKS_PER_DEGREE = 5.5;    // For rotation (calibrate)




   @Override
   public void runOpMode() {




       // Initialize motors
       FL = hardwareMap.get(DcMotor.class, "FL");
       FR = hardwareMap.get(DcMotor.class, "FR");
       BL = hardwareMap.get(DcMotor.class, "BL");
       BR = hardwareMap.get(DcMotor.class, "BR");




       // Set directions for standard mecanum drive
       FL.setDirection(DcMotor.Direction.FORWARD);
       FR.setDirection(DcMotor.Direction.REVERSE);
       BL.setDirection(DcMotor.Direction.FORWARD);
       BR.setDirection(DcMotor.Direction.REVERSE);




       // Configure motors
       for (DcMotor m : allMotors()) {
           m.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
           m.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
       }




       waitForStart();




       // Example autonomous movements


       drive(0.5, 80);




   }




   // Returns all four motors as an array
   private DcMotor[] allMotors() {
       return new DcMotor[]{FL, FR, BL, BR};
   }




   // Reset encoders and set RUN_TO_POSITION mode
   private void resetEncoders() {
       for (DcMotor m : allMotors()) m.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
       for (DcMotor m : allMotors()) m.setMode(DcMotor.RunMode.RUN_TO_POSITION);
   }




   // Set power to all motors
   public void runToPosition(double speed) {
       for (DcMotor m : allMotors()) m.setPower(speed);
   }




   // Wait until all motors reach their target positions
   private void waitForMotors() {
       while (opModeIsActive() &&
               (FL.isBusy() || FR.isBusy() || BL.isBusy() || BR.isBusy())) {
           telemetry.addData("FL", FL.getCurrentPosition());
           telemetry.addData("FR", FR.getCurrentPosition());
           telemetry.addData("BL", BL.getCurrentPosition());
           telemetry.addData("BR", BR.getCurrentPosition());
           telemetry.update();
       }
       runToPosition(0); // Stop all motors after movement
   }




   // Drive forward/backward by distance in cm
   public void drive(double speed, double distanceCM) {
       if (opModeIsActive()) {
           int ticks = (int) (distanceCM * TICKS_PER_CM);
           resetEncoders();




           FL.setTargetPosition(-ticks);
           FR.setTargetPosition(ticks);
           BL.setTargetPosition(-ticks);
           BR.setTargetPosition(ticks);




           runToPosition(speed);
           waitForMotors();
       }
   }




   // Rotate robot in place by degrees
   public void rotate(double speed, double degrees) {
       if (opModeIsActive()) {
           int ticks = (int) (degrees * TICKS_PER_DEGREE);
           resetEncoders();




           FL.setTargetPosition(ticks);
           FR.setTargetPosition(-ticks);
           BL.setTargetPosition(ticks);
           BR.setTargetPosition(-ticks);




           runToPosition(speed);
           waitForMotors();
       }
   }




   // Strafe right/left by distance in cm
   public void strafe(double speed, double distanceCM) {
       if (opModeIsActive()) {
           int ticks = (int) (distanceCM * TICKS_PER_CM);
           resetEncoders();




           FL.setTargetPosition(+ticks);
           FR.setTargetPosition(-ticks);
           BL.setTargetPosition(-ticks);
           BR.setTargetPosition(+ticks);




           runToPosition(speed);
           waitForMotors();
       }
   }
}





