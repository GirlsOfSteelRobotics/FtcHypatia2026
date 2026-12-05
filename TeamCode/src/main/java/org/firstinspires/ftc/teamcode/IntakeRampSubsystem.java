package org.firstinspires.ftc.teamcode;

import static com.pedropathing.ivy.commands.Commands.instant;

import com.pedropathing.ivy.Command;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.util.ElapsedTime;

public class IntakeRampSubsystem {
    private final DcMotor intake;
    private final DcMotor feeder;
    private final DcMotorEx shooter;

    private ElapsedTime timer;

    public IntakeRampSubsystem(HardwareMap hardwareMap){
       intake = hardwareMap.get(DcMotor.class, "Intake");
       intake.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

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

//    public Command shooterUnjam() {
//        if(shooter.getVelocity()<0.4)
//            shooterReverse();
//    }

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
