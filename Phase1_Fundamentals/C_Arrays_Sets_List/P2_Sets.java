package Java_RoadMap.Phase1_Fundamentals.C_Arrays_Sets_List;
import java.util.HashSet;
import java.util.Set;

public class P2_Sets {


    static void main(String[] args){

        P2_Sets x = new P2_Sets(); // Default Constructor(no-arg) created by Compiler, not JVM, it has a super(); function in it.

        Set<Integer> set = new HashSet<>();
        // Set<Integer> set = new TreeSet<Integer>(); -> Keeps Elements in ordered way instead of unordered
        set.add(2);
        set.add(4);
        set.add(6);
        set.add(8);

        System.out.println(set.contains(4));

        set.remove(4);
        /*int size = set.size();*/
        System.out.println(set);

    }
}
