package Java_RoadMap.Phase1_Fundamentals.E_Map_HashMaps_More;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class E1_Maps {

    static Scanner sc = new Scanner (System.in);
    public static void  main( String[] args){

        //Just like Key-Value Pair in Python. ( Dictionary )
        Map<String, Double> gpa = new HashMap<String, Double>();
        // Map gpa = new TreeMap(); -> will Keep Values in Ordered way.

        gpa.put("Tim", 9.7);
        gpa.put("Sam", 9.1);
        // Key should always be unique. Trying to put another value in a Already Existing Key Overwrites it.
        gpa.put("Sam", 8.7);

        System.out.println(gpa);

        System.out.println(gpa.containsValue(8.7)); // Can Easily check whether such a Value exist in the HashMap
        System.out.println(gpa.containsKey("Sam")); // Can Easily check whether such a Key exist in the HashMap
        //Else it will return Null

        gpa.clear(); // Clears the HashMap
        boolean check = gpa.isEmpty();// Check if the HashMap is Empty or not.

        // used gpa.get("key") to get desired value.

    }
}
