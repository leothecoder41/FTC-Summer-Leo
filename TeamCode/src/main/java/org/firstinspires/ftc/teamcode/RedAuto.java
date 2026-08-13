package org.firstinspires.ftc.teamcode;

import com.pedropathing.follower.Follower;
import com.pedropathing.follower.FollowerConstants;
import com.pedropathing.geometry.BezierCurve;
import com.pedropathing.geometry.BezierLine;
import com.pedropathing.geometry.Pose;
import com.pedropathing.paths.PathChain;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.rowanmcalpin.nextftc.pedro.PedroOpMode;

@Autonomous()
public class RedAuto extends PedroOpMode {
    private Follower follower;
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
        follower = new Follower{
            hardwareMap,
                    FollowerConstants,
        }
        buildPaths();
    }
}