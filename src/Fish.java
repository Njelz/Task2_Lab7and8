public class Fish extends Animal {
    protected String scaleColor;

    public Fish() {
        super();
        this.scaleColor = "Silver";
    }

    public Fish(String name, int age, double weight, String scaleColor) {
        super(name, age, weight);
        this.scaleColor = scaleColor;
    }

    public Fish(String name, String scaleColor) {
        super(name, 0);
        this.scaleColor = scaleColor;
    }

    @Override
    public void eat() {
        System.out.println(getName() + " is swallowing plankton.");
    }

    @Override
    public void getVoice() {
        System.out.println("Blub blub (no audible voice).");
    }

    public void swim() {
        System.out.println(getName() + " is swimming.");
    }

    public String getScaleColor() { return scaleColor; }
    public void setScaleColor(String scaleColor) { this.scaleColor = scaleColor; }

    @Override
    public String toString() {
        return "Fish [Scale Color: " + scaleColor + "] -> " + super.toString();
    }
}
