package frc.robot;
import frc.robot.subsystems.intake.Intake;
import frc.robot.Constants.OperatorConstants;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;


public class RobotContainer {

    private final Intake intake = new Intake();

    private final CommandXboxController controller =
      new CommandXboxController(OperatorConstants.kDriveControllerPort);

    public RobotContainer() {
        configureBindings();
    }

    private void configureBindings() {
      controller.b().whileTrue(intake.runIntakeCommand());
      controller.a().whileTrue(intake.reverseIntakeCommand());
    }

    public Command getAutonomousCommand() {
        return null;
    }

  }
