package edu.kis.powp.jobs2d.commands;

import edu.kis.powp.jobs2d.Job2dDriver;

public class ShapesFactory {
    public static ComplexCommand createRectangle(Job2dDriver driver, int x, int y, int width, int height) {
        ComplexCommand commands = new ComplexCommand();
        commands.addCommand(new SetPositionCommand(x,y,driver));
        commands.addCommand(new OperateToCommand(x + width,y,driver));
        commands.addCommand(new OperateToCommand(x+width,y+height,driver));
        commands.addCommand(new OperateToCommand(x,y+height,driver));
        commands.addCommand(new OperateToCommand(x,y,driver));
        return commands;
    }

    public static ComplexCommand createCircle(Job2dDriver driver, int centerx, int centery, int radius) {
        ComplexCommand commands = new ComplexCommand();
        final int segments = 256;
        int x0 = (int) Math.round(centerx + radius);
        int y0 = (int) Math.round(centery);
        commands.addCommand(new SetPositionCommand(x0, y0, driver));
        for (int i = 1; i <= segments; i++) {
            double angle = 2 * Math.PI * i / segments;
            int x = (int) Math.round(centerx + radius * Math.cos(angle));
            int y = (int) Math.round(centery + radius * Math.sin(angle));
            commands.addCommand(new OperateToCommand(x, y, driver));
        }
        return commands;
    }

    public static ComplexCommand createTriangle(Job2dDriver driver, int x1,int y1, int x2,int y2, int x3, int y3) {
        ComplexCommand commands = new ComplexCommand();

        commands.addCommand(new SetPositionCommand(x1,y1,driver));
        commands.addCommand(new OperateToCommand(x2,y2,driver));
        commands.addCommand(new OperateToCommand(x3,y3,driver));
        commands.addCommand(new OperateToCommand(x1,y1,driver));
        return commands;
    }

}