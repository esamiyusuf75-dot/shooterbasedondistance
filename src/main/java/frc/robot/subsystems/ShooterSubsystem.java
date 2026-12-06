package frc.robot.subsystems;

import com.revrobotics.spark.SparkLowLevel.MotorType;

import org.littletonrobotics.junction.Logger;

import com.revrobotics.spark.SparkMax;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants.shooterConstants;

public class ShooterSubsystem extends SubsystemBase {

    private final SparkMax shooterMotor = new SparkMax(shooterConstants.kshooterMotorCanId, MotorType.kBrushless);
    private double currentSpeed=shooterMotor.get();
        

    public void setSpeed(double speed){
        currentSpeed=Math.max(-1,1);
        shooterMotor.set(currentSpeed);
    }

    public Double getRPM(){
        return shooterMotor.getEncoder().getVelocity();
    }

    public void stop(){
        shooterMotor.set(0);
    }
        
    @Override
    public void periodic(){
        Logger.recordOutput("shooter/MotorHız:", currentSpeed);
        Logger.recordOutput("shooter/MotorRPM:", getRPM());
    }

}
