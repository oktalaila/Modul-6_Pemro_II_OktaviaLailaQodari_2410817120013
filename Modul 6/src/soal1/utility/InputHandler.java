package soal1.utility;

import java.util.Scanner;

public class InputHandler implements MessageWriter {
    private final Scanner scanner = new Scanner(System.in);

    public int scanInt(String prompt) {
        System.out.print(prompt + " (Number): ");
        while (!scanner.hasNextInt()) {
            System.out.println("Invalid input. Please enter a number.");
            scanner.next();
            System.out.print(prompt + " (Number): ");
        }
        int result = scanner.nextInt();
        this.consumeNewline();
        return result;
    }

    public String scanString(String prompt) {
        System.out.print(prompt + " (Text): ");
        return scanner.nextLine();
    }

    @Override
    public void printMessage(String message) {
        System.out.println(message);
    }

    private void consumeNewline() {
        if (scanner.hasNextLine()) {
            scanner.nextLine();
        }
    }
}