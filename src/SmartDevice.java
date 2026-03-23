public class SmartDevice {

    private String id;
    private String name;
    private boolean isTurnedOn;

    public SmartDevice(String id, String name) {
        this.id = id;
        this.name = name;
        this.isTurnedOn = false;
    }

    public void turnOn() {
        isTurnedOn = true;
        System.out.println(name + " a fost PORNIT.");
    }

    public void turnOff() {
        isTurnedOn = false;
        System.out.println(name + " a fost OPRIT.");
    }

    public String getName() {
        return name;
    }

    public boolean isTurnedOn() {
        return isTurnedOn;
    }
}