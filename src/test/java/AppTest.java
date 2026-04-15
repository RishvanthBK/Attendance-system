import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AppTest {

    @Test
    public void testPresence() {
        AttendanceService service = new AttendanceService();
        service.markAttendance("2026-04-15", "A");

        assertTrue(service.isPresent("2026-04-15", "A"));
    }

    @Test
    public void testAbsence() {
        AttendanceService service = new AttendanceService();

        assertFalse(service.isPresent("2026-04-15", "B"));
    }

    @Test
    public void testDuplicateEntry() {
        AttendanceService service = new AttendanceService();

        service.markAttendance("2026-04-15", "A");
        String result = service.markAttendance("2026-04-15", "A");

        assertEquals("Duplicate Entry", result);
    }
}