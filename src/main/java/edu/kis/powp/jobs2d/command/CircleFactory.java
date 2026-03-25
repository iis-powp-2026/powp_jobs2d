package edu.kis.powp.jobs2d.command;
import edu.kis.powp.jobs2d.Job2dDriver;

public class CircleFactory{
    public static DriverCommand create(Job2dDriver driver, int cx, int cy, int r){
        ComplexCommand complexCommand = new ComplexCommand();
        int segments = 36;

        double step = 2 * Math.PI / segments;

        complexCommand.addCommand(new SetPositionCommand(driver, cx + r, cy));

        for (int i = 1; i <= segments; i++) {
            double angle = i * step;

            int x = cx + (int)(r * Math.cos(angle));
            int y = cy + (int)(r * Math.sin(angle));

            complexCommand.addCommand(new OperateToCommand(driver, x, y));
        }

        return complexCommand;
    }
}
