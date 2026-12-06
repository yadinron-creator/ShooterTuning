package frc.robot.shooter;

import java.util.function.Supplier;

public class Accelerate extends Shoot{

    public Accelerate(Supplier<Double> setpoint){
        super(setpoint);
    }

    @Override
    public void end(boolean interrupted) {

    }
}