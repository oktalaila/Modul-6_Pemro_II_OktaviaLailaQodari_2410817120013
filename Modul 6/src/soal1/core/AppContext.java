package soal1.core;

import soal1.menus.MainMenu;
import soal1.utility.InputHandler;
import soal1.logic.UserDataProcessor;
import soal1.logic.ProcessUserDataCommand;

public class AppContext {

    private final MainMenu mainMenu;

    public AppContext() {
        InputHandler inputHandler = new InputHandler();
        UserDataProcessor processor = new UserDataProcessor();

        ProcessUserDataCommand featureCommand = new ProcessUserDataCommand(processor, inputHandler);

        this.mainMenu = new MainMenu(inputHandler, featureCommand);
    }

    public void startApplication() {
        mainMenu.execute();
    }
}