import java.util.ArrayList;

public class HomeHub {

    private ArrayList<SmartDevice> devices;

    public HomeHub() {
        this.devices = new ArrayList<>();
    }

    public void addDevice(SmartDevice device) {
        devices.add(device);
        System.out.println("Aparat conectat la Hub: " + device.getName());
    }

    public void showAllDevices() {
        System.out.println("\n=== STATUS CASĂ INTELIGENTĂ ===");

        for (SmartDevice device : devices) {
            String stare = device.isTurnedOn() ? "PORNIT" : "OPRIT";
            System.out.println("- " + device.getName() + " | Stare: " + stare);
        }
        System.out.println("===============================\n");
    }

    public void turnOffAll() {
        System.out.println("\n[Sistem] Oprire generală inițiată...");
        for (SmartDevice device : devices) {
            if (device.isTurnedOn()) {
                device.turnOff();
            }
        }
    }
}