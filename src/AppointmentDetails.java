public class AppointmentDetails {
    private String date;
    private String time;
    private String room;

    public AppointmentDetails(String date, String time, String room) {
        if (isValid(date) &&  isValid(time) && isValid(room)) {
            this.date = date;
            this.time = time;
            this.room = room;
        }
        else {
            System.out.println("Invalid date or time format");
        }
    }

    private boolean isValid(String value) {
        return value != null && !value.trim().isEmpty();
    }

    public void displayInfo() {
        System.out.println("Date: " + date);
        System.out.println("Time: " + time);
        System.out.println("Room: " + room);
    }
}
