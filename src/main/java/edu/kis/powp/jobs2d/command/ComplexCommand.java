package edu.kis.powp.jobs2d.command;

import java.util.ArrayList;
import java.util.List;
import edu.kis.powp.jobs2d.Job2dDriver;


public class ComplexCommand implements DriverCommand {
    private List<DriverCommand> commands;

    public ComplexCommand() {
        this.commands = new ArrayList<>();
    }

    public ComplexCommand(List<DriverCommand> commands) {
        this.commands = commands;
    }

    public void addCommand(DriverCommand command) {
        this.commands.add(command);
    }

    @Override
    public void execute(Job2dDriver driver) {
        for(DriverCommand command : this.commands)
            command.execute(driver);
    }
}
