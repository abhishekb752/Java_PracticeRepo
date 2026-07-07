package Java_RoadMap.Phase1_Fundamentals.SomeOOPS;

abstract class vehicle{

    int no_of_tyres;
    abstract void startEngine();

}

class car extends vehicle{
    car() {
        no_of_tyres = 4;
    }
    void startEngine(){

        System.out.println("Car Starts with a key");

    }
}

class scooter extends vehicle{

    scooter() {
        no_of_tyres = 2;
    }
    void startEngine(){

        System.out.println("Scooter Starts with a kick");
    }
}
public class Abstraction {

    static void main (String[] args){

        car c1 = new car();
        c1.startEngine();

        scooter s1 = new scooter();
        s1.startEngine();
    }
}
