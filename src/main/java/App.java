public class App {
    public static void main(String[] args) {
        AttendanceService service = new AttendanceService();

        System.out.println(service.markAttendance("2026-04-15", "Rishvanth"));
        System.out.println(service.markAttendance("2026-04-15", "Rishvanth")); // duplicate

        System.out.println(service.isPresent("2026-04-15", "Rishvanth"));
    }
}