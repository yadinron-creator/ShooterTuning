// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import com.spikes2212.dashboard.Namespace;
import com.spikes2212.dashboard.RootNamespace;
import edu.wpi.first.wpilibj.TimedRobot;
import edu.wpi.first.wpilibj2.command.CommandScheduler;
import frc.robot.command_group.TransferAndShoot;
import frc.robot.shooter.Shoot;

import java.util.function.Supplier;

public class Robot extends TimedRobot {

    private final Namespace namespace = new RootNamespace("robot");

    public Robot() {
//        Supplier<Double> spindexerVelocity = namespace.addConstantDouble("spindexer target velocity", 0);
//        Supplier<Double> shooterVelocity = namespace.addConstantDouble("shooter target velocity", 0);
//        namespace.putCommand("start - shooter + spindexer",
//                new TransferAndShoot(spindexerVelocity, shooterVelocity));

        Supplier<Double> targetVelocity = namespace.addConstantDouble("shoot", 0);
        namespace.putCommand("startShoot", new Shoot(targetVelocity));
    }

    @Override
    public void robotPeriodic() {
        CommandScheduler.getInstance().run();
        namespace.update();
        Shoot.updateNamespace();
    }

    @Override
    public void disabledInit() {
        CommandScheduler.getInstance().cancelAll();
    }

    @Override
    public void disabledPeriodic() {

    }

    @Override
    public void autonomousInit() {

    }

    @Override
    public void autonomousPeriodic() {

    }

    @Override
    public void teleopInit() {

    }

    @Override
    public void teleopPeriodic() {

    }

    @Override
    public void testInit() {
        CommandScheduler.getInstance().cancelAll();
    }

    @Override
    public void testPeriodic() {

    }

    @Override
    public void simulationInit() {

    }

    @Override
    public void simulationPeriodic() {

    }
}
