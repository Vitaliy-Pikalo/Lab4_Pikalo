// RunnerCup.java
public class RunnerCup {
    public static void main(String[] args) {
        PaperCup paper = new PaperCup(false);
        GlassCup glass = new GlassCup(true);
        CeramicCup ceramic = new CeramicCup(true);

        paper.displayInfo();
        System.out.println("----------------");
        glass.displayInfo();
        System.out.println("----------------");
        ceramic.displayInfo();
    }
}
