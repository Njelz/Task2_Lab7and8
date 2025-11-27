public class Dog extends Mammal {
    private String breed;

    public Dog() {
        super();
        this.breed = "Mixed";
    }

    public Dog(String name, int age, double weight, String furColor, String breed) {
        super(name, age, weight, furColor);
        this.breed = breed;
    }

    public Dog(String name, String breed, double weight) {
        super(name, 0, weight, "Black");
        this.breed = breed;
    }

    @Override
    public void eat() {
        System.out.println(getName() + " the " + breed + " is happily crunching on kibble.");
    }

    @Override
    public void getVoice() {
        System.out.println("Woof! Woof!");
    }

    public void fetch() {
        System.out.println(getName() + " is fetching a ball. Good dog!");
    }

    public String getBreed() { return breed; }
    public void setBreed(String breed) { this.breed = breed; }

    @Override
    public String toString() {
        return "Dog [Breed: " + breed + "] -> " + super.toString();
    }
}
