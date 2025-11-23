package soal1.menus;

import soal1.core.AbstractMenu;
import soal1.core.MenuAction;
import soal1.utility.InputHandler;
import soal1.logic.ProcessUserDataCommand;

import java.util.LinkedHashMap;
import java.util.Map;

public class MainMenu extends AbstractMenu {

    private final Map<Integer, MenuAction> menuItems;

    public MainMenu(InputHandler inputHandler, ProcessUserDataCommand featureCommand) {
        super("Main OOP CLI Application", inputHandler);
        this.menuItems = new LinkedHashMap<>();

        menuItems.put(1, new FeatureMenu(inputHandler, featureCommand));
    }

    @Override
    protected void displayMenu() {
        inputHandler.printMessage("\n=== " + getTitle() + " ===");
        for (Map.Entry<Integer, MenuAction> entry : menuItems.entrySet()) {
            inputHandler.printMessage(entry.getKey() + ". " + entry.getValue().getTitle());
        }
        inputHandler.printMessage("0. Exit Application");
    }

    @Override
    public void execute() {
        int choice;
        do {
            displayMenu();
            choice = inputHandler.scanInt("Enter your choice");

            if (menuItems.containsKey(choice)) {
                menuItems.get(choice).execute();
            } else if (choice != 0) {
                inputHandler.printMessage("Invalid choice. Try again.");
            }
        } while (choice != 0);
        inputHandler.printMessage("Application Shutting Down.");
    }
}