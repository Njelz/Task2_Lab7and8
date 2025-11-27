public class Pigeon extends Bird {
    private String species;

    public Pigeon() {
        super();
        this.species = "Rock Dove";
    }

    public Pigeon(String name, int age, double weight, String featherColor, String species) {
        super(name, age, weight, featherColor);
        this.species = species;
    }

    public Pigeon(String name, String species) {
        super(name, "Grey");
        this.species = species;
    }

    @Override
    public void eat() {
        System.out.println(getName() + " the " + species + " is eating bread crumbs.");
    }

    @Override
    public void getVoice() {
        System.out.println("Coo! Coo!");
    }

    public void deliverMessage(String message) {
        System.out.println(getName() + " is delivering the message: '" + message + "'.");
    }

    public String getSpecies() { return species; }
    public void setSpecies(String species) { this.species = species; }

    @Override
    public String toString() {
        return "Pigeon [Species: " + species + "] -> " + super.toString();
    }
}
