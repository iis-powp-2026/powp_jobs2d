package edu.kis.powp.jobs2d.command;

import edu.kis.powp.jobs2d.Job2dDriver;

import java.util.ArrayList;
import java.util.List;

public class CommandShapesFactory
{
    public static ComplexCommand getRectangle(Job2dDriver driver, int topLeftX, int topLeftY, int width, int height)
    {
        List<DriverCommand> commands = new ArrayList<>();

        commands.add(new SetPositionCommand(driver, topLeftX, topLeftY));
        commands.add(new OperateToCommand(driver, topLeftX + width, topLeftY));
        commands.add(new OperateToCommand(driver, topLeftX + width, topLeftY - height));
        commands.add(new OperateToCommand(driver, topLeftX, topLeftY - height));
        commands.add(new OperateToCommand(driver, topLeftX, topLeftY));

        return new ComplexCommand(commands);
    }

    public static ComplexCommand getTriangle(Job2dDriver driver, int x1, int y1, int x2, int y2, int x3, int y3)
    {
        List<DriverCommand> commands = new ArrayList<>();

        commands.add(new SetPositionCommand(driver, x1, y1));
        commands.add(new OperateToCommand(driver, x2, y2));
        commands.add(new OperateToCommand(driver, x3, y3));
        commands.add(new OperateToCommand(driver, x1, y1));

        return new ComplexCommand(commands);
    }
}
