public class Doctor extends Person {
    private String specialization;
    private double salary;

    public Doctor() {
        super();
        this.specialization = "Not assigned";
        this.salary = 0;
    }

    public Doctor(String name, int age, String specialization, double salary) {
        super(name, age);
        setSpecialization(specialization);
        setSalary(salary);
    }

    public String getSpecialization() {
        return specialization;
    }

    public double getSalary() {
        return salary;
    }

    private boolean isValidAmount(double amount) {
        return Double.isFinite(amount) && amount >= 0;
    }
    public boolean setSpecialization(String specialization) {
        if (specialization != null && !specialization.trim().isEmpty()) {
            this.specialization = specialization;
            return true;
        }
        else {
            System.out.println("Specialization cannot be empty");
        }
        return false;
    }

    public void setSalary(double salary) {
        if (isValidAmount(salary)) {
            this.salary = salary;
        }
        else {
            System.out.println("Salary cannot be empty or negative");
        }
    }

    @Override
    public String toString() {
        return "Doctor{" +
                "specialization='" + specialization + '\'' +
                ", salary=" + salary +
                '}';
    }

    @Override
    public void displayInfo() {
        System.out.println("Doctor id: " + id);
        System.out.println("Doctor name: " + getName());
        System.out.println("Doctor age: " + getAge());
        System.out.println("Specialization: " + specialization);
        System.out.println("Salary: " + salary);
    }
}
