package Java_RoadMap.Phase1_Fundamentals.D_Enums;
import java.util.Scanner;


public class D1_CheckingLogginStats {
    static Scanner sc = new Scanner(System.in);

/*    static LogginStatus Status(int i) {
        if (i == 1) {
            return LogginStatus.INACTIVE;
        } else if (i == 2) {
            return LogginStatus.ACTIVE;
        } else if (i == 3) {
            return LogginStatus.TAKING_TIME;
        } else {
            return null;
        }
    }*/

    public static void main(String[] args) {

        System.out.print("Enter Choice: ");
        int ch = sc.nextInt();
        LogginStatus stat = LogginStatus.Active;

        if ( ch == 1) {
            System.out.println("Person Is Currntly Inactive");
        } else if (stat == LogginStatus.Active) {
            System.out.println("Person is found Active");
        } else if (stat == LogginStatus.Inactice) {
            System.out.println("Login Process in Progress");
        } else if (stat == LogginStatus.Pending){
            System.out.println("Invalid Choice");
        }
        System.out.println();
        for (LogginStatus j : LogginStatus.values()){
            System.out.println(j);
        }

    }
}

