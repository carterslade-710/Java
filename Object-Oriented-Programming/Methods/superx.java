package Methods;

class Vehicle {
    int speed = 60;

    Vehicle(int speed) {
        this.speed = speed;
    }

    void display() {
        System.out.println("Vehicle speed: " + speed);
    }
}

class Car extends Vehicle {
    int speed = 120;

    Car(int baseSpeed, int carSpeed) {
        super(baseSpeed);
        this.speed = carSpeed;
    }

    @Override
    void display() {
        super.display();
        System.out.println("Car speed: " + speed);
        System.out.println("Base speed via super: " + super.speed);
    }

    public static void main(String[] args) {
        Car c = new Car(70, 140);
        c.display();
    }
}