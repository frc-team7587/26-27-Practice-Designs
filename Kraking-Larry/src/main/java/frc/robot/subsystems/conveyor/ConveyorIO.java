package frc.robot.subsystems.conveyor;

import org.littletonrobotics.junction.AutoLog;

public interface ConveyorIO {
  @AutoLog
  public static class ConveyorIOInputs {}

  /**
   * Updates the set of loggable inputs.
   *
   * @param inputs The set of loggable inputs to update.
   */
  default void updateInputs(ConveyorIOInputs inputs) {}

  /**
   * Sets the speed of the conveyor motor.
   *
   * @param speed The speed to set the conveyor motor to.
   */
  default void setConveyorSpeed(double speed) {}

  /** Sets conveyor motor with direct voltage for characterization. */
  default void setConveyorVoltage(double volts) {}
}
