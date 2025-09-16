// HotDogStand.java
public class HotDogStand {
    private int standID;
    private int hotDogsSold;

    // Constructor
    public HotDogStand(int id, int sold) {
        this.standID = id;
        this.hotDogsSold = sold;
    }

    // Method increments hot dogs sold
    public void justSold() {
        hotDogsSold++;
    }

    // Getter
    public int getHotDogsSold() {
        return hotDogsSold;
    }

    public int getStandID() {
        return standID;
    }
}
