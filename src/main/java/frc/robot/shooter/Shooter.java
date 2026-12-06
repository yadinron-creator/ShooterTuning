package frc.robot.shooter;

import com.spikes2212.command.genericsubsystem.smartmotorcontrollersubsystem.SmartMotorControllerGenericSubsystem;
import com.spikes2212.util.smartmotorcontrollers.TalonFXWrapper;
import frc.robot.RobotMap;

public class Shooter extends SmartMotorControllerGenericSubsystem {

    private static final String NAME = "shooter";

    private final TalonFXWrapper talonFXWrapper;
    private static Shooter instance;

    public static Shooter getInstance() {
        if (instance == null) {
            instance = new Shooter(NAME, new TalonFXWrapper(RobotMap.CAN.SHOOTER_TALON_FX_ID));
        }
        return instance;
    }

    private Shooter(String name, TalonFXWrapper talonFXWrapper) {
        super(name, talonFXWrapper);
        this.talonFXWrapper = talonFXWrapper;
        talonFXWrapper.setInverted(true);
        configureDashboard();
    }

    @Override
    public void configureDashboard() {
        namespace.putNumber("Current velocity", () -> talonFXWrapper.getVelocity());
    }
}