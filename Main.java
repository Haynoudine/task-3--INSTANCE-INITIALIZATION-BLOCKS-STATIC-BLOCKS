public class Main {
    public static void main(String[] args) {
        Person n1 = new Person("Abdou");
        Person n2 = new Person("Aynou");
        Person n3 = new Person("Karim");

        System.out.println("Id: " + n1.getId() + " Name: " + n1.getname());
System.out.println("Id: " + n2.getId() + " Name: " + n2.getname());
System.out.println("Id: " + n3.getId() + " Name: " + n3.getname());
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
    
    public void setName(String name) {
    this.name = name;
    }

    @Override
    public String toString() {
    return "Id: " + id + " Name: " + name;
    }
}