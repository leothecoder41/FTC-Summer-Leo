package org.firstinspires.ftc.teamcode;

import dev.nextftc.control.ControlSystem;
import dev.nextftc.control.KineticState;
import dev.nextftc.core.commands.Command;
import dev.nextftc.core.commands.utility.InstantCommand;
import dev.nextftc.core.subsystems.Subsystem;
import dev.nextftc.hardware.controllable.MotorGroup;
import dev.nextftc.hardware.impl.MotorEx;


public class Shooter implements Subsystem {
    public static final Shooter Spart = new Shooter();
    private Shooter() { }
    public static double kP = 0.005;
    public static double kI = 0;
    public static double kD = 0;
    public static double ffV = .003;
    public static double ffA = .08;
    private final MotorEx leftShoot = new MotorEx("leftShoot");
    private final MotorEx rightShoot = new MotorEx("rightShoot");

    private final MotorGroup shooter = new MotorGroup(leftShoot, rightShoot);

    private ControlSystem sC = ControlSystem.builder()
            .velPid(kP, kI, kD)
            .basicFF(ffV, ffA, 0.0)
            .build();
    public static double close = 1960;
    public static double far = 3920;
    public Command shootClose = new InstantCommand(() -> sC.setGoal(new KineticState(close)));
    public Command shootFar = new InstantCommand(() -> sC.setGoal(new KineticState(far)));
    public Command unshoot = new InstantCommand(() -> sC.setGoal(new KineticState(-close/4.0)));
    public Command stop = new InstantCommand(() -> sC.setGoal(new KineticState(0)));
    public double getTPS() {return shooter.getVelocity();}
    @Override
    public void initialize() {
        rightShoot.reverse();
        shootClose.schedule();
    }
    @Override
    public void periodic() {
        shooter.setPower(sC.calculate( new KineticState(
                shooter.getCurrentPosition(),
                shooter.getVelocity()
        )));
    }
}
