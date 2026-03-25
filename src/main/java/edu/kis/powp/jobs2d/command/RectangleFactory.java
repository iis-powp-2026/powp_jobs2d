package edu.kis.powp.jobs2d.command;

import edu.kis.powp.jobs2d.Job2dDriver;

public class RectangleFactory {
    public static DriverCommand create(Job2dDriver driver, int x, int y, int width, int height) {
        ComplexCommand complexCommand = new ComplexCommand();

        complexCommand.addCommand(new SetPositionCommand(driver, x, y));

        complexCommand.addCommand(new OperateToCommand(driver, x + width, y));
        complexCommand.addCommand(new OperateToCommand(driver, x + width, y + height));
        complexCommand.addCommand(new OperateToCommand(driver, x, y + height));
        complexCommand.addCommand(new OperateToCommand(driver, x, y));

        return complexCommand;
    }
}
