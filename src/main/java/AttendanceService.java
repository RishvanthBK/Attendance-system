import java.util.*;

public class AttendanceService {

    private Map<String, Set<String>> attendance = new HashMap<>();

    // mark attendance
    public String markAttendance(String date, String student) {
        attendance.putIfAbsent(date, new HashSet<>());

        if (attendance.get(date).contains(student)) {
            return "Duplicate Entry";
        }

        attendance.get(date).add(student);
        return "Marked Present";
    }

    // check presence
    public boolean isPresent(String date, String student) {
        return attendance.containsKey(date) &&
               attendance.get(date).contains(student);
    }
}