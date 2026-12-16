package org.firstinspires.ftc.teamcode;

import static com.pedropathing.ivy.commands.Commands.instant;

import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.hardwareMap;

import com.pedropathing.ivy.Command;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.util.ElapsedTime;
import com.qualcomm.hardware.limelightvision.LLResult;
import com.qualcomm.hardware.limelightvision.LLResultTypes;
import com.qualcomm.hardware.limelightvision.LLStatus;
import com.qualcomm.hardware.limelightvision.Limelight3A;

public class IntakeRampSubsystem {
    private final DcMotor intake;
    private final DcMotor feeder;
    private final DcMotorEx shooter;
    private final Limelight3A limelight;
    private ElapsedTime timer;

    public IntakeRampSubsystem(HardwareMap hardwareMap){
       intake = hardwareMap.get(DcMotor.class, "Intake");
       intake.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        shooter = hardwareMap.get(DcMotorEx.class, "shooter");
        shooter.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        shooter.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        shooter.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

        limelight = hardwareMap.get(Limelight3A.class, "limelight");
        limelight.setPollRateHz(100); // This sets how often we ask Limelight for data (100 times per second)
        limelight.start(); // This tells Limelight to start looking!
        limelight.pipelineSwitch(0); // Switch to pipeline number 0

       feeder = hardwareMap.get(DcMotor.class, "Feeder");
       feeder.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

       shooter = hardwareMap.get(DcMotorEx.class, "Shooter");
       shooter.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
       //shooter.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
       //shooter.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
    }

    public void intakeOn() {
        intake.setPower(-0.75);
        shooter.setPower(0.0);
    }

    public void intakeReverse() {
        intake.setPower(0.75);
        shooter.setPower(0.0);
    }

    public void intakeOff() {
        intake.setPower(0);
    }

    public double intakeSpeed(){
        return intake.getPower();
    }

    public void feederOn(){
        feeder.setPower(0.75);
        shooter.setPower(0.0);
    }

    public void feederReverse(){
        feeder.setPower(-1.0);
        shooter.setPower(0.0);
    }

    public void feederOff(){
        feeder.setPower(0.0);
    }

    public void shooterOn() {
        shooter.setPower(0.75);
        intake.setPower(0);
    }

    public void shooterReverse() {
        shooter.setPower(-0.75);
        intake.setPower(0);
    }

    public void shooterOff() {
        shooter.setPower(0);
    }

   public void limelight(){
       LLResult result = limelight.getLatestResult();
       if(result !=null&&result.isValid())

       {
           double tx = result.getTx(); // How far left or right the target is (degrees)
           double ty = result.getTy(); // How far up or down the target is (degrees)
           double ta = result.getTa(); // How big the target looks (0%-100% of the image)

           telemetry.addData("Target X", tx);
           telemetry.addData("Target Y", ty);
           telemetry.addData("Target Area", ta);
       }   else

       {
           telemetry.addData("Limelight", "No Targets");
       }
   }

    //public Command shooterUnjam() {
    //if(shooter.getVelocity()<0.4)
    //  shooterReverse();

    //}

    public double getShooterSpeed(){
        return shooter.getVelocity();
    }

    public Command intakeRampOn() {
        return instant(() -> intakeOn());
    }

    public Command intakeRampOff() {
        return instant(() -> intakeOff());
    }

    public Command intakeRampReverse() {
        return instant(() -> intakeReverse());
    }
    public Command shooterOnCommand() {
        return instant(() -> shooterOn());
    }

    public Command shooterOffCommand() {
        return instant(() -> shooterOff());
    }

    public Command shooterReverseCommand() {
        return instant(() -> shooterReverse());
    }

    public Command shooterShoot() {
        return Command.build()
                .setStart(() -> shooterOnCommand())
                .setExecute(() -> {
//                    getShooterSpeed();
                    if (getShooterSpeed() == 1.0) {
                        intakeRampOn();
                        timer = new ElapsedTime();
                    }
                })
                .setDone(() -> {
                    if (timer.seconds() >= 4) {
                        intakeOff();
                        shooterOff();
                        return true;
                    }
                    if (getShooterSpeed() == 0) {
                        //intakeReverse();
                       //shooterReverse();
                        timer.reset();
                        while (timer.seconds() <= 1.0) {
                            intakeReverse();
                            shooterReverse();
                        }
                        intakeOff();
                        shooterOff();
                        return true;
                    }
                    return false;

                });
    }

    //Command shooterUnjam = Command.build()
    //    .setStart(() -> pidController.setTarget(RAISED_ARM_POSITION)) *start the shooter motor*
    //    .setExecute(() -> {
    //        armMotor.setPower(pidController.calculate(armMotor.getCurrentPosition())); *check if the shooter is up to speed*
    //    }) *if motor is up to speed then use the intake wheels to put the balls up into the shooter*
    //    .setDone(() -> Math.abs(pidController.getTarget() - armMotor.getCurrentPosition()) < 10) *done when the shooter is at a constant speed*
    //    .setEnd(endCondition -> armMotor.setPower(0))
    //    .requiring(armMotor);
}
