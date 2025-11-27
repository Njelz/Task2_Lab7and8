public class Main {
    public static void main(String[] args) {
        Animal[] zoo = new Animal[6];

        zoo[0] = new Dog("Buddy", 5, 25.5, "Golden", "Labrador");
        zoo[1] = new Dog("Rex", "German Shepherd", 35.0);

        Pigeon pigeon1 = new Pigeon();
        pigeon1.setName("Pete");

        zoo[2] = pigeon1;
        zoo[3] = new Pigeon("Homer", 2, 0.3, "Dark Grey", "Homing Pigeon");
        zoo[4] = new Blowfish("Puffy", "Yellow", 15);
        zoo[5] = new Blowfish("Fugu", 1, 0.4, "Spotted", 12);

        System.out.println("--- Zoo Animal Hierarchy Demonstration ---");
        System.out.println("----------------------------------------");

        for (Animal animal : zoo) {
            System.out.println("\nProcessing: " + animal.getName());
            System.out.println(animal.toString());
            animal.eat();
            animal.getVoice();

            if (animal instanceof Dog) {
                ((Dog) animal).fetch();
            } else if (animal instanceof Pigeon) {
                ((Pigeon) animal).deliverMessage("Hello from the sky!");
            } else if (animal instanceof Blowfish) {
                ((Blowfish) animal).puffUp();
            }
        }

        System.out.println("\n----------------------------------------");
        System.out.println("Demonstrating Accessors (Getters/Setters):");
        Dog buddy = (Dog) zoo[0];
        buddy.setAge(6);
        buddy.setWeight(26.0);
        System.out.println(buddy.getName() + "'s new age is " + buddy.getAge() + " and weight is " + buddy.getWeight() + " kg.");
    }
}
