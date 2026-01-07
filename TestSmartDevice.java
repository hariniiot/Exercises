interface SmartDevice {
void turnOn();
void turnOff();
}

class SmartLight implements SmartDevice {
public void turnOn() {
System.out.println("Smart Light ON");
}

public void turnOff() {
System.out.println("Smart Light OFF");
}
}

class SmartFan implements SmartDevice {
public void turnOn() {
System.out.println("Smart Fan ON");
}

public void turnOff() {
System.out.println("Smart Fan OFF");
}
}

class TestSmartDevice {
public static void main(String[] args) {
SmartDevice light = new SmartLight();
SmartDevice fan = new SmartFan();

light.turnOn();
light.turnOff();

fan.turnOn();
fan.turnOff();
}
}
