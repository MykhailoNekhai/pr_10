package ua.uni;

import ua.uni.first.Intensity;
import ua.uni.first.TimeUtils;
import ua.uni.first.WorkoutSort;
import ua.uni.first.WorkoutSession;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZonedDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;
import java.util.function.Predicate;

public class Main {
    public static void main(String[] args) {
        WorkoutLab lab = new WorkoutLab();
        WorkoutSort sort = new WorkoutSort();
        TimeUtils timeUtils = new TimeUtils();

        List<WorkoutSession> sessions = new ArrayList<>();
        sessions.add(new WorkoutSession(
                "Leg Day",
                LocalDateTime.of(2026, 4, 8, 18, 0),
                70,
                ZoneId.of("Europe/Kyiv"),
                Intensity.HIGH
        ));
        sessions.add(new WorkoutSession(
                "Yoga",
                LocalDateTime.of(2026, 4, 8, 6, 45),
                35,
                ZoneId.of("Europe/Kyiv"),
                Intensity.LOW
        ));
        sessions.add(new WorkoutSession(
                "Morning Run",
                LocalDateTime.of(2026, 4, 9, 7, 30),
                45,
                ZoneId.of("Europe/Kyiv"),
                Intensity.MEDIUM
        ));
        sessions.add(lab.create(() -> new WorkoutSession(
                "Intervals",
                LocalDateTime.of(2026, 4, 8, 7, 30),
                30,
                ZoneId.of("America/New_York"),
                Intensity.HIGH
        )));

        Predicate<WorkoutSession> morningOrHigh = s ->
                s.getStart().getHour() < 12 || s.getIntensity() == Intensity.HIGH;
        List<WorkoutSession> filtered = lab.pick(sessions, morningOrHigh);

        Function<WorkoutSession, String> labelFunction = s -> s.getTitle() + " -> " + s.label();
        List<String> labelsFromLambda = lab.labels(filtered, labelFunction);
        List<String> labelsFromMethodRef = lab.labels(filtered, WorkoutSession::label);

        int calories = lab.estimate(filtered.get(0), s -> s.getDurationMinutes() * intensityMultiplier(s.getIntensity()));

        System.out.println("=== Filtered sessions (morning OR high) ===");
        lab.notifyEach(filtered, s -> System.out.println(s.label() + ", ends at " + s.end()));

        System.out.println("\n=== Labels via lambda Function ===");
        labelsFromLambda.forEach(System.out::println);

        System.out.println("\n=== Labels via method reference ===");
        labelsFromMethodRef.forEach(System.out::println);

        System.out.println("\nEstimated calories for first filtered session: " + calories);

        List<WorkoutSession> anonymousSorted = new ArrayList<>(sessions);
        List<WorkoutSession> lambdaSorted = new ArrayList<>(sessions);
        List<WorkoutSession> methodRefSorted = new ArrayList<>(sessions);

        sort.sortAnonymous(anonymousSorted);
        sort.sortLambda(lambdaSorted);
        sort.sortMethodRef(methodRefSorted);

        printSessions("Sorted (anonymous class)", anonymousSorted);
        printSessions("Sorted (lambda)", lambdaSorted);
        printSessions("Sorted (method reference)", methodRefSorted);

        WorkoutSession first = sessions.get(0);
        WorkoutSession second = sessions.get(1);
        Instant firstInstant = timeUtils.toInstant(first);
        long minutesDiff = timeUtils.minutesBetween(first, second);
        ZonedDateTime firstInTokyo = timeUtils.startInZone(first, "Asia/Tokyo");

        System.out.println("\n=== TimeUtils demo ===");
        System.out.println("toInstant: " + first.getTitle() + " -> " + firstInstant);
        System.out.println("minutesBetween starts (" + first.getTitle() + " -> " + second.getTitle() + "): " + minutesDiff);
        System.out.println("startInZone (Asia/Tokyo): " + firstInTokyo);
    }

    private static int intensityMultiplier(Intensity intensity) {
        return switch (intensity) {
            case LOW -> 5;
            case MEDIUM -> 8;
            case HIGH -> 12;
        };
    }

    private static void printSessions(String title, List<WorkoutSession> sessions) {
        System.out.println("\n=== " + title + " ===");
        for (WorkoutSession session : sessions) {
            System.out.println(session.getStart() + " | " + session.getDurationMinutes() + " min | " + session.label());
        }
    }
}
