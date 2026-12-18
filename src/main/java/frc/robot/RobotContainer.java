package frc.robot;

import frc.robot.subsystems.intake.Intake;
import edu.wpi.first.wpilibj2.command.button.CommandPS5Controller;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.Command;

public class RobotContainer {

  private final Intake intake = new Intake();

  private final CommandPS5Controller controller = new CommandPS5Controller(0);

  public RobotContainer() {
    configureButtonBindings();
  }

  private void configureButtonBindings() {

    controller.R1()
        .onTrue(Commands.runOnce(intake::intake, intake))
        .onFalse(Commands.runOnce(intake::stop, intake));

    controller.L1()
        .onTrue(Commands.runOnce(intake::outtake, intake))
        .onFalse(Commands.runOnce(intake::stop, intake));

  }

  public Command getAutonomousCommand() {
    return null;
  }
}