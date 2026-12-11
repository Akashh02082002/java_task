class Car extends Vehicle{
    public Car(String brand,String model,String fuel){
        super(brand,model,fuel);
    }
    void display(){
        super.display();
        System.out.println("Car brand name "+brand+" and model name is "+model+" and fuel type is "+fuel);
    }
}

class Bike extends Car{
    public Bike(String brand,String model,String fuel){
        super(brand,model,fuel);
    }
    void dispaly(){
        super.display();
        System.out.println("Bike brand name "+brand+" and model name is "+model+" and fuel type is "+fuel);
    }
}

public class Vehicle{

    String brand;
    String model;
    String fuel;

    public Vehicle(String brand,String model ,String fuel){
        this.brand=brand;
        this.model=model;
        this.fuel=fuel;
    }

    void display(){
        System.out.println("Vehicle brand name "+brand+" and model name is "+model+" and fuel type is "+fuel);
    }
    public static void main(String [] args){
        Bike b = new Bike("BMW","X100","pertol");
        b.display();
    }
}