package ua.uni.first;

import java.util.Comparator;
import java.util.List;

public class WorkoutSort {
    public void sortAnonymous(List<WorkoutSession> sessions) {
        sessions.sort(new Comparator<WorkoutSession>() {
            @Override
            public int compare(WorkoutSession a, WorkoutSession b) {
                int byStart = a.getStart().compareTo(b.getStart());
                if (byStart != 0) {
                    return byStart;
                }
                return Integer.compare(a.getDurationMinutes(), b.getDurationMinutes());
            }
        });
    }

    public void sortLambda(List<WorkoutSession> sessions) {
        sessions.sort((a, b) -> {
            int byStart = a.getStart().compareTo(b.getStart());
            if (byStart != 0) {
                return byStart;
            }
            return Integer.compare(a.getDurationMinutes(), b.getDurationMinutes());
        });
    }

    public void sortMethodRef(List<WorkoutSession> sessions) {
        sessions.sort(Comparator.comparing(WorkoutSession::getStart)
                .thenComparing(WorkoutSession::getDurationMinutes));
    }
}
