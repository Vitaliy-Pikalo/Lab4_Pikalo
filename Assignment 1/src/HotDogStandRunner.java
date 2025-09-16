// HotDogStandRunner.java
public class HotDogStandRunner {
    public static void main(String[] args) {
        HotDogStand stand1 = new HotDogStand(1, 0);
        HotDogStand stand2 = new HotDogStand(2, 5);
        HotDogStand stand3 = new HotDogStand(3, 10);

        // simulate sales
        stand1.justSold();
        stand1.justSold();
        stand2.justSold();
        stand3.justSold();
        stand3.justSold();
        stand3.justSold();

        // display sales
        System.out.println("Stand " + stand1.getStandID() + " sold: " + stand1.getHotDogsSold());
        System.out.println("Stand " + stand2.getStandID() + " sold: " + stand2.getHotDogsSold());
        System.out.println("Stand " + stand3.getStandID() + " sold: " + stand3.getHotDogsSold());
    }
}
