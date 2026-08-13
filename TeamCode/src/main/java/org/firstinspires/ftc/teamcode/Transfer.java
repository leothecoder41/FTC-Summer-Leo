package org.firstinspires.ftc.teamcode;

import dev.nextftc.core.commands.Command;
import dev.nextftc.core.subsystems.Subsystem;
import dev.nextftc.hardware.impl.MotorEx;
import dev.nextftc.hardware.powerable.SetPower;
public class Transfer implements Subsystem {
    private Transfer() { }
    public static final Transfer Tpart = new Transfer();
    private final MotorEx transfer = new MotorEx("transfer");
    public static double tP = 0.8;
    public static double iP = 0.5;
    public Command runTransfer = new SetPower(transfer, tP);
    public Command runIntTransfer = new SetPower(transfer, iP);
    public Command deTransfer = new SetPower(transfer, -tP);
    public Command stopTransfer = new SetPower(transfer, 0);
}

