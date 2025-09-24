// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

/**
 * The Constants class provides a convenient place for teams to hold robot-wide numerical or boolean
 * constants. This class should not be used for any other purpose. All constants should be declared
 * globally (i.e. public static). Do not put anything functional in this class.
 *
 * <p>It is advised to statically import this class (or one of its inner classes) wherever the
 * constants are needed, to reduce verbosity.
 */
public final class Constants {

     // Swerve Module CAN IDs
     public static final class SwerveConstants {
      // Front Left Module
      public static final int FL_DRIVE_ID = 1;
      public static final int FL_ANGLE_ID = 2;
      public static final int FL_CANCODER_ID = 3;
      
      // Front Right Module
      public static final int FR_DRIVE_ID = 4;
      public static final int FR_ANGLE_ID = 5;
      public static final int FR_CANCODER_ID = 6;
      
      // Back Left Module
      public static final int BL_DRIVE_ID = 7;
      public static final int BL_ANGLE_ID = 8;
      public static final int BL_CANCODER_ID = 9;
      
      // Back Right Module
      public static final int BR_DRIVE_ID = 10;
      public static final int BR_ANGLE_ID = 11;
      public static final int BR_CANCODER_ID = 12;
      
      // Physical dimensions (meters)
      public static final double CHASSIS_WIDTH = 0.755; // 75.5 cm
      public static final double CHASSIS_LENGTH = 0.755; // 75.5 cm
      
      // Speed limits
      public static final double MAX_SPEED_MPS = 4.5; // meters per second
      public static final double MAX_ANGULAR_VELOCITY = Math.PI * 2; // radians per second
  }
  
  // Elevator Constants
  public static final class ElevatorConstants {
      public static final int ELEVATOR_MOTOR_ID = 13;
      
      // PID values for position control
      public static final double kP = 0.1;
      public static final double kI = 0.0;
      public static final double kD = 0.01;
      public static final double kFF = 0.0;
      
      // Position setpoints (in motor rotations)
     // public static final double HOME_HEIGHT = 0.0;
      public static final double L2_HEIGHT = 25.0; // rotations for L2
      public static final double L3_HEIGHT = 50.0; // rotations for L3
      
      // Soft limits
      public static final double MIN_HEIGHT = 0.0;
      public static final double MAX_HEIGHT = 60.0;
      
      // Motion constraints
      public static final double MAX_VELOCITY = 100.0; // RPM
      public static final double MAX_ACCELERATION = 200.0; // RPM/s
  }
  
  // Arm Constants
  public static final class ArmConstants {
      public static final int ARM_MOTOR_ID = 14;
      public static final int ROLLER_MOTOR_ID = 15;
      
      // Scoring speeds
      public static final double ROLLER_SPEED = 0.8; // 80% power
      public static final double ARM_DEPLOY_SPEED = 0.5;
      
      // Timing
      public static final double SCORE_DURATION = 1.0; // seconds
  }
  
  // Driver Controls
  public static final class DriverConstants {
      public static final int DRIVER_PORT = 0;
      public static final double DEADBAND = 0.05;
      
      // Button mappings (Xbox controller)
      public static final int SCORE_L2_BUTTON = 1; // A button
      public static final int SCORE_L3_BUTTON = 2; // B button
  }
}
