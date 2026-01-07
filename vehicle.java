class vehicle {
String brand;
int speed;

void start() {
System.out.println("vehicle started");
}

void stop() {
System.out.println("vehicle stopped");
}

public static void main(String[] args) {
Car car = new Car();
car.start();
car.openTrunk();
car.stop();

Bike bike = new Bike();
bike.start();
bike.kickStart();
bike.stop();
}
}

class Car extends vehicle {
void openTrunk() {
System.out.println("Car trunk opened");
}
}

class Bike extends vehicle {
void kickStart() {
System.out.println("Bike kick started");
}
}
