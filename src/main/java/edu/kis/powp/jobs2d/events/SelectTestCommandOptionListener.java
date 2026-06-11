package edu.kis.powp.jobs2d.events;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import edu.kis.powp.jobs2d.Job2dDriver;
import edu.kis.powp.jobs2d.command.CircleFactory;
import edu.kis.powp.jobs2d.command.ComplexCommand;
import edu.kis.powp.jobs2d.command.RectangleFactory;
import edu.kis.powp.jobs2d.drivers.DriverManager;

public class SelectTestCommandOptionListener implements ActionListener {

    private DriverManager driverManager;

    public SelectTestCommandOptionListener(DriverManager driverManager) {
        this.driverManager = driverManager;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Job2dDriver driver = driverManager.getCurrentDriver();

        ComplexCommand complexCommand = new ComplexCommand();
        String actionCommand = e.getActionCommand();

        if("Rectangle".equals(actionCommand))
            complexCommand = RectangleFactory.createRectangle(-100, -50, 200, 100);
        else if("Circle".equals(actionCommand))
            complexCommand = CircleFactory.createCircle(0, 0, 100);
        else
            complexCommand = RectangleFactory.createRectangle(-100, -100, 200, 200);

        complexCommand.execute(driver);
    }
}
