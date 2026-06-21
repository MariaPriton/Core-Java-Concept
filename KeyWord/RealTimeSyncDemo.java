package KeyWord;

import java.time.LocalDateTime;

import java.text.SimpleDateFormat;
import java.util.Date;

class TradingSystem {
    private final Object lock = new Object();

    public void executeTrade(String traderName) {
        synchronized (lock) {
            // Get synchronized timestamp
            String timestamp = new SimpleDateFormat("HH:mm:ss.SSS").format(new Date());
            System.out.println(traderName + " executed trade at " + timestamp);
        }
    }
}

class Trader extends Thread {
    private final TradingSystem system;
    private final String traderName;

    public Trader(TradingSystem system, String traderName) {
        this.system = system;
        this.traderName = traderName;
    }

    @Override
    public void run() {
        for (int i = 0; i < 3; i++) {
            system.executeTrade(traderName);
            try {
                Thread.sleep(500); // simulate delay
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}

public class RealTimeSyncDemo {
    public static void main(String[] args) {
        TradingSystem system = new TradingSystem();

        // Multiple traders acting in real-time
        Trader t1 = new Trader(system, "Trader A");
        Trader t2 = new Trader(system, "Trader B");
        Trader t3 = new Trader(system, "Trader C");

        t1.start();
        t2.start();
        t3.start();
    }
}
