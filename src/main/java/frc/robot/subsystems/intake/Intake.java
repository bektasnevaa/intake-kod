package frc.robot.subsystems.intake;

import com.ctre.phoenix6.hardware.TalonFX;

import edu.wpi.first.math.system.plant.DCMotor;
import edu.wpi.first.math.system.plant.LinearSystemId;
import edu.wpi.first.wpilibj.simulation.DCMotorSim;
import edu.wpi.first.math.util.Units;
import edu.wpi.first.wpilibj.RobotController;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class Intake extends SubsystemBase {

    private final TalonFX motor;
    private static final DCMotor kMotor = DCMotor.getKrakenX60(IntakeConstants.MOTOR_COUNT);

    private final DCMotorSim sim = new DCMotorSim(
            LinearSystemId.createDCMotorSystem(
                    kMotor,
                    IntakeConstants.MOI,
                    IntakeConstants.GEAR_RATIO),
            kMotor);

    public Intake() {
        motor = new TalonFX(IntakeConstants.MOTOR_ID);
    }

    public void setVoltage(double voltage) {
        motor.setVoltage(voltage);
    }

    public void intake() {
        setVoltage(IntakeConstants.INTAKE_VOLTAGE);
    }

    public void outtake() {
        setVoltage(IntakeConstants.OUTTAKE_VOLTAGE);
    }

    public void stop() {
        motor.stopMotor();
    }

    public Command runIntakeCommand() {
        return startEnd(this::intake, this::stop);
    }

    public Command reverseIntakeCommand() {
        return startEnd(this::outtake, this::stop);
    }

    @Override
    public void simulationPeriodic() {

        var motorSim = motor.getSimState();

        motorSim.setSupplyVoltage(
                RobotController.getBatteryVoltage());

        double appliedVoltage = motorSim.getMotorVoltage();

        sim.setInputVoltage(appliedVoltage);
        sim.update(IntakeConstants.LOOP_PERIOD_SECS);

        double velocityRPM = Units.radiansPerSecondToRotationsPerMinute(
                sim.getAngularVelocityRadPerSec());

        double current = sim.getCurrentDrawAmps();

        SmartDashboard.putNumber("Intake/VelocityRPM", velocityRPM);
        SmartDashboard.putNumber("Intake/Voltage", appliedVoltage);
        SmartDashboard.putNumber("Intake/Current", current);
    }

}