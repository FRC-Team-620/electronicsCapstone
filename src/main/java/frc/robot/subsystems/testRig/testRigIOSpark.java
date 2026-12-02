package frc.robot.subsystems.testRig;

import com.revrobotics.PersistMode;
import com.revrobotics.ResetMode;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;
import com.revrobotics.spark.config.SparkMaxConfig;

public class testRigIOSpark implements testRigIO {
  private SparkMax motor;
  private SparkMaxConfig config;

  public testRigIOSpark(int motorID) {
    config = new SparkMaxConfig();
    config.idleMode(IdleMode.kCoast).smartCurrentLimit(5).voltageCompensation(12).inverted(false);

    motor = new SparkMax(motorID, MotorType.kBrushless);
    motor.configure(config, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
  }

  @Override
  public void setVoltage(double voltage) {
    motor.set(voltage);
  }
}
