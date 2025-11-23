package soal1.logic;

import soal1.core.MenuAction;
import soal1.utility.InputHandler;

public class ProcessUserDataCommand implements MenuAction {

    private final UserDataProcessor processor;
    private final InputHandler outputHandler;

    public ProcessUserDataCommand(UserDataProcessor processor, InputHandler outputHandler) {
        this.processor = processor;
        this.outputHandler = outputHandler;
    }

    @Override
    public void execute() {
        outputHandler.printMessage("Error: Command requires context. Use FeatureMenu.");
    }

    public void execute(String name, int year) {
        String result = processor.processData(name, year);
        outputHandler.printMessage("Hello, " + name + "! Birth Year: " + year);
        outputHandler.printMessage("Processing Result: " + result);
    }

    @Override
    public String getTitle() {
        return "Simple User Data Processing";
    }
}