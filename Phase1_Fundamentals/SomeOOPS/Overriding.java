package Java_RoadMap.Phase1_Fundamentals.SomeOOPS;

class Test {

     void show (){
        System.out.println("Not Overridden yet");
    }
}

class Overriding extends Test {

     void show (){
        System.out.println("Overridden");
    }

    static void main (String[] args ){
        Test nov = new Test();
        Overriding ov = new Overriding();
        ov.show();
        nov.show();
    }
}


