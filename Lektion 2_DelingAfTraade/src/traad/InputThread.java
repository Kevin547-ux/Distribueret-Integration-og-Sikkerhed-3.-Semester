package traad;

import java.util.Scanner;

public class InputThread extends Thread {
    private SharedString shared;

    public InputThread(SharedString shared) {
        this.shared = shared;
    }

    @Override
    public void run() {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.print("Indtast en streng: ");
            String input = scanner.nextLine();
            shared.setString(input);
        }
    }
}
