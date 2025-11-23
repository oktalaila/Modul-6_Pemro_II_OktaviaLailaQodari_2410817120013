package soal1.core;

import soal1.utility.InputHandler;

public abstract class AbstractMenu implements MenuAction {

    protected final InputHandler inputHandler;
    protected final String title;

    public AbstractMenu(String title, InputHandler inputHandler) {
        this.title = title;
        this.inputHandler = inputHandler;
    }

    @Override
    public String getTitle() {
        return this.title;
    }

    protected abstract void displayMenu();
}