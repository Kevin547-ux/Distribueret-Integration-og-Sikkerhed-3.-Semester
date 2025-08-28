package traad;

public class Main {
    public static void main(String[] args) {
        SharedString shared = new SharedString();

        InputThread inputThread = new InputThread(shared);
        OutputThread outputThread = new OutputThread(shared);

        inputThread.start();
        outputThread.start();
    }
}
