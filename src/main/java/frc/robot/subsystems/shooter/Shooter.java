package frc.robot.subsystems.shooter;

import com.revrobotics.spark.SparkBase;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkLowLevel.MotorType;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class Shooter extends SubsystemBase {
    private final SparkMax shooter1Motor = new SparkMax(ShooterConstants.kShooter1CANID, MotorType.kBrushless);
    private final SparkMax shooter2Motor = new SparkMax(ShooterConstants.kShooter2CANID, MotorType.kBrushless);
    private final SparkMax feederMotor = new SparkMax(ShooterConstants.kFeederCANID, MotorType.kBrushless);

    public Shooter() {
        
    }

    @Override
    public void periodic() {
        // Log motor outputs here
    }

    public void setShooterVoltage(double volts) {
        shooter1Motor.setVoltage(volts);
        shooter2Motor.setVoltage(-volts);
    }

    public void setFeederVoltage(double volts) {
        feederMotor.setVoltage(volts);
    }

    public Command shootFuel() {
        return run(() -> {
            setShooterVoltage(ShooterConstants.kShootVoltage);
            setFeederVoltage(6);
        });
    }

    public Command stopShootingFuel() {
        return run(() -> {
            setShooterVoltage(0);
            setFeederVoltage(0);
        });
    }
}
