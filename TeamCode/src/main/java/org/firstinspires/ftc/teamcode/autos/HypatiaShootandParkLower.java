package org.firstinspires.ftc.teamcode.autos;

import static com.pedropathing.api.Paths.line;
import static com.pedropathing.ivy.Scheduler.schedule;
//import static com.pedropathing.ivy.commands.Commands.waitSeconds;
import static com.pedropathing.ivy.groups.Groups.parallel;
import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import org.firstinspires.ftc.teamcode.IntakeRampSubsystem;
import org.firstinspires.ftc.teamcode.OpModeStorage;
import org.firstinspires.ftc.teamcode.SarahBotConstants;

@Autonomous(group = "Hypatia", name = "Hypatia Shoot and Park Lower")
public class HypatiaShootandParkLower extends OpMode {

    // Set up bot
    private Follower follower;
    private IntakeRampSubsystem intakeRampSubsystem;

    // Set up paths and poses
    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose startPose = poseFactory.of(127.5, 9.0, 90);
    private final Pose scorePose = poseFactory.of(83.4, 30.0, 90);
    private final Pose parkPose = poseFactory.of(130.0, 24.0, 90);

    // Path methods
    private Path startToScore() {
        return line(startPose, scorePose).linear(startPose, scorePose);
    }

    private Path scoreToPark() {
        return line(scorePose, parkPose).linear(scorePose, parkPose);
    }

    private Command autoRoutine() {
        return sequential(
                // 1. Drive to the scoring position AND spin up the flywheel simultaneously
                parallel(
                        follow(follower, startToScore()),
                        intakeRampSubsystem.shooterOnCommand()
                ),

                // 2. Brief pause to ensure flywheel is stabilized at full RPM
                //waitSeconds(0.5),

                // 3. Run the feeder to push the preloaded pieces into the shooter
                //intakeRampSubsystem.feederOnCommand(),

                // 4. Wait long enough for all pieces to clear the shooter (tune this time)
                //waitSeconds(1.5),

                // 5. Shut off shooter and feeder before driving to park
                //intakeRampSubsystem.feederOffCommand(),
                //intakeRampSubsystem.shooterOffCommand(),

                // 6. Drive to the park position
                follow(follower, scoreToPark())
        );
    }

    @Override
    public void init() {
        Scheduler.reset();

        follower = SarahBotConstants.create(hardwareMap);
        follower.setPose(startPose);
        follower.update();
        intakeRampSubsystem = new IntakeRampSubsystem(hardwareMap);
    }

    @Override
    public void start() {
        schedule(autoRoutine());
    }

    @Override
    public void loop() {
        follower.update();
        Scheduler.execute();

        telemetry.addData("X", follower.pose().x());
        telemetry.addData("Y", follower.pose().y());
        telemetry.addData("Heading", Math.toDegrees(follower.pose().heading()));
        telemetry.addData("Follower Mode", follower.mode());
        telemetry.addData("Shooter Speed", intakeRampSubsystem.getShooterSpeed());
        telemetry.update();
    }

    @Override
    public void stop() {
        OpModeStorage.autonmousEndPose = follower.pose();
    }
}
