package first.robot;

import org.wpilib.driverstation.Gamepad;
import org.wpilib.opmode.Autonomous;
import org.wpilib.opmode.PeriodicOpMode;

@Autonomous(name = "Starter Bot Auto", group = "Starter Bot")
public class StarterBotAuto extends PeriodicOpMode {
    private final Robot robot;

    public StarterBotAuto(Robot robot) {
        this.robot = robot;
    }

    private enum AutonomousState {
        LAUNCH,
        WAIT_FOR_LAUNCH,
        DRIVING_AWAY_FROM_GOAL,
        ROTATING,
        DRIVING_OFF_LINE,
        COMPLETE;
    }

    private AutonomousState autonomousState = AutonomousState.LAUNCH;

    private int shotsToFire = 3;

    @Override
    public void periodic() {

        switch (autonomousState) {
            case LAUNCH:
                robot.launcher.launch(true);
                autonomousState = AutonomousState.WAIT_FOR_LAUNCH;
                break;
            case WAIT_FOR_LAUNCH:
                if (robot.launcher.launch(false)) {
                    shotsToFire -= 1;
                    if (shotsToFire > 0) {
                        autonomousState = AutonomousState.LAUNCH;
                    } else {
                        robot.drive.stopMotors();
                        robot.drive.resetEncoders();
                        autonomousState = AutonomousState.DRIVING_AWAY_FROM_GOAL;
                    }
                }
                break;
            case DRIVING_AWAY_FROM_GOAL:
                robot.drive.arcadeDrive(0.5, 0);
            }
    }

}
