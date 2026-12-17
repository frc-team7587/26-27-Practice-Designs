package frc.robot;

import com.ctre.phoenix6.configs.TalonFXConfiguration;

public class Configs {
    public static final TalonFXConfiguration config = new TalonFXConfiguration();

    static {
        config.CurrentLimits.StatorCurrentLimit = 60;
        config.CurrentLimits.StatorCurrentLimitEnable = true;

    }
}