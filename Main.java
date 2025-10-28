public class Main {
    public static void main(String[] args) {
        Person n1 = new Person("Abdou");
        Person n2 = new Person("Aynou");
        Person n3 = new Person("Karim");
    }
}
class Person {
    public int id;
    public String name;
    
    private static int counter = 0;
    {
        id = ++counter;
    }

    public Person(String name) {
        this.name = name;
    }

    public int getId() {
    return id;
    }

    public String getname() {
        return name;
    }
}