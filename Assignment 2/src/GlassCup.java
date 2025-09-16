// GlassCup.java
public class GlassCup extends Cup {
    private boolean fragile;

    public GlassCup(boolean fragile) {
        super("Glass", true);
        this.fragile = fragile;
    }

    public void displayInfo() {
        super.displayInfo();
        System.out.println("Fragile: " + fragile);
    }
}
