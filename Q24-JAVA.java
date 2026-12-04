import java.time.*;
import java.time.format.*;
public class Main {
    public static void main(String[] args) {
        LocalTime time = LocalTime.now(ZoneId.of("Asia/Kolkata"));
        System.out.println(time.format(DateTimeFormatter.ofPattern("HH:mm:ss")));
    }
}