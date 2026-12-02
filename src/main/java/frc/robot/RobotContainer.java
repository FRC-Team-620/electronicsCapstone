// Copyright (c) 2021-2026 Littleton Robotics
// http://github.com/Mechanical-Advantage
//
// Use of this source code is governed by a BSD
// license that can be found in the LICENSE file
// at the root directory of this project.

package frc.robot;

// import com.pathplanner.lib.auto.AutoBuilder;
import edu.wpi.first.wpilibj.GenericHID;
import edu.wpi.first.wpilibj.XboxController;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import frc.robot.subsystems.testRig.testRig;
import frc.robot.subsystems.testRig.testRigIOSpark;

/**
 * This class is where the bulk of the robot should be declared. Since Command-based is a
 * "declarative" paradigm, very little robot logic should actually be handled in the {@link Robot}
 * periodic methods (other than the scheduler calls). Instead, the structure of the robot (including
 * subsystems, commands, and button mappings) should be declared here.
 */
public class RobotContainer {
  // Subsystems
  private final testRig testRig1;
  private final testRig testRig2;

  // Controller
  private final CommandXboxController controller = new CommandXboxController(0);

  /** The container for the robot. Contains subsystems, OI devices, and commands. */
  public RobotContainer() {
    switch (Constants.currentMode) {
      case REAL:
        // Real robot, instantiate hardware IO implementations
        testRig1 = new testRig(new testRigIOSpark(10));
        testRig2 = new testRig(new testRigIOSpark(11));
        break;

      case SIM:
        // Sim robot, instantiate physics sim IO implementations
        testRig1 = new testRig(new testRigIOSpark(0));
        testRig2 = new testRig(new testRigIOSpark(0));
        break;

      default:
        // Replayed robot, disable IO implementations
        testRig1 = new testRig(new testRigIOSpark(0));
        testRig2 = new testRig(new testRigIOSpark(0));
        break;
    }

    // Configure the button bindings
    configureButtonBindings();
  }

  /**
   * Use this method to define your button->command mappings. Buttons can be created by
   * instantiating a {@link GenericHID} or one of its subclasses ({@link
   * edu.wpi.first.wpilibj.Joystick} or {@link XboxController}), and then passing it to a {@link
   * edu.wpi.first.wpilibj2.command.button.JoystickButton}.
   */
  private void configureButtonBindings() {
    controller
        .x()
        .whileTrue(
            Commands.run(
                () -> {
                  testRig1.applyVolts(1);
                },
                testRig1));
    controller
        .x()
        .whileFalse(
            Commands.run(
                () -> {
                  testRig1.applyVolts(0);
                },
                testRig1));

    controller
        .b()
        .whileTrue(
            Commands.run(
                () -> {
                  testRig2.applyVolts(1);
                },
                testRig2));
    controller
        .b()
        .whileTrue(
            Commands.run(
                () -> {
                  testRig2.applyVolts(0);
                },
                testRig2));
  }

  /**
   * Use this to pass the autonomous command to the main {@link Robot} class.
   *
   * @return the command to run in autonomous
   */
  public Command getAutonomousCommand() {
    return null;
  }
}
