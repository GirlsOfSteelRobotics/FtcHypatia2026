package org.firstinspires.ftc.teamcode;

import com.pedropathing.algorithm.Foresight;
import com.pedropathing.algorithm.ForesightConfig;
import com.pedropathing.controllers.Controller;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Matrix;
import com.pedropathing.math.Vector2D;
import com.pedropathing.revhub.drivetrains.Mecanum;
import com.pedropathing.revhub.drivetrains.MecanumConfig;
import com.pedropathing.revhub.localizers.PinpointConfig;
import com.pedropathing.revhub.localizers.PinpointLocalizer;
import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;

public class Constants {

    // Insert drivetrain config here
    public static MecanumConfig drivetrainConfig = new MecanumConfig(c -> {
        c.frontLeftName.set("FL");
        c.frontRightName.set("FR");
        c.backLeftName.set("BL");
        c.backRightName.set("BR");
        c.frontLeftDirection.set(DcMotorSimple.Direction.REVERSE);
        c.frontRightDirection.set(DcMotorSimple.Direction.FORWARD);
        c.backLeftDirection.set(DcMotorSimple.Direction.REVERSE);
        c.backRightDirection.set(DcMotorSimple.Direction.FORWARD);
    });

    // Insert localization config here
    public static PinpointConfig localizerConfig = new PinpointConfig(c -> {
        c.name.set("pinpoint");
        c.podType.set(GoBildaPinpointDriver.GoBildaOdometryPods.goBILDA_4_BAR_POD);
        c.xPodOffset.set(-4.20492007037786);
        c.yPodOffset.set(-2.498802575539416);
        c.xPodDirection.set(GoBildaPinpointDriver.EncoderDirection.FORWARD);
        c.yPodDirection.set(GoBildaPinpointDriver.EncoderDirection.FORWARD);
        c.globalDistanceUnit.set(DistanceUnit.INCH);
        c.offsetUnits.set(DistanceUnit.INCH);
    });
    // Insert Foresight config here
    public static ForesightConfig foresightConfig = new ForesightConfig(
            c -> {
                Controller primaryTranslationalForward = Controller.proportional(0.3101435249062755);
                Controller secondaryTranslationalForward = Controller.proportional(0.11458974526525599);
                Controller primaryTranslationalLateral = Controller.proportional(0.5661282008594926);
                Controller secondaryTranslationalLateral = Controller.proportional(0.20916924299345346);

                c.forwardTranslational.set(Controller.piecewise(secondaryTranslationalForward).put(2.5, primaryTranslationalForward));
                c.strafeTranslational.set(Controller.piecewise(secondaryTranslationalLateral).put(2.5, primaryTranslationalLateral));

                c.coast.set(Controller.proportionalFeedforward(0.013321939608714377));
                c.brake.set(Controller.proportionalFeedforward(0.01132364866740722));

                c.headingFeedback.set(Controller.proportional(5.0378376145625525));
                c.headingBrakeCoefficients.set(Vector2D.cartesian(0.05024178471365502, 0.007848709106654547));

                c.linearBrakeCoefficients.set(Matrix.diag(0.08007611927252112, 0.04947234975257777));
                c.quadraticBrakeCoefficients.set(Matrix.diag(0.0018401960488776225, 0.002279629545839698));

                c.maxAchievableForwardVelocity.set(59.97122710110932);
                c.maxAchievableStrafeVelocity.set(45.6689848565099);
                c.naturalForwardDeceleration.set(29.01282477944355);
                c.naturalStrafeDeceleration.set(59.46092128787468);
            }
    );
    // Insert Follower create() here
    public static Follower create(HardwareMap  h) {
        return new Follower(
                new PinpointLocalizer(h, localizerConfig),
                new Mecanum(h, drivetrainConfig),
                new Foresight(foresightConfig)
        );
    }
}