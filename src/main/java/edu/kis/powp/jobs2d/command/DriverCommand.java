package edu.kis.powp.jobs2d.command;

import edu.kis.powp.jobs2d.Job2dDriver;

public abstract class DriverCommand
{
    protected Job2dDriver driver = null;

    public DriverCommand(Job2dDriver driver)
    {
        this.driver = driver;
    }

    public void setDriver(Job2dDriver driver)
    {
        this.driver = driver;
    }

    public abstract void execute();
}
