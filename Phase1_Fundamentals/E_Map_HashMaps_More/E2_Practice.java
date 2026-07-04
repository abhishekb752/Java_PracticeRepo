package Java_RoadMap.Phase1_Fundamentals.E_Map_HashMaps_More;

import java.util.HashMap;
import java.util.Map;

class E2_Practice {

    // To Store a String, and count the number of times each Letter how many times it appears and Store it in a HashMap.

    static void main(String[] args){

        String s1 = "This is Just a practice session of HashMaps!";

        Map<Character,Integer> Count = new HashMap<>();

        for ( char i : s1.toLowerCase().toCharArray()){
            /*
            if (Count.containsKey(i)){
                int old = Count.get(i);
                old+=1;
                Count.put(i,old);
            }
            else if ( i == ' ') continue;

            else Count.put(i, 1);*/ // -> Use of if-else With 3 LookUps -> Put, Get, containsKey.


            // Using only 2 Lookups

            if (i == ' ') continue;

            Count.put(i, Count.getOrDefault(i,0)+1);



        }

        System.out.println(Count);
    }
}
