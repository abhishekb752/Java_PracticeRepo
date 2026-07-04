package Java_RoadMap.Phase1_Fundamentals.D_Enums;

public class D2_Dishes {
    public static void main(String[] args){
        Z1_Dishes bhature = Z1_Dishes.CholeBhature;
        System.out.println(bhature.getClass().getSimpleName());
        System.out.println("Holy! I love "+bhature+", Plus they are cheap too!, only about Rs."+bhature.price+" And Solid "+bhature.LevelOFDeliciousness+" out of 10 taste!");
    }
}
