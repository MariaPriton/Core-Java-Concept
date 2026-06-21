package KeyWord;

class TrafficSignal {
    private String color;

    public synchronized void changeSignal(String newColor) {
        color = newColor;
        System.out.println("Signal changed to: " + color);
    }

    public synchronized String getSignal() {
        return color;
    }
}

public class TrafficSyncDemo {
    public static void main(String[] args) {
        TrafficSignal signal = new TrafficSignal();

        Thread t1 = new Thread(() -> signal.changeSignal("GREEN"));
        Thread t2 = new Thread(() -> signal.changeSignal("RED"));
        Thread t3 = new Thread(() -> signal.changeSignal("YELLOW"));

        t1.start();
        t2.start();
        t3.start();
    }
}
