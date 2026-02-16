package first.robot;

import org.wpilib.driverstation.Gamepad;
import org.wpilib.opmode.PeriodicOpMode;
import org.wpilib.opmode.Teleop;

@Teleop(name = "Starter Bot Teleop", group = "Starter Bot")
public class StarterBotTeleop extends PeriodicOpMode {

    private final Launcher launcher;
    private final Gamepad gamepad;
    private final Drive drive;

    public StarterBotTeleop(Robot robot) {
        this.launcher = robot.getLauncher();
        this.gamepad = robot.getGamepad();
        this.drive = robot.getDrive();
    }

    @Override
    public void periodic() {

        drive.arcadeDrive(-gamepad.getLeftY(), gamepad.getRightX());

        /*
         * Here we give the user control of the speed of the launcher motor without automatically
         * queuing a shot.
         */
        if (gamepad.getNorthFaceButton()) {
            launcher.startLauncher();
        } else if (gamepad.getEastFaceButton()) {
            launcher.stopLauncher();
        }

        launcher.launch(gamepad.getRightBumperButton());

        // TODO telemetry
    }

}
