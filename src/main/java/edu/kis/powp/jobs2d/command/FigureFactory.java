package edu.kis.powp.jobs2d.command;

// Factory
public class FigureFactory {

    public static ComplexCommand getRectangle(int x, int y, int width, int height) {

        return new ComplexCommandBuilder()
                .addCommand(new SetPositionCommand(x, y))
                .addCommand(new OperateToCommand(x + width, y))
                .addCommand(new OperateToCommand(x + width, y + height))
                .addCommand(new OperateToCommand(x, y + height))
                .addCommand(new OperateToCommand(x, y))
                .build();
    }

    public static ComplexCommand getTriangle() {

        return new ComplexCommandBuilder()
                .addCommand(new SetPositionCommand(0, -50))
                .addCommand(new OperateToCommand(50, 50))
                .addCommand(new OperateToCommand(-50, 50))
                .addCommand(new OperateToCommand(0, -50))
                .build();
    }
}