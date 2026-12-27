public class Patient extends Person implements Billable{
    private String diagnosis;
    private double outstandingBalance;

    public Patient() {
        super();
        this.diagnosis = "Not assigned";
        this.outstandingBalance = 0;
    }

    public Patient(String name, int age, String diagnosis, double outstandingBalance) {
        super(name, age);
        setDiagnosis(diagnosis);
        setOutstandingBalance(outstandingBalance);
    }

    public String getDiagnosis() {
        return diagnosis;
    }

    public double getOutstandingBalance() {
        return outstandingBalance;
    }

    public void setDiagnosis(String diagnosis) {
        if (diagnosis != null && !diagnosis.isEmpty()) {
            this.diagnosis = diagnosis;
        }
    }

    private void setOutstandingBalance(double outstandingBalance) {
        if (isValidAmount(outstandingBalance)) {
            this.outstandingBalance = outstandingBalance;
        }
    }

    private boolean isValidAmount(double amount) {
        return Double.isFinite(amount) && amount >= 0;
    }

    private boolean isValidTransactionAmount(double amount) {
        return isValidAmount(amount) && amount > 0;
    }

    @Override
    public boolean addCharge(double amount) {
        if (!isValidTransactionAmount(amount)) {
            return false;
        }

        double newBalance = outstandingBalance + amount;

        if (!Double.isFinite(newBalance)) {
            return false;
        }

        outstandingBalance = newBalance;
        return true;
    }

    @Override
    public boolean payBill(double amount) {
        if (!isValidTransactionAmount(amount) || amount > outstandingBalance) {
            return false;
        }

        outstandingBalance -= amount;
        return true;
    }

    @Override
    public String toString() {
        return "Patient{" +
                "diagnosis='" + diagnosis + '\'' +
                ", Balance=" + outstandingBalance +
                '}';
    }

    @Override
    public void displayInfo() {
        System.out.println("Patient id: " + id);
        System.out.println("Patient name: " + getName());
        System.out.println("Patient age: " + getAge());
        System.out.println("Patient diagnosis: " + getDiagnosis());
        System.out.println("Patient outstandingBalance: " + getOutstandingBalance());
    }
}
