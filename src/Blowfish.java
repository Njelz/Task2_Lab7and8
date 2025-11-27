public class Blowfish extends Fish {
    private int diameter;

    public Blowfish() {
        super();
        this.diameter = 10;
    }

    public Blowfish(String name, int age, double weight, String scaleColor, int diameter) {
        super(name, age, weight, scaleColor);
        this.diameter = diameter;
    }

    public Blowfish(String name, String scaleColor, int diameter) {
        super(name, scaleColor);
        this.diameter = diameter;
    }

    @Override
    public void eat() {
        System.out.println(getName() + " is nibbling on algae.");
    }

    @Override
    public void getVoice() {
        System.out.println("Blowfish makes a clicking sound.");
    }

    public void puffUp() {
        System.out.println(getName() + " is puffing up to a diameter of " + diameter + "cm!");
    }

    public int getDiameter() { return diameter; }
    public void setDiameter(int diameter) { this.diameter = diameter; }

    @Override
    public String toString() {
        return "Blowfish [Diameter: " + diameter + "cm] -> " + super.toString();
    }
}
