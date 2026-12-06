
package frc.robot;

import frc.robot.Constants.driverConstants;
import frc.robot.commands.ShooterCommand;
import frc.robot.commands.ToggleArm;
import frc.robot.subsystems.ArcadeDriveSubsystem;

import frc.robot.subsystems.ArmSubsystem;
import frc.robot.subsystems.ShooterSubsystem;

import edu.wpi.first.wpilibj.XboxController;
import edu.wpi.first.wpilibj2.command.RunCommand;
import edu.wpi.first.wpilibj2.command.button.JoystickButton;


public class RobotContainer {
  public final ArcadeDriveSubsystem arcadeDriveSubsystem = new ArcadeDriveSubsystem();
  public final ArmSubsystem armSubsystem = new ArmSubsystem();
  public final XboxController controller = new XboxController(driverConstants.kcontrollerCanId);
  public final ShooterSubsystem shooterSubsystem = new ShooterSubsystem();


  public RobotContainer() {
    configureBindings(); 
  }
    
  private void configureBindings() {
    arcadeDriveSubsystem.setDefaultCommand(
        new RunCommand(
            () -> arcadeDriveSubsystem.arcadeDrive(
                -controller.getLeftY(),
                -controller.getRightX()
            ),
            arcadeDriveSubsystem
        )
    );
    new JoystickButton(controller, XboxController.Button.kA.value)
    .onTrue(new ToggleArm(armSubsystem));

    new JoystickButton(controller, XboxController.Button.kB.value)
    .whileTrue(new ShooterCommand(shooterSubsystem,()->3.0));


  }


}
