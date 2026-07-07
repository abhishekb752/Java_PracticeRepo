package Java_RoadMap.Phase1_Fundamentals.SomeOOPS;


// Achieved Multiple Inheritance through Interfaces in Java
interface I1{
    void show();
}
interface I2{
    void display();
}

class test implements I1,I2{

    public void show(){
        System.out.println("First Interface");
    }

    public void display(){
        System.out.println("Second Interface");
    }
}
public class Interfaces {

    public static void main (String[] args){

        test t1 = new test();

        t1.display();
        t1.show();
    }
}
