package edu.kis.powp.jobs2d.command;

import edu.kis.powp.jobs2d.Job2dDriver;

public class SetPositionCommand extends DriverCommand
{
    private int x;
    private int y;

    public SetPositionCommand(Job2dDriver driver, int x, int y)
    {
        super(driver);
        this.x = x;
        this.y = y;
    }

    @Override
    public void execute()
    {
        if(driver == null)
        {
            throw new IllegalArgumentException("Driver cannot be null");
        }

        driver.setPosition(x, y);
    }
}
