package frc.robot.commands;

import java.util.function.DoubleSupplier;

import edu.wpi.first.math.interpolation.InterpolatingDoubleTreeMap;
import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.ShooterSubsystem;

public class ShooterCommand extends Command {

    private static final InterpolatingDoubleTreeMap speedTable = new InterpolatingDoubleTreeMap();

    static {
        speedTable.put(2.0, 0.45);
        speedTable.put(3.0, 0.55);
        speedTable.put(4.0, 0.65);
        speedTable.put(5.0, 0.75);
    }

    private final ShooterSubsystem shooterSubsystem;
    private final DoubleSupplier distanceDoubleSupplier;

    public ShooterCommand(ShooterSubsystem shooterSubsystem, DoubleSupplier distanceDoubleSupplier) {
        this.shooterSubsystem = shooterSubsystem;
        this.distanceDoubleSupplier = distanceDoubleSupplier;
        addRequirements(shooterSubsystem);
    }

    @Override
    public void execute() {
        double distance = distanceDoubleSupplier.getAsDouble();
        shooterSubsystem.setSpeed(speedTable.get(distance));
    }

    @Override
    public boolean isFinished(){
        return false;
    }

    @Override
    public void end(boolean interrupted) {
        shooterSubsystem.stop();
    }
}
