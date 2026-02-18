package first.robot;

import org.wpilib.hardware.expansionhub.ExpansionHubMotor;
import org.wpilib.hardware.expansionhub.ExpansionHubServo;
import org.wpilib.system.Timer;

public class Launcher {
    private static final class LauncherConstants {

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
