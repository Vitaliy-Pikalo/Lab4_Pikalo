// Cup.java
public class Cup {
    protected String material;
    protected boolean reusable;

    public Cup(String material, boolean reusable) {
        this.material = material;
        this.reusable = reusable;
    }

    public void displayInfo() {
        System.out.println("Material: " + material + ", Reusable: " + reusable);
    }
}
