package ua.uni.first;

import java.time.Duration;
import java.time.Instant;
import java.time.ZoneId;
import java.time.ZonedDateTime;

public class TimeUtils {
    public Instant toInstant(WorkoutSession session) {
        ZonedDateTime zonedStart = session.getStart().atZone(session.getZone());
        return zonedStart.toInstant();
    }

    public long minutesBetween(WorkoutSession a, WorkoutSession b) {
        return Duration.between(toInstant(a), toInstant(b)).toMinutes();
    }

    public ZonedDateTime startInZone(WorkoutSession session, String zoneId) {
        ZonedDateTime startAtZone = session.getStart().atZone(session.getZone());
        ZoneId target = ZoneId.of(zoneId);
        return startAtZone.withZoneSameInstant(target);
    }
}
