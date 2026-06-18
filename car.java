// Vehicle Interface
interface Vehicle {
    void changeGear(int gear);
    void speedUp(int speed);
    void applyBrakes(int speed);
}

// Bicycle Class
class Bicycle implements Vehicle {
    public void changeGear(int gear) {
        System.out.println("Bicycle gear changed to: " + gear);
    }

    public void speedUp(int speed) {
        System.out.println("Bicycle speed increased by: " + speed);
    }

    public void applyBrakes(int speed) {
        System.out.println("Bicycle speed decreased by: " + speed);
    }
}

// Bike Class
class Bike implements Vehicle {
    public void changeGear(int gear) {
        System.out.println("Bike gear changed to: " + gear);
    }

    public void speedUp(int speed) {
        System.out.println("Bike speed increased by: " + speed);
    }

    public void applyBrakes(int speed) {
        System.out.println("Bike speed decreased by: " + speed);
    }
}

// Car Class
class car implements Vehicle {
    public void changeGear(int gear) {
        System.out.println("Car gear changed to: " + gear);
    }

    public void speedUp(int speed) {
        System.out.println("Car speed increased by: " + speed);
    }

    public void applyBrakes(int speed) {
        System.out.println("Car speed decreased by: " + speed);
    }



    public static void main(String[] args) {
        Vehicle bicycle = new Bicycle();
        bicycle.changeGear(2);
        bicycle.speedUp(10);
        bicycle.applyBrakes(5);

        System.out.println();

        Vehicle bike = new Bike();
        bike.changeGear(3);
        bike.speedUp(20);
        bike.applyBrakes(10);

        System.out.println();

        Vehicle car = new car();
        car.changeGear(4);
        car.speedUp(50);
        car.applyBrakes(20);
    }
}