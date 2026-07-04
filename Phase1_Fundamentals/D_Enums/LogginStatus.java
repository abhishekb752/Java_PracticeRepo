package Java_RoadMap.Phase1_Fundamentals.D_Enums;

public enum LogginStatus {
    Active(1), Inactice(2), Pending(3);
    private int i;
    LogginStatus(int i){
        this.i= i;
    }

    public int code(){
        return i;
    }
}
