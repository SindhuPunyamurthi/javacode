package OOps;

public class Animal  {
    void sound() {
        System.out.println("Animal makes a sound");
    }
}

// Subclass
class Dog extends Animal {
    // Overriding the sound method
    @Override
    void sound() {
        System.out.println("Dog barks");
    }

    // Main method inside Dog class (no separate Main class)
    public static void main(String[] args) {
        Dog myDog = new Dog();
        myDog.sound();  // This will call the overridden method in Dog
    }
}


