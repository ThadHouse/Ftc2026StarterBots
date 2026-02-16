package first.robot;

import org.wpilib.hardware.expansionhub.ExpansionHubMotor;
import org.wpilib.hardware.expansionhub.ExpansionHubServo;
import org.wpilib.system.Timer;

import first.robot.Constants.LauncherConstants;

public class Launcher {
    private ExpansionHubMotor launcherMotor = new ExpansionHubMotor(LauncherConstants.USB_PORT,
            LauncherConstants.MOTOR_PORT);
    private ExpansionHubServo leftFeederServo = new ExpansionHubServo(LauncherConstants.USB_PORT,
            LauncherConstants.LEFT_FEEDER_SERVO_PORT);
    private ExpansionHubServo rightFeederServo = new ExpansionHubServo(LauncherConstants.USB_PORT,
            LauncherConstants.RIGHT_FEEDER_SERVO_PORT);

    private enum LaunchState {
        IDLE,
        SPIN_UP,
        LAUNCH,
        LAUNCHING
    }

    private LaunchState launchState = LaunchState.IDLE;
    private Timer feedTimer = new Timer();
    private Timer shotTimer = new Timer();

    public Launcher() {
        launcherMotor.setDistancePerCount(LauncherConstants.ENCODER_DISTANCE_PER_PULSE);
        launcherMotor.setFloatOn0(false);
        var pidConstants = launcherMotor.getVelocityPidConstants();

        pidConstants.setPID(LauncherConstants.KP, LauncherConstants.KI, LauncherConstants.KD);
        pidConstants.setFF(LauncherConstants.KS, LauncherConstants.KV, LauncherConstants.KA);

        launcherMotor.setPercentagePower(0);

        leftFeederServo.setContinousRotationMode(true);
        rightFeederServo.setContinousRotationMode(true);

        leftFeederServo.setReversed(true);
        leftFeederServo.set(LauncherConstants.STOP_SPEED);
        rightFeederServo.set(LauncherConstants.STOP_SPEED);

        leftFeederServo.setEnabled(true);
        rightFeederServo.setEnabled(true);
        launcherMotor.setEnabled(true);
    }

    public void startLauncher() {
        launcherMotor.setVelocitySetpoint(LauncherConstants.LAUNCH_RPS);
    }

    public void stopLauncher() {
        launcherMotor.setVelocitySetpoint(LauncherConstants.STOP_SPEED);
    }

    public boolean launch(boolean shotRequested) {
        switch (launchState) {
            case IDLE:
                if (shotRequested) {
                    launchState = LaunchState.SPIN_UP;
                    shotTimer.restart();
                }
                break;
            case SPIN_UP:
                launcherMotor.setVelocitySetpoint(LauncherConstants.LAUNCH_RPS);
                if (launcherMotor.getEncoderVelocity() >= LauncherConstants.MIN_LAUNCH_RPS) { // Minimum velocity
                    launchState = LaunchState.LAUNCH;
                }
                break;
            case LAUNCH:
                leftFeederServo.set(LauncherConstants.FULL_SPEED);
                rightFeederServo.set(LauncherConstants.FULL_SPEED);
                feedTimer.restart();
                launchState = LaunchState.LAUNCHING;
                break;
            case LAUNCHING:
                if (feedTimer.get() >= LauncherConstants.FEED_TIME_SECONDS) {
                    leftFeederServo.set(LauncherConstants.STOP_SPEED);
                    rightFeederServo.set(LauncherConstants.STOP_SPEED);

                    if (shotTimer.get() > LauncherConstants.TIME_BETWEEN_SHOTS_SECONDS) {
                        launchState = LaunchState.IDLE;
                        return true;
                    }
                }
                break;
        }
        return false;
    }
}
