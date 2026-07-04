package Java_RoadMap.Phase1_Fundamentals.D_Enums;

public enum Z1_Dishes {
    // These Names below are Objects, not Strings.
    /*For String:
    Type = String
    Object = "Rahul"

    For enum:
    Type = Z1_Dishes
    Object = CholeBhature*/

    IdliSambhar(7, 70), CholeBhature(10,160), Rajma(8.5,80), Kadi(7,60), GrilledChicken(10,250);

    final double LevelOFDeliciousness;
    final double price;

    Z1_Dishes(double taste, double price){
        this.LevelOFDeliciousness = taste;
        this.price = price;
    }
}
