package edu.kis.powp.jobs2d.events;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Consumer;

import edu.kis.powp.jobs2d.AbstractDriver;
import edu.kis.powp.jobs2d.drivers.DriverManager;
import edu.kis.powp.jobs2d.drivers.adapter.CurrentDriverAdapter;
import edu.kis.powp.jobs2d.magicpresets.FiguresJane;

public class SelectTestFigureJaneOptionListener implements ActionListener {

    public static final String FIGURE_JANE = "Figure Jane";

    private final DriverManager driverManager;
    private final Map<String, Consumer<AbstractDriver>> figureScripts = new LinkedHashMap<>();

    public SelectTestFigureJaneOptionListener(DriverManager driverManager) {
        this.driverManager = driverManager;
        figureScripts.put(FIGURE_JANE, FiguresJane::figureScript);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Consumer<AbstractDriver> script = figureScripts.get(e.getActionCommand());
        if (script != null) {
            AbstractDriver adapter = new CurrentDriverAdapter(driverManager);
            script.accept(adapter);
        }
    }
}