package frc.robot.subsystems.shooter;

import com.revrobotics.spark.SparkBase;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkLowLevel.MotorType;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class Shooter extends SubsystemBase {
    private final SparkMax shooterMotor = new SparkMax(ShooterConstants.kShooterCANID, MotorType.kBrushless);
    private final SparkMax feederMotor = new SparkMax(ShooterConstants.kFeederCANID, MotorType.kBrushless);
    private final SparkMax supportMotor = new SparkMax(ShooterConstants.kShooterCANID, MotorType.kBrushless);

    public Shooter() {
        
    }

    @Override
    public void periodic() {
        // Log motor outputs here
    }

    public void setShooterVoltage(double volts) {
        shooterMotor.setVoltage(volts);
    }

    public void setFeederVoltage(double volts) {
        feederMotor.setVoltage(volts);
    }

    public void setSupportVoltage(double volts) {
        supportMotor.setVoltage(volts);
    }

    public Command shootFuel() {
        return run(() -> {
            setShooterVoltage(ShooterConstants.kShootVoltage);
            setFeederVoltage(6);
        });
    }
}
