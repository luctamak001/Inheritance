public class Dog extends Animal {

    public Dog(String name, int age) {
        super(name, age);
    }

    public void walk() {
        System.out.println(
                name + " goes for a walk"
        );
    }

    @Override
    public void speak() {
        System.out.println("Woof Woof!");
    }

    @Override
    public void eat() {
        System.out.println(name + " eats kibble");
    }

}
