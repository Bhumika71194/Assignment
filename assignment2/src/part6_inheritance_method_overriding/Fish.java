package part6_inheritance_method_overriding;

public class Fish extends Animal{

    private String waterType;


    public Fish(String name, String sound, int age, String waterType) {
        super(name, sound, age);
        this.waterType = waterType;
    }

    @Override
    void speak() {
        System.out.println(name+" bubbles: "+sound);
    }

    public void swim(){
        System.out.println(name+" is swim in "+waterType+ " water.");
    }
}
