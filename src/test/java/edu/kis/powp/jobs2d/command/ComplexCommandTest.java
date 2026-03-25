package edu.kis.powp.jobs2d.command;

import edu.kis.powp.jobs2d.Job2dDriver;

import java.util.ArrayList;
import java.util.List;

public class ComplexCommandTest
{
    public static void main(String[] args)
    {
        Job2dDriver driver1 = new Job2dDriver()
        {
            @Override
            public void setPosition(int i, int i1)
            {
                System.out.println("1. Set position to " + i + " " + i1);
            }

            @Override
            public void operateTo(int i, int i1)
            {
                System.out.println("1. Operate to " + i + " " + i1);
            }
        };

        Job2dDriver driver2 = new Job2dDriver()
        {
            @Override
            public void setPosition(int i, int i1)
            {
                System.out.println("2. Set position to " + i + " " + i1);
            }

            @Override
            public void operateTo(int i, int i1)
            {
                System.out.println("2. Operate to " + i + " " + i1);
            }
        };

        List<DriverCommand> commands = new ArrayList<>();
        commands.add(new SetPositionCommand(driver1, 10, 10));
        commands.add(new OperateToCommand(driver2, 20, 10));
        commands.add(new OperateToCommand(driver1, 20, 20));
        commands.add(new OperateToCommand(driver2, 10, 20));
        commands.add(new OperateToCommand(driver1, 10, 10));

        DriverCommand complexCommand = new ComplexCommand(commands);
        complexCommand.execute();

        System.out.println();

        complexCommand.setDriver(driver1);
        complexCommand.execute();
    }
}
