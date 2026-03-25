package edu.kis.powp.jobs2d.command;

import edu.kis.powp.jobs2d.Job2dDriver;

public class DriverCommandTest
{
    public static void main(String[] args)
    {
        Job2dDriver driver1 = new Job2dDriver()
        {
            @Override
            public void setPosition(int i, int i1)
            {
                System.out.println("Set position to " + i + " " + i1);
            }

            @Override
            public void operateTo(int i, int i1)
            {
                System.out.println("Operate to " + i + " " + i1);
            }
        };

        Job2dDriver driver2 = new Job2dDriver()
        {
            @Override
            public void setPosition(int i, int i1)
            {
                System.out.println("Set position to " + i + " " + i1);
            }

            @Override
            public void operateTo(int i, int i1)
            {
                System.out.println("Operate to " + i + " " + i1);
            }
        };


        DriverCommand c1 = new SetPositionCommand(driver1, 10, 10);
        DriverCommand c2 = new OperateToCommand(driver1, 20, 10);
        DriverCommand c3 = new OperateToCommand(driver1, 20, 20);

        c1.execute();
        c2.execute();

        c3.setDriver(driver2);
        c3.execute();
    }
}
