package Abstract;

abstract class DeviceDriver {
    public abstract void initialize();
    public abstract void readData();
    public abstract void writeData();

    public void shutdown() {
        System.out.println("Shutting down device...");
    }
}

class PrinterDriver extends DeviceDriver {
    @Override
    public void initialize() {
        System.out.println("Initializing printer...");
    }

    @Override
    public void readData() {
        System.out.println("Reading print job...");
    }

    @Override
    public void writeData() {
        System.out.println("Printing data...");
    }
}

class ScannerDriver extends DeviceDriver {
    @Override
    public void initialize() {
        System.out.println("Initializing scanner...");
    }

    @Override
    public void readData() {
        System.out.println("Scanning document...");
    }

    @Override
    public void writeData() {
        System.out.println("Saving scanned data...");
    }
}

public class AbstractSample {
    public static void main(String[] args) {
        DeviceDriver printer = new PrinterDriver();
        printer.initialize();
        printer.readData();
        printer.writeData();
        printer.shutdown();

        DeviceDriver scanner = new ScannerDriver();
        scanner.initialize();
        scanner.readData();
        scanner.writeData();
        scanner.shutdown();
    }
}

