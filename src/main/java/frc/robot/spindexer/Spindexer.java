package frc.robot.spindexer;

import com.spikes2212.command.genericsubsystem.smartmotorcontrollersubsystem.SmartMotorControllerGenericSubsystem;
import com.spikes2212.util.smartmotorcontrollers.TalonFXWrapper;
import frc.robot.RobotMap;

public class Spindexer extends SmartMotorControllerGenericSubsystem {

    private static final String NAME = "spindexer";

    private static Spindexer instance;
    private final TalonFXWrapper talonFXWrapper;

    public static Spindexer getInstance() {
        if (instance == null) {
            instance = new Spindexer(NAME, new TalonFXWrapper(RobotMap.CAN.SPINDEXER_TALON_FX_ID));
        }
        return instance;
    }

    private Spindexer(String name, TalonFXWrapper talonFXWrapper) {
        super(name, talonFXWrapper);
        this.talonFXWrapper = talonFXWrapper;
        configureDashboard();
    }


    @Override
    public void configureDashboard() {
        namespace.putNumber("Current velocity", () -> talonFXWrapper.getVelocity());
    }
}