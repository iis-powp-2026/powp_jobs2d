package edu.kis.powp.jobs2d.command;


public class CircleFactory {
    public static ComplexCommand createCircle(int centerX, int centerY, int radius) {
        ComplexCommand command = new ComplexCommand();
        int segments = 36;
        for(int i = 0; i <= segments; i++) {
            double angle = 2 * Math.PI * i / segments;
            int x = (int) (centerX + radius * Math.cos(angle));
            int y = (int) (centerY + radius * Math.sin(angle));
            if(i == 0)
                command.addCommand(new SetPositionCommand(x, y));
            else
                command.addCommand(new OperateToCommand(x, y));
            
        }
        return command;
    }
}
