// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package first.robot;

/**
 * The Constants class provides a convenient place for teams to hold robot-wide
 * numerical or boolean
 * constants. This class should not be used for any other purpose. All constants
 * should be declared
 * globally (i.e. public static). Do not put anything functional in this class.
 *
 * <p>
 * It is advised to statically import this class (or one of its inner classes)
 * wherever the
 * constants are needed, to reduce verbosity.
 */
public final class Constants {
  public static final int GAMEPAD_PORT = 0;

  public static final class DriveConstants {
    public static final int USB_PORT = 0;
    public static final int LEFT_MOTOR_PORT = 1;
    public static final int RIGHT_MOTOR_PORT = 2;
  }

  public static final class LauncherConstants {

    public static final int USB_PORT = 0;
    public static final int MOTOR_PORT = 0;
    public static final int LEFT_FEEDER_SERVO_PORT = 0;
    public static final int RIGHT_FEEDER_SERVO_PORT = 2;

    public static final int MOTOR_ENCODER_CPR = 28;
    public static final double ENCODER_DISTANCE_PER_PULSE = 1.0 / MOTOR_ENCODER_CPR; // Distance units in
                                                                                     // rotations

    public static final double KP = 0.16666;
    public static final double KI = 0.0;
    public static final double KD = 0.0;
    public static final double KS = 0.56532;
    public static final double KA = 0.17586;
    public static final double KV = 0.13448;

    public static final double LAUNCH_RPS = 40; // Launcher wheel speed in rotations per second
    public static final double MIN_LAUNCH_RPS = 35; // Minimum acceptable launcher wheel speed for launching

    public static final double FEED_TIME_SECONDS = 0.20; // The feeder servos run this long when a shot is requested.
    public static final double TIME_BETWEEN_SHOTS_SECONDS = 2.0; // Minimum time between shots.
    public static final double STOP_SPEED = 0.0; // We send this power to the servos when we want them to stop.
    public static final double FULL_SPEED = 1.0;
  }
}
