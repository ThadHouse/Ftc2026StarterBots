package first.robot;

import org.wpilib.drive.DifferentialDrive;
import org.wpilib.hardware.expansionhub.ExpansionHubMotor;

public class Drive {
    private static final int USB_PORT = 0;
    private static final int LEFT_MOTOR_PORT = 1;
    private  static final int RIGHT_MOTOR_PORT = 2;
    private final ExpansionHubMotor leftMotor = new ExpansionHubMotor(USB_PORT, LEFT_MOTOR_PORT);
    private final ExpansionHubMotor rightMotor = new ExpansionHubMotor(USB_PORT, RIGHT_MOTOR_PORT);

    DifferentialDrive drive;

    public Drive() {
        leftMotor.setReversed(true);
        rightMotor.setReversed(false);
        leftMotor.setFloatOn0(false);
        rightMotor.setFloatOn0(false);

        leftMotor.setPercentagePower(0);
        rightMotor.setPercentagePower(0);

        leftMotor.setEnabled(true);
        rightMotor.setEnabled(true);

        drive = new DifferentialDrive(leftMotor::setPercentagePower, rightMotor::setPercentagePower);
    }

    public void arcadeDrive(double forward, double rotation) {
        drive.arcadeDrive(forward, rotation);
    }

    public void stopMotors() {
        drive.tankDrive(0, 0);
    }

    public void resetEncoders() {
        leftMotor.resetEncoder();
        rightMotor.resetEncoder();
    }
}
