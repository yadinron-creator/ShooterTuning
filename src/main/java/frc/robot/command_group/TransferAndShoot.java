package frc.robot.command_group;

import edu.wpi.first.wpilibj2.command.ParallelCommandGroup;
import edu.wpi.first.wpilibj2.command.SequentialCommandGroup;
import frc.robot.shooter.Accelerate;
import frc.robot.shooter.Hold;
import frc.robot.spindexer.Spin;

import java.util.function.Supplier;

public class TransferAndShoot extends SequentialCommandGroup {

    public TransferAndShoot(Supplier<Double> spindexerSpeed, Supplier<Double> shooterSpeed) {
        addCommands(
                new Accelerate(shooterSpeed).withTimeout(3),
                new ParallelCommandGroup(
                        new Hold(shooterSpeed),
                        new Spin(spindexerSpeed)
                )
        );
    }
}