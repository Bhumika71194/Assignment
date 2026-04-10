package part6_inheritance_method_overriding;

public class Bird extends Animal{

    private boolean canFly;

    public Bird(String name, String sound, int age, boolean canFly) {
        super(name, sound, age);
        this.canFly = canFly;
    }

    @Override
    void speak() {
        System.out.println(name+" chirps: "+sound);
    }

    void fly(){
        if(canFly){
            System.out.println(name+" is flying high!");
        }
        else{
            System.out.println(name+" cannot fly.");
        }
    }
}
