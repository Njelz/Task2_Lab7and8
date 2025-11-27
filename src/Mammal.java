public class Mammal extends Animal {
    protected String furColor;

    public Mammal() {
        super();
        this.furColor = "Brown";
    }

    public Mammal(String name, int age, double weight, String furColor) {
        super(name, age, weight);
        this.furColor = furColor;
    }

    public Mammal(String name, String furColor) {
        super(name, 0);
        this.furColor = furColor;
    }

    @Override
    public void eat() {
        System.out.println(getName() + " is eating like a mammal.");
    }

    @Override
    public void getVoice() {
        System.out.println("A typical mammal sound.");
    }

    public void giveBirth() {
        System.out.println(getName() + " is giving live birth.");
    }

    public String getFurColor() { return furColor; }
    public void setFurColor(String furColor) { this.furColor = furColor; }

    @Override
    public String toString() {
        return "Mammal [Fur Color: " + furColor + "] -> " + super.toString();
    }
}
