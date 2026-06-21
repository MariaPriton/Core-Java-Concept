package KeyWord;

class Sensor {
    private int data;

    public synchronized void updateData(int newData) {
        data = newData;
        System.out.println("Sensor updated: " + data);
    }

    public synchronized int readData() {
        return data;
    }
}

public class SensorSyncDemo {
    public static void main(String[] args) {
        Sensor sensor = new Sensor();

        Thread writer = new Thread(() -> {
            for (int i = 1; i <= 5; i++) {
                sensor.updateData(i * 10);
                try { Thread.sleep(300); } catch (InterruptedException e) {}
            }
        });

        Thread reader = new Thread(() -> {
            for (int i = 1; i <= 5; i++) {
                System.out.println("Read sensor: " + sensor.readData());
                try { Thread.sleep(300); } catch (InterruptedException e) {}
            }
        });

        writer.start();
        reader.start();
    }
}
