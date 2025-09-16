// PaperCup.java
public class PaperCup extends Cup {
    private boolean canHoldHotDrink;

    public PaperCup(boolean canHoldHotDrink) {
        super("Paper", false);
        this.canHoldHotDrink = canHoldHotDrink;
    }

    public void displayInfo() {
        super.displayInfo();
        System.out.println("Can hold hot drink: " + canHoldHotDrink);
    }
}

