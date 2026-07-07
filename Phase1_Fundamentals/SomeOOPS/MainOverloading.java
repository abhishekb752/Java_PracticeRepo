package Java_RoadMap.Phase1_Fundamentals.SomeOOPS;

public class MainOverloading {

    static void main(String[] args){
        System.out.println(1);
        main(5);
        main(4,5,6,7);

    }
    static void main ( int a){
        System.out.println("int method");
    }

    //Use of Variable arguments / varargs

    static void main (int... a ){
        System.out.println("varargs method");
    }
}
