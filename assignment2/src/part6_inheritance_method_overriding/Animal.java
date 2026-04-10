package part6_inheritance_method_overriding;

public class Animal {
    protected String name;
    protected String sound;
    protected int age;

    public Animal(String name, String sound, int age) {
        this.name = name;
        this.sound = sound;
        this.age = age;
    }

    void speak(){
        System.out.println(name + " says " + sound);
    }

}
