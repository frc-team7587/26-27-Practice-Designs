package frc.robot.subsystems.motor;

import com.ctre.phoenix6.hardware.TalonFX;

import frc.robot.Configs;

public class MotorIOTalonFX implements MotorIO {
    private final TalonFX motor;

    public MotorIOTalonFX(TalonFX motor) {
        this.motor = motor;
        var talonFXConfigurator = motor.getConfigurator();
        talonFXConfigurator.apply(Configs.config);
    }

    @Override
    public void setMotorSpeed(double speed) {
        motor.set(speed);
    }

    @Override
    public void stop() {
        motor.stopMotor();
    }
}