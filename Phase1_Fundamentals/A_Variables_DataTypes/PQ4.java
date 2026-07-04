package Java_RoadMap.Phase1_Fundamentals.A_Variables_DataTypes;
import java.util.Scanner;

// Scanning Input and converting it to a different datatype

public class PQ4 {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args){

        System.out.print("Enter a new number: ");
        String s1 = sc.next();
        System.out.println(s1.getClass().getSimpleName());

        int x = Integer.parseInt(s1);
        System.out.print(x);
    }
}
