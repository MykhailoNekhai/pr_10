package ua.uni.first;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Objects;

public class WorkoutSession {
    private final String title;
    private final LocalDateTime start;
    private final int durationMinutes;
    private final ZoneId zone;
    private final Intensity intensity;

    public WorkoutSession(String title, LocalDateTime start, int durationMinutes, ZoneId zone, Intensity intensity) {
        this.title = title;
        this.start = start;
        this.durationMinutes = durationMinutes;
        this.zone = zone;
        this.intensity = intensity;
    }

    @Override
    public String toString() {
        return "WorkoutSession{" +
                "title='" + title + '\'' +
                ", start=" + start +
                ", durationMinutes=" + durationMinutes +
                ", zone=" + zone +
                ", intensity=" + intensity +
                '}';
    }

    public String getTitle() {
        return title;
    }

    public LocalDateTime getStart() {
        return start;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public ZoneId getZone() {
        return zone;
    }

    public Intensity getIntensity() {
        return intensity;
    }

    public LocalDateTime end() {
        return start.plusMinutes(durationMinutes);
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        WorkoutSession session = (WorkoutSession) o;
        return durationMinutes == session.durationMinutes && Objects.equals(title, session.title) && Objects.equals(start, session.start) && Objects.equals(zone, session.zone) && intensity == session.intensity;
    }

    @Override
    public int hashCode() {
        return Objects.hash(title, start, durationMinutes, zone, intensity);
    }

    public String label() {
        return title + " (" + intensity + ")";
    }
}
