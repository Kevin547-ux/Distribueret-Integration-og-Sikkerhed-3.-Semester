package traad;

public class SharedString {
    private String value = "";

    public synchronized void setString(String value) {
        this.value = value;
    }

    public synchronized String getString() {
        return value;
    }
}
