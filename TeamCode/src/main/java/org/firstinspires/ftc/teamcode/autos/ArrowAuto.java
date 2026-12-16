package org.firstinspires.ftc.teamcode.autos;

import com.pedropathing.api.Paths;
import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import static com.pedropathing.api.Paths.line;
import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;

import org.firstinspires.ftc.teamcode.IntakeRampSubsystem;
import org.firstinspires.ftc.teamcode.SarahBotConstants;

@Autonomous(group = "Hypatia", name = "Arrow auto")
public class ArrowAuto extends OpMode {

 private Follower follower;
 private IntakeRampSubsystem intakeRampSubsystem;

    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose startPose = poseFactory.of(122.74, 10.045, 90);
    private final Pose path1 = poseFactory.of(85.31, 31.01, 90);
    private final Pose point2 = poseFactory.of(85.31, 31.01, 90);
//    private final Pose point2Start = poseFactory.of(102.53, 36.09, 90);
//    private final Pose point3Start = poseFactory.of(102.53, 36.09, 90);
    private final Pose point3 = poseFactory.of(89.27, 14.94, 90);
//    private final Pose point4Start = poseFactory.of(89.27, 14.94, 90);
    private final Pose point4 = poseFactory.of(84.4, 31.82, 90);
//    private final Pose point5Start = poseFactory.of(84.4, 31.82, 90);
    private final Pose point5 = poseFactory.of(122.56, 10.92, 90);
//    private final Pose point6Start = poseFactory.of(122.56, 10.92, 90);
    private final Pose point6 = poseFactory.of(130.21, 27.98, 90);

    public Path path1() {
        return Paths.line(startPose, path1).linear(startPose, path1);
    }

//    public Path path2() {
//        return Paths.line(point2Start, point2).linear(point2Start, point2);
//    }
//
//    public Path path3() {
//        return Paths.line(point3Start, point3).linear(point3Start, point3);
//    }
//
//    public Path path4() {
//        return Paths.line(point4Start, point4).linear(point4Start, point4);
//    }
//
//    public Path path5() {
//        return Paths.line(point5Start, point5).linear(point5Start, point5);
//    }
//
//    public Path path6() {
//        return Paths.line(point6Start, point6).linear(point6Start, point6);
//    }


    @Override
    public void init() {
        Scheduler.reset();

        follower = SarahBotConstants.create(hardwareMap);
        follower.setPose(startPose);
        follower.update();
        intakeRampSubsystem = new IntakeRampSubsystem(hardwareMap);
        }


    @Override
    public void loop() {
        follower.update();
        Scheduler.execute();

        telemetry.addData("X", follower.pose().x());
        telemetry.addData("Y", follower.pose().y());
        telemetry.addData("Heading", Math.toDegrees(follower.pose().heading()));
        telemetry.addData("Follower Mode", follower.mode());
        telemetry.update();
    }

    private Command autoRoutine() {
        return sequential(

                // start it before you put the balls in?
                follow(follower, startPose()),

                follow(follower, path1()),

                intakeRampSubsystem.shooterOnCommand(),

                //delay(77777),

                follow(follower, point2Start()),

                follow(follower, point3Start()),

                follow(follower, point4Start()),

                intakeRampSubsystem.shooterOffCommand(),
                // Add mechanism commands here.

                follow(follower, point5Start()),

                follow(follower, point6Start())
        );
    }


    private Path startPose() {return line(startPose, path1).linear(startPose, path1);

    }
    private Path point2Start() {return line(path1, point2).linear(path1, point2);
    }

    private Path point3Start() {return line(point2, point3).linear(point2, point3);
    }

    private Path point4Start() {return line(point3, point4).linear(point3, point4);
    }

    private Path point5Start() {return line(point4, point5).linear(point4, point5);
    }

    private Path point6Start() { return line(point5, point6).linear(point5, point6);
    }


}
