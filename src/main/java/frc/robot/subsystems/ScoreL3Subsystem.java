package frc.robot.subsystems;

import edu.wpi.first.wpilibj2.command.SubsystemBase;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkBase.ControlType;
import com.revrobotics.spark.SparkBase.PersistMode;
import com.revrobotics.spark.SparkBase.ResetMode;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.SparkClosedLoopController;
import com.revrobotics.spark.config.SparkMaxConfig;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;
import com.revrobotics.RelativeEncoder;
import edu.wpi.first.wpilibj.Timer;
import frc.robot.Constants.ElevatorConstants;
import frc.robot.Constants.ArmConstants;

public class ScoreL3Subsystem extends SubsystemBase {
    private final SparkMax elevatorMotor;
    private final SparkMax armMotor;
    
    private final SparkClosedLoopController elevatorPID;
    private final RelativeEncoder elevatorEncoder;
    
    private final Timer scoreTimer;
    private boolean isScoring;
    private boolean shouldReturnHome;
    private boolean hasScored;
    
    public ScoreL3Subsystem() {
        elevatorMotor = new SparkMax(ElevatorConstants.ELEVATOR_MOTOR_ID, MotorType.kBrushless);
        SparkMaxConfig elevatorConfig = new SparkMaxConfig();
        elevatorConfig.idleMode(IdleMode.kBrake);
        elevatorConfig.smartCurrentLimit(40);
        
        elevatorConfig.closedLoop
            .pidf(ElevatorConstants.kP, ElevatorConstants.kI, 
                  ElevatorConstants.kD, ElevatorConstants.kFF)
            .outputRange(-1, 1);
        
        elevatorMotor.configure(elevatorConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
        elevatorPID = elevatorMotor.getClosedLoopController();
        elevatorEncoder = elevatorMotor.getEncoder();
        
        armMotor = new SparkMax(ArmConstants.ARM_MOTOR_ID, MotorType.kBrushless);
        SparkMaxConfig armConfig = new SparkMaxConfig();
        armConfig.idleMode(IdleMode.kBrake);
        armConfig.smartCurrentLimit(30);
        armMotor.configure(armConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
        
        scoreTimer = new Timer();
        isScoring = false;
        shouldReturnHome = false;
        hasScored = false;
    }
    
    public void setHeightL3() {
        elevatorPID.setReference(ElevatorConstants.L3_HEIGHT, ControlType.kMAXMotionPositionControl);
        shouldReturnHome = false;
        hasScored = false;
    }
    
    public void holdPosition() {
        double currentPosition = elevatorEncoder.getPosition();
        elevatorPID.setReference(currentPosition, ControlType.kMAXMotionPositionControl);
    }
    
    public void scoreCoral() {
        if (!isScoring) {
            isScoring = true;
            scoreTimer.restart();
            
            armMotor.set(ArmConstants.ARM_DEPLOY_SPEED);
        }
    }

    public void returnHome() {
        elevatorPID.setReference(-ElevatorConstants.L3_HEIGHT, ControlType.kMAXMotionPositionControl);
        shouldReturnHome = false;
    }

    public boolean isAtTarget() {
        double error = Math.abs(elevatorEncoder.getPosition() - ElevatorConstants.L3_HEIGHT);
        return error < 2.0;
    }

    public boolean hasCompletedScoring() {
        return hasScored;
    }
    
    public void stop() {
        elevatorMotor.stopMotor();
        armMotor.stopMotor();
        isScoring = false;
        shouldReturnHome = false;
        hasScored = false;
    }
    
    @Override
    public void periodic() {
        if (isScoring && scoreTimer.hasElapsed(ArmConstants.SCORE_DURATION)) {
            armMotor.set(0);
            isScoring = false;
            hasScored = true;
            shouldReturnHome = true;
        }
        
        if(shouldReturnHome && hasScored && !isScoring)  {
            returnHome();
        }
    }
}
