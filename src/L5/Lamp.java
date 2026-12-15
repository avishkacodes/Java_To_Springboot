package L5;

public class Lamp {
    boolean isOn;

    void turnOn()
    {
        isOn = true;
        System.out.println("Wow!! Light is Turned on..");
    }

    void turnOff()
    {
        isOn = false;
        System.out.println("Umm!! Light is Turned off..");
    }
}
