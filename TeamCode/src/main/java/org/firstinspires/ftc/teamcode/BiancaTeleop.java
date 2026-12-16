package org.firstinspires.ftc.teamcode;

import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.qualcomm.hardware.limelightvision.LLResult;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.HardwareMap;

@TeleOp(group = "Examples", name = "BiancaTeleop")
public class BiancaTeleop extends OpMode {

    private Follower follower;




    private IntakeRampSubsystem intake;

    private Limelightsubsystem ll;


    @Override
    public void init() {
        follower = Constants.create(hardwareMap);
        intake = new IntakeRampSubsystem(hardwareMap);
        ll = new Limelightsubsystem (hardwareMap);
    }

    @Override
    public void start() {
        follower.setPose(OpModeStorage.autonmousEndPose);
        follower.update();
    }


    @Override
    public void loop() {
        double forward = -gamepad1.left_stick_y;
        double lateral = -gamepad1.left_stick_x;
        double turn = -gamepad1.right_stick_x;

        follower.manual(forward, lateral, turn);
        follower.update();


        if (gamepad2.left_trigger > 0.5) {
            intake.intakeOn();
        } else {
            intake.intakeOff();
        }
        if (gamepad2.left_bumper) {
            intake.intakeReverse();

        }

        if (gamepad2.b) {
            intake.feederOn();
        } else {
            intake.feederOff();
        }

        if (gamepad2.x) {
            intake.feederReverse();
        } else {
            intake.feederOff();
        }

        if (gamepad2.right_trigger > 0.5 && ll.shooterApproval()) {
            intake.shooterOn();
        } else if (gamepad2.right_bumper){
            intake.shooterReverse();
        } else {
        intake.shooterOff();

        }

        telemetry.addData("X", follower.pose().x());
        telemetry.addData("Y", follower.pose().y());
        telemetry.addData("Heading", Math.toDegrees(follower.pose().heading()));
        telemetry.addData("Follower Mode", follower.mode());
        telemetry.addData("Intake Speed", intake.intakeSpeed());
        telemetry.addData("Shooter Speed", intake.getShooterSpeed());
        telemetry.update();

    }
}


