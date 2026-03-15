package edu.kis.powp.jobs2d.drivers.adapter;

import java.util.function.Supplier;

import edu.kis.legacy.drawer.panel.DrawPanelController;
import edu.kis.legacy.drawer.shape.ILine;
import edu.kis.powp.jobs2d.Job2dDriver;
import edu.kis.powp.jobs2d.features.DrawerFeature;

public class LineDrawerAdapter implements Job2dDriver {

    private final Supplier<ILine> lineFactory;
    private final String name;
    private int startX;
    private int startY;

    public LineDrawerAdapter(Supplier<ILine> lineFactory, String name) {
        this.lineFactory = lineFactory;
        this.name = name;
    }

    @Override
    public void setPosition(int x, int y) {
        this.startX = x;
        this.startY = y;
    }

    @Override
    public void operateTo(int x, int y) {
        DrawPanelController controller = DrawerFeature.getDrawerController();
        ILine line = lineFactory.get();
        line.setStartCoordinates(startX, startY);
        line.setEndCoordinates(x, y);
        controller.drawLine(line);

        startX = x;
        startY = y;
    }

    @Override
    public String toString() {
        return name;
    }
}
