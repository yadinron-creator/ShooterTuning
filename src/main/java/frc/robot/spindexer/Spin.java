package frc.robot.spindexer;

import com.spikes2212.command.genericsubsystem.commands.smartmotorcontrollergenericsubsystem.MoveSmartMotorControllerGenericSubsystem;
import com.spikes2212.control.FeedForwardController;
import com.spikes2212.control.FeedForwardSettings;
import com.spikes2212.control.PIDSettings;
import com.spikes2212.dashboard.Namespace;
import com.spikes2212.dashboard.RootNamespace;
import com.spikes2212.util.UnifiedControlMode;

import java.util.function.Supplier;

public class Spin extends MoveSmartMotorControllerGenericSubsystem {

    private static final Namespace namespace = new RootNamespace("spin");
    private static final PIDSettings pid = namespace.addPIDNamespace("pid",
            new PIDSettings(0.005, 0, 0, 0, 0, 1)
    );
    private static final FeedForwardSettings ff = namespace.addFeedForwardNamespace("ff",
            new FeedForwardSettings(0.016, 0.0085, 0, FeedForwardController.ControlMode.LINEAR_VELOCITY)
    );

    public Spin(Supplier<Double> velocity) {
        super(Spindexer.getInstance(), pid, ff, UnifiedControlMode.VELOCITY, velocity, false);
    }

    @Override
    public boolean isFinished() {
        return false;
    }

    public static void updateNamespace() {
        namespace.update();
    }
}