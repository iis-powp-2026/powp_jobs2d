package edu.kis.powp.jobs2d.command;

import edu.kis.powp.jobs2d.Job2dDriver;

public abstract class DriverCommand
{
    protected Job2dDriver driver;

    protected DriverCommand(Job2dDriver driver)
    {
        this.driver = driver;
    }

    public abstract void execute();
}
