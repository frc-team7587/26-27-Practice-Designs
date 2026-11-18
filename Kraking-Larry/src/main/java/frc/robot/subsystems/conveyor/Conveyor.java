package frc.robot.subsystems.conveyor;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import edu.wpi.first.wpilibj2.command.sysid.SysIdRoutine;

public class Conveyor extends SubsystemBase {
  private final ConveyorIO io;

  public Conveyor(ConveyorIO io) {
    this.io = io;
  }

  public Command transportBalls() {
    return startEnd(
        () -> io.setConveyorSpeed(ConveyorConstants.kForwardsSpeed),
        () -> io.setConveyorSpeed(0));
  }

  public Command transportBallsReverse() {
    return startEnd(
        () -> io.setConveyorSpeed(ConveyorConstants.kBackwardsSpeed),
        () -> io.setConveyorSpeed(0));
  }

  @Override
  public void periodic() {
    // This method will be called once per scheduler run
  }
}
