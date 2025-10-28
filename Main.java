public class Main {
    public static void main(String[] args) {
        System.out.println("Program Start");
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