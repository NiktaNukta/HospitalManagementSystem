public class Department {
    //Department has doctors
    // Pediatrics, Cardiology, Radiology and Imaging
    private String departmentName;
    private Doctor[] doctors;

    public Department(String departmentName, Doctor[] doctors) {
        this.departmentName = departmentName;
        this.doctors = doctors.clone();
    }

    public void displayInfo() {
        System.out.println("Department: " + departmentName);

        for  (Doctor doctor : doctors) {
            doctor.displayInfo();
        }
    }
}

