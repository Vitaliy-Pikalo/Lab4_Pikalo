// CeramicCup.java
public class CeramicCup extends Cup {
    private boolean microwaveSafe;

    public CeramicCup(boolean microwaveSafe) {
        super("Ceramic", true);
        this.microwaveSafe = microwaveSafe;
    }

    public void displayInfo() {
        super.displayInfo();
        System.out.println("Microwave Safe: " + microwaveSafe);
    }
}
