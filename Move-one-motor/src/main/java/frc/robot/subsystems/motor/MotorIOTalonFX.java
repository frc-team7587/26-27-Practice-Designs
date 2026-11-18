package frc.robot.subsystems.motor;

import com.ctre.phoenix6.hardware.TalonFX;

public class MotorIOTalonFX implements MotorIO {
    private final TalonFX motor = new TalonFX(0);

    @Override
    public void setMotorSpeed(double speed) {
        motor.set(speed);
    }

    @Override
    public void stop() {
        motor.stopMotor();
    }
}