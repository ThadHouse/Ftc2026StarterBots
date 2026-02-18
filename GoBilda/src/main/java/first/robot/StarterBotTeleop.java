package first.robot;

import org.wpilib.driverstation.Gamepad;
import org.wpilib.opmode.PeriodicOpMode;
import org.wpilib.opmode.Teleop;

@Teleop(name = "Starter Bot Teleop", group = "Starter Bot")
public class StarterBotTeleop extends PeriodicOpMode {

    private static final int GAMEPAD_PORT = 0;
    private final Gamepad gamepad = new Gamepad(GAMEPAD_PORT)

    public StarterBotTeleop(Robot robot) {

    }

    @Override
    public void periodic() {

        robot.drive.arcadeDrive(-gamepad.getLeftY(), gamepad.getRightX());

        /*
         * Here we give the user control of the speed of the launcher motor without automatically
         * queuing a shot.
         */
        if (gamepad.getNorthFaceButton()) {
            robot.launcher.startLauncher();
        } else if (gamepad.getEastFaceButton()) {
            robot.launcher.stopLauncher();
        }

        robot.launcher.launch(gamepad.getRightBumperButton());

        // TODO telemetry
    }
}
