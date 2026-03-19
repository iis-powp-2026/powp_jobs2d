package edu.kis.powp.jobs2d.command;

import java.util.ArrayList;
import java.util.List;

// Builder
public class ComplexCommandBuilder {
    private List<DriverCommand> commands = new ArrayList<>();

    public ComplexCommandBuilder addCommand(DriverCommand command) {
        this.commands.add(command);
        return this;
    }

    public ComplexCommand build() {
        return new ComplexCommand(commands);
    }
}