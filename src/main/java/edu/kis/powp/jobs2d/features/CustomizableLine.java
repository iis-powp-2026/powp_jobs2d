package edu.kis.powp.jobs2d.features;


import edu.kis.legacy.drawer.shape.line.AbstractLine;

import java.awt.Color;

public class CustomizableLine extends AbstractLine {
    public CustomizableLine(Color color, float thickness, boolean isDotted) {
        this.color = color;
        this.thickness = thickness;
        this.dotted = isDotted;
    }
}
