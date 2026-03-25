package edu.kis.powp.jobs2d.command;

import edu.kis.powp.jobs2d.Job2dDriver;
import java.util.List;

public class ComplexCommand extends DriverCommand
{
    private List<DriverCommand> commands;

    public ComplexCommand(List<DriverCommand> commands)
    {
        super(null);
        this.commands = commands;
    }

    @Override
    public void setDriver(Job2dDriver driver)
    {
        this.driver = driver;

        for(DriverCommand command : commands)
        {
            command.setDriver(driver);
        }
    }

    @Override
    public void execute()
    {
        for(DriverCommand command : commands)
        {
            command.execute();
        }
    }
}
