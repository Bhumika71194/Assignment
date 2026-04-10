package part6_inheritance_method_overriding;

public class AnimalTesting {
    static void main(String[] args) {
        Animal generic = new Animal("Generic","generic sound",4);
        Dog dog = new Dog("Tommy","woof",4,"Golden Retriever");
        Bird bird = new Bird("pooky","Tweet",2,true);
        Fish fish = new Fish("Shushi","Blub",2,"Salt");

        System.out.println();
        generic.speak();
        dog.speak();
        bird.speak();
        fish.speak();

        System.out.println("");
        bird.fly();
        fish.swim();

        System.out.println();
        Animal[] zoo = new Animal[4];
        zoo[0] = generic;
        zoo[1] = dog;
        zoo[2] = bird;
        zoo[3] = fish;

        for(Animal a  : zoo){
            a.speak();
        }

    }
}
