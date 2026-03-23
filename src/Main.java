public class Main {
    public static void main(String[] args) {

        HomeHub hubBucuresti = new HomeHub();

        SmartLight becBucatarie = new SmartLight("L01", "Bec Bucătărie");
        SmartLight becDormitor = new SmartLight("L02", "Bec Dormitor");
        SmartThermostat termostatHol = new SmartThermostat("T01", "Termostat Hol");

        System.out.println("--- INIȚIALIZARE SISTEM ---");
        hubBucuresti.addDevice(becBucatarie);
        hubBucuresti.addDevice(becDormitor);
        hubBucuresti.addDevice(termostatHol);

        System.out.println("\n--- SIMULARE ACȚIUNI ---");
        becBucatarie.turnOn();
        becBucatarie.setBrightness(80);

        termostatHol.turnOn();
        termostatHol.setTargetTemperature(23.5f);

        hubBucuresti.showAllDevices();

        hubBucuresti.turnOffAll();

        hubBucuresti.showAllDevices();
    }
}