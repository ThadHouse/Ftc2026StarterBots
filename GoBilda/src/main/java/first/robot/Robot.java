// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package first.robot;

import org.wpilib.driverstation.Gamepad;
import org.wpilib.framework.OpModeRobot;
import org.wpilib.system.DataLogManager;

/**
 * The methods in this class are called automatically corresponding to each mode, as described in
 * the TimedRobot documentation. If you change the name of this class or the package after creating
 * this project, you must also update the Main.java file in the project.
 */
public class Robot extends OpModeRobot {

  private final Launcher launcher = new Launcher();
  private final Gamepad gamepad = new Gamepad(Constants.GAMEPAD_PORT);
  private final Drive drive = new Drive();

  public Launcher getLauncher() {
    return launcher;
  }

  public Gamepad getGamepad() {
    return gamepad;
  }

  public Drive getDrive() {
    return drive;
  }

  /**
   * This function is run when the robot is first started up and should be used for any
   * initialization code.
   */
  public Robot() {
    DataLogManager.start();
  }
}
