// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import java.io.File;
import java.util.function.DoubleSupplier;

import edu.wpi.first.wpilibj.Filesystem;
import edu.wpi.first.wpilibj.TimedRobot;
import edu.wpi.first.wpilibj2.command.CommandScheduler;
import frc.robot.controller.Driver;
import frc.robot.subsystems.ScoreL2Subsystem;
import frc.robot.subsystems.ScoreL3Subsystem;
import frc.robot.subsystems.SwerveSubsystem;

/**
 * The methods in this class are called automatically corresponding to each mode, as described in
 * the TimedRobot documentation. If you change the name of this class or the package after creating
 * this project, you must also update the Main.java file in the project.
 */
public class Robot extends TimedRobot {
  RobotContainer m_robotContainer;

  File swerveConfigDirectory;
  SwerveSubsystem swerve;

  Driver driver;
  ScoreL2Subsystem scoreL2;
  ScoreL3Subsystem scoreL3;

  private boolean scoringL2 = false;
  private boolean scoringL3 = false;

  public Robot() {
    // Instantiate our RobotContainer.  This will perform all our button bindings, and put our
    // autonomous chooser on the dashboard.
    m_robotContainer = new RobotContainer();
    driver = new Driver(Constants.DriverConstants.DRIVER_PORT);
    swerveConfigDirectory = new File(Filesystem.getDeployDirectory(), "swerve");
    swerve = new SwerveSubsystem(swerveConfigDirectory);
    scoreL2 = new ScoreL2Subsystem();
    scoreL3 = new ScoreL3Subsystem();
  }

  /**
   * This function is called every 20 ms, no matter the mode. Use this for items like diagnostics
   * that you want ran during disabled, autonomous, teleoperated and test.
   *
   * <p>This runs after the mode specific periodic functions, but before LiveWindow and
   * SmartDashboard integrated updating.
   */
  @Override
  public void robotPeriodic() {
    // Runs the Scheduler.  This is responsible for polling buttons, adding newly-scheduled
    // commands, running already-scheduled commands, removing finished or interrupted commands,
    // and running subsystem periodic() methods.  This must be called from the robot's periodic
    // block in order for anything in the Command-based framework to work.
    CommandScheduler.getInstance().run();
  }

  /** This function is called once each time the robot enters Disabled mode. */
  @Override
  public void disabledInit() {}

  @Override
  public void disabledPeriodic() {}

  /** This autonomous runs the autonomous command selected by your {@link RobotContainer} class. */
  @Override
  public void autonomousInit() {
    scoringL2 = false;
    scoringL3 = false;
  }

  /** This function is called periodically during autonomous. */
  @Override
  public void autonomousPeriodic() {}

  @Override
  public void teleopInit() {
    scoringL2 = false;
    scoringL3 = false;
  }

  /** This function is called periodically during operator control. */
  @Override
  public void teleopPeriodic() {
    DoubleSupplier vX = () -> driver.getvX();
    DoubleSupplier vY = () -> driver.getvY();
    DoubleSupplier rotation = () -> driver.getRotation();
    
    if(!scoringL2 && !scoringL3) {
      swerve.drive(vX, vY, rotation, false);
    } else {
      swerve.stop();
    }

    if(driver.wantsToScoreL2() && !scoringL2 && !scoringL3) {
      scoringL2 = true;
      scoreL2.setHeightL2();
    }

    if(scoringL2) {
      if(scoreL2.isAtTarget()) {
        scoreL2.scoreCoral();
      }
    }

    if(!driver.wantsToScoreL2()) {
      scoringL2 = false;
      scoreL2.holdPosition();
    }

    if(driver.wantsToScoreL3() && !scoringL2 && !scoringL3) {
      scoringL3 = true;
      scoreL3.setHeightL3();
    }

    if(scoringL3) {
      if(scoreL3.isAtTarget()) {
        scoreL3.scoreCoral();
      }
    }

    if(!driver.wantsToScoreL3()) {
      scoringL3 = false;
      scoreL3.holdPosition();
    }

   /*  
    if(!scoringL2 && !scoringL3) {
      scoreL2.holdPosition();
      scoreL3.holdPosition();
    } */
  }

  @Override
  public void testInit() {
    // Cancels all running commands at the start of test mode.
    CommandScheduler.getInstance().cancelAll();
  }

  /** This function is called periodically during test mode. */
  @Override
  public void testPeriodic() {}

  /** This function is called once when the robot is first started up. */
  @Override
  public void simulationInit() {}

  /** This function is called periodically whilst in simulation. */
  @Override
  public void simulationPeriodic() {}
}
