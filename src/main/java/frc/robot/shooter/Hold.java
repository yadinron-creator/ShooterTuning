package frc.robot.shooter;

import java.util.function.Supplier;

public class Hold extends Shoot{

    public Hold(Supplier<Double> velocity){
        super(velocity);
    }

    @Override
    public boolean isFinished() {
        return false;
    }
}