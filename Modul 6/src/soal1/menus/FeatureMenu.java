package soal1.menus;

import soal1.core.AbstractMenu;
import soal1.utility.InputHandler;
import soal1.logic.ProcessUserDataCommand;

public class FeatureMenu extends AbstractMenu {

    private final ProcessUserDataCommand command;

    public FeatureMenu(InputHandler inputHandler, ProcessUserDataCommand command) {
        super("Simple User Data Processing", inputHandler);
        this.command = command;
    }

    @Override
    protected void displayMenu() {
        inputHandler.printMessage("\n--- " + getTitle() + " ---");
        inputHandler.printMessage("1. Start Input Process (" + command.getTitle() + ")");
        inputHandler.printMessage("0. Return to Main Menu");
    }

    @Override
    public void execute() {
        int choice;
        do {
            displayMenu();
            choice = inputHandler.scanInt("Select an action");

            if (choice == 1) {
                String name = inputHandler.scanString("Enter Your Name");
                int year = inputHandler.scanInt("Enter Your Birth Year");

                inputHandler.printMessage("\n--- Executing Command ---");
                command.execute(name, year);
                inputHandler.printMessage("------------------------\n");
            } else if (choice != 0) {
                inputHandler.printMessage("Invalid choice.");
            }
        } while (choice != 0);
    }
}