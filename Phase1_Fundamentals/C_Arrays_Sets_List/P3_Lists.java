package Java_RoadMap.Phase1_Fundamentals.C_Arrays_Sets_List;

import java.util.ArrayList;
import java.util.Scanner;

public class P3_Lists {

    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args){

        ArrayList<Integer> List = new ArrayList<Integer>();
        // Slower than Arrays

        List.add(1);
        List.add(2);

        System.out.println(List.get(0)); // Returns the Index value

        List.set(1, 9);

        System.out.println(List);


    }
}
