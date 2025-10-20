public class Cat extends Animal{

    public Cat(String name, int age) {
        super(name, age);
    }

    public void catnap() {
        System.out.println(
                name + " is cat napping");
    }

    @Override
    public void speak() {
        System.out.println("Meow Meow!");
    }

    @Override
    public void eat() {
        System.out.println(
                name + " eats cheeseburger");
    }
}
