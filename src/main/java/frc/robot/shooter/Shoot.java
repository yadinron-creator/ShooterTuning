package frc.robot.shooter;

import com.spikes2212.command.genericsubsystem.commands.smartmotorcontrollergenericsubsystem.MoveSmartMotorControllerGenericSubsystem;
import com.spikes2212.control.FeedForwardController;
import com.spikes2212.control.FeedForwardSettings;
import com.spikes2212.control.PIDSettings;
import com.spikes2212.dashboard.Namespace;
import com.spikes2212.dashboard.RootNamespace;
import com.spikes2212.util.UnifiedControlMode;

import java.util.function.Supplier;

public class Shoot extends MoveSmartMotorControllerGenericSubsystem {

    private static final Namespace namespace = new RootNamespace("shoot");
    private static final PIDSettings pid = namespace.addPIDNamespace("pid",
            new PIDSettings(0.03, 0, 0, 0, 0.35, 0.2)
    );
    private static final FeedForwardSettings ff = namespace.addFeedForwardNamespace("feedForward",
            new FeedForwardSettings(0.016, 0.0084, 0, FeedForwardController.ControlMode.LINEAR_VELOCITY)
    );

    public Shoot(Supplier<Double> setpoint) {
        super(Shooter.getInstance(), pid, ff, UnifiedControlMode.VELOCITY, setpoint, true);
    }

    public static void updateNamespace(){
        namespace.update();
    }
}