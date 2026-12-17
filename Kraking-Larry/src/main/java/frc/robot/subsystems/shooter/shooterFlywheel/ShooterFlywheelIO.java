package frc.robot.subsystems.shooter.shooterFlywheel;

import org.littletonrobotics.junction.AutoLog;
import static edu.wpi.first.units.Units.Amps;
import static edu.wpi.first.units.Units.Celsius;
import static edu.wpi.first.units.Units.RadiansPerSecond;
import static edu.wpi.first.units.Units.Volts;
import edu.wpi.first.units.measure.AngularVelocity;
import edu.wpi.first.units.measure.Current;
import edu.wpi.first.units.measure.Temperature;
import edu.wpi.first.units.measure.Voltage;

public interface ShooterFlywheelIO {
  @AutoLog
  public static class ShooterFlywheelIOInputs {
    public boolean connected = false;
    public double position = 0.0;
    public Voltage voltage = Volts.of(0.0);
    public AngularVelocity velocity = RadiansPerSecond.of(0.0);
    public Current current = Amps.of(0.0);
    public Temperature temperature = Celsius.of(0.0);
  }

  /**
   * Updates the set of loggable inputs.
   *
   * @param inputs The set of loggable inputs to update.
   */
  public default void updateInputs(ShooterFlywheelIOInputs inputs) {}

  /**
   * Applies a specific voltage to the shooter flywheel.
   *
   * @param volts The voltage that the shooter flywheel gets set to.
   */
  public default void setVoltage(Voltage voltage) {}

  /**
   * Sets the speed of the shooter flywheel.
   *
   * @param speed The speed thats the shooter flywheel gets set to.
   */
  public default void setSpeed(double speed) {}

  /** Stops the shooter flywheel. */
  public default void stop() {
    setVoltage(Volts.of(0.0));
  }
}
