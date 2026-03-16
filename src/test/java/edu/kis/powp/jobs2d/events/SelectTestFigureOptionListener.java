package edu.kis.powp.jobs2d.events;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Consumer;

import edu.kis.powp.jobs2d.Job2dDriver;
import edu.kis.powp.jobs2d.drivers.DriverManager;
import edu.kis.powp.jobs2d.magicpresets.FiguresJoe;

public class SelectTestFigureOptionListener implements ActionListener {

	public static final String FIGURE_JOE_1 = "Figure Joe 1";
    public static final String FIGURE_JOE_2 = "Figure Joe 2";

	private final DriverManager driverManager;
    private final Map<String, Consumer<Job2dDriver>> figureScripts = new LinkedHashMap<>();	

    public SelectTestFigureOptionListener(DriverManager driverManager) {
        this.driverManager = driverManager;

        figureScripts.put(FIGURE_JOE_1, FiguresJoe::figureScript1);
        figureScripts.put(FIGURE_JOE_2, FiguresJoe::figureScript2);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Consumer<Job2dDriver> script = figureScripts.get(e.getActionCommand());
        if (script != null) {
            script.accept(driverManager.getCurrentDriver());
        }
    }
}
