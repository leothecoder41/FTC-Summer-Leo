package org.firstinspires.ftc.teamcode;

import com.pedropathing.drivetrain.Drivetrain;
import com.pedropathing.follower.Follower;
import com.pedropathing.follower.FollowerConstants;
import com.pedropathing.geometry.BezierCurve;
import com.pedropathing.geometry.BezierLine;
import com.pedropathing.geometry.Pose;
import com.pedropathing.paths.PathChain;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import dev.nextftc.ftc.NextFTCOpMode;

@Autonomous(name = "RedAuto")
public class RedAuto extends NextFTCOpMode {
    private Follower follower;
    private Drivetrain drivetrain;
    public PathChain MainChain;

    private void buildPaths(Follower follower) {
        MainChain = follower.pathBuilder()
                .addPath(
                        new BezierLine(
                                new Pose(56.000, 8.000),
                                new Pose(56.000, 36.000)
                        )
                )
                .setLinearHeadingInterpolation(Math.toRadians(90), Math.toRadians(180))
                .addPath(
                        new BezierLine(
                                new Pose(56.000, 36.000),
                                new Pose(24.000, 36.000)
                        )
                )
                .setTangentHeadingInterpolation()
                .addPath(
                        new BezierLine(
                                new Pose(24.000, 36.000),
                                new Pose(72.000, 72.000)
                        )
                )
                .setLinearHeadingInterpolation(Math.toRadians(180), Math.toRadians(45))
                .addPath(
                        new BezierCurve(
                                new Pose(72.000, 72.000),
                                new Pose(56.000, 60.000),
                                new Pose(24.000, 60.000)
                        )
                )
                .setTangentHeadingInterpolation()
                .addPath(
                        new BezierLine(
                                new Pose(24.000, 60.000),
                                new Pose(72.000, 72.000)
                        )
                )
                .setLinearHeadingInterpolation(Math.toRadians(180), Math.toRadians(45))
                .addPath(
                        new BezierCurve(
                                new Pose(72.000, 72.000),
                                new Pose(56.000, 84.000),
                                new Pose(24.000, 84.000)
                        )
                )
                .setTangentHeadingInterpolation()
                .addPath(
                        new BezierLine(
                                new Pose(24.000, 84.000),
                                new Pose(72.000, 72.000)
                        )
                )
                .setLinearHeadingInterpolation(Math.toRadians(180), Math.toRadians(45))
                .build();
    }

    @Override
    public void onInit() {
        buildPaths(follower);
    }
}
