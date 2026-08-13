package org.firstinspires.ftc.teamcode;

import dev.nextftc.core.commands.Command;
import dev.nextftc.core.subsystems.Subsystem;
import dev.nextftc.hardware.impl.MotorEx;
import dev.nextftc.hardware.powerable.SetPower;


public class Intake implements Subsystem {
    public static final Intake part = new Intake();
    private Intake() { }
    public static double in = 1;
    public static double oP = -.5;
    private final MotorEx intake = new MotorEx("intake");
    public static double iP = 0.8;
    public Command runIntake() { return new SetPower(intake, iP); }
    public Command outtake() { return new SetPower(intake, oP); }
    public Command stopIntake() { return new SetPower(intake, 0); }
}

