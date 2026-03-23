public class SmartLight extends SmartDevice {

    private int brightness;

    public SmartLight(String id, String name) {
        super(id, name);
        this.brightness = 0;
    }
    public void setBrightness(int level) {
        if (level >= 0 && level <= 100) {
            this.brightness = level;
            System.out.println(getName() + " are acum luminozitatea la " + brightness + "%.");
        } else {
            System.out.println("Eroare: Luminozitatea trebuie să fie între 0 și 100.");
        }
    }

    public int getBrightness() {
        return brightness;
    }
}