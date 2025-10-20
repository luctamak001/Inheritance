public class Animal {

    protected String name;
    private int age;

    public Animal(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public void speak() {

    }

    public void eat() {

    }

    public final String getName() {
        return name;
    }

    public final int getAge() {
        return age;
    }
}
