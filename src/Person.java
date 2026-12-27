public class Person {
    protected int id;
    private String name;
    private int age;
    private static int idGenerator = 1;

    public Person() {
        id = idGenerator;
        idGenerator++;
    }

    public Person(String name, int age) {
        this();
        setName(name);
        setAge(age);
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public void setName(String name) {
        if (name != null && !name.trim().isEmpty()) {
            this.name = name;
        }
        else {
            System.out.println("Invalid name.");
        }
    }

    public void setAge(int age) {
        if (age >= 0 && age<=120) {
            this.age = age;
        }
        else {
            System.out.println("Invalid age.");
        }
    }

    boolean hasId(int id) {
        return this.id == id;
    }

    @Override
    public String toString() {
        return "Person{" +
                "id=" + id +
                ", name='" + name + " " +
                ", age=" + age +
                '}';
    }

    public void displayInfo() {
        System.out.println("Id: " + id);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}
