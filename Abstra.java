abstract class Vehicle{
    abstract void moveforward();
}
class Car extends Vehicle{
    void moveforward(){
        System.out.println("Forward");
    }

}

public class Abstra {
    public static void main(String[] args) {
        Car c1=new Car();
        c1.moveforward();
         
    }
    
}
