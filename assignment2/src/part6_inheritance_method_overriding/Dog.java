package part6_inheritance_method_overriding;

public class Dog extends Animal{

    private String breed;

    public Dog(String name, String sound, int age, String breed) {
        super(name, sound, age);
        this.breed=breed;
    }

    @Override
    void speak() {
        System.out.println(name+" ("+breed+") says "+sound+" and ways tail");
    }
}
