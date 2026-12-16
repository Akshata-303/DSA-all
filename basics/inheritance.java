package basics;

//Base class
class Vehicle{
    String vehicleNumber;
    public Vehicle(String vehicleNumber){
        this.vehicleNumber = vehicleNumber;
    }

    public void honk(){
        System.out.println("Honk!!!!!");
    }

    public void print(){
        System.out.println("vehicle number: " + vehicleNumber );
    }
}

//derived class
class Car extends Vehicle{
    int wheels = 4;
    public Car(String vehicleNumber){
        super(vehicleNumber);
    }

    public void Wheels(){
        System.out.println("no of wheels is " + wheels);
    }
}

//derived class
class Bus extends Vehicle{
    public Bus(String vehicleNumber){
        super(vehicleNumber);
    }
}

public class inheritance {
    public static void main(String[] args){
        Car c1 = new Car("KA21B7878");
        c1.honk();
        c1.print();
        c1.Wheels();

        Bus b1 = new Bus("MH67HD256478");
        b1.print();



    }
    
}
