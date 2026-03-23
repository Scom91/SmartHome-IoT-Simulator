public class SmartThermostat extends SmartDevice {

    private float targetTemperature;

    public SmartThermostat(String id, String name) {
        super(id, name);
        this.targetTemperature = 0.0f;
    }

    public void setTargetTemperature(float temp) {
        if (temp >= 10.0f && temp <= 30.0f) {
            this.targetTemperature = temp;
            System.out.println(getName() + " a fost setat la " + targetTemperature + " grade Celsius.");
        } else {
            System.out.println("Eroare: Temperatura trebuie să fie între 10 și 30 de grade!");
        }
    }

    public float getTargetTemperature() {
        return targetTemperature;
    }
}