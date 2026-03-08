package edu.kis.powp.jobs2d.events;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import edu.kis.powp.jobs2d.drivers.DriverManager;
import edu.kis.powp.jobs2d.magicpresets.FiguresJoe;

public class SelectTestFigureOptionListener implements ActionListener {

	private DriverManager driverManager;
	private final int patternId;

	public SelectTestFigureOptionListener(DriverManager driverManager, int patternId) {
		this.driverManager = driverManager;
		this.patternId = patternId;
	}

	@Override
	public void actionPerformed(ActionEvent e) {

		if (patternId == 1) {
			FiguresJoe.figureScript1(driverManager.getCurrentDriver());
		} else if (patternId == 2) {
			FiguresJoe.figureScript2(driverManager.getCurrentDriver());
		}
	}
}
