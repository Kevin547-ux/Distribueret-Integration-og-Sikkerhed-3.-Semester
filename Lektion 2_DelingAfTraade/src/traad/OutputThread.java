package traad;

public class OutputThread extends Thread {
    private SharedString shared;

    public OutputThread(SharedString shared) {
        this.shared = shared;
    }

    @Override
    public void run() {
        while (true) {
            try {
                Thread.sleep(3000); // 3 sekunder
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            System.out.println(shared.getString());
        }
    }
}
