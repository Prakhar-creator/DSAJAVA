//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.time.*;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        // 1️⃣ Input local date-time (no timezone yet)
        LocalDateTime localDateTime =
                LocalDateTime.of(2026, 1, 15, 21, 30);

        // 2️⃣ List of timezones to convert
        List<String> timeZones = List.of(
                "Asia/Kolkata",
                "UTC",
                "America/New_York",
                "CET",
                "Australia/Sydney"
        );

        // 3️⃣ Convert for each timezone
        for (String zoneIdStr : timeZones) {

            ZoneId zoneId = ZoneId.of(zoneIdStr);

            ZonedDateTime zonedDateTime =
                    localDateTime.atZone(zoneId);

            long epochMillis =
                    zonedDateTime.toInstant().toEpochMilli();

            long epochSeconds =
                    zonedDateTime.toInstant().getEpochSecond();

            System.out.println("====================================");
            System.out.println("Time Zone      : " + zoneId);
            System.out.println("Zoned DateTime : " + zonedDateTime);
            System.out.println("Epoch Millis   : " + epochMillis);
            System.out.println("Epoch Seconds  : " + epochSeconds);
        }
    }
}