package ua.uni;

import ua.uni.first.CalorieEstimator;
import ua.uni.first.WorkoutSession;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class WorkoutLab {
    public List<WorkoutSession> pick(List<WorkoutSession> sessions, Predicate<WorkoutSession> predicate) {
        List<WorkoutSession> result = new ArrayList<>();
        for (WorkoutSession session : sessions) {
            if (predicate.test(session)) {
                result.add(session);
            }
        }
        return result;
    }

    public List<String> labels(List<WorkoutSession> sessions, Function<WorkoutSession, String> stringFunction) {
        List<String> result = new ArrayList<>();
        for (WorkoutSession session : sessions) {
            String res = stringFunction.apply(session);
            result.add(res);
        }
        return result;
    }

    public void notifyEach(List<WorkoutSession> sessions, Consumer<WorkoutSession> consumer) {
        for (WorkoutSession session : sessions) {
            consumer.accept(session);
        }
    }

    public WorkoutSession create(Supplier<WorkoutSession> sessionSupplier) {
        return sessionSupplier.get();
    }

    public int estimate(WorkoutSession workoutSession, CalorieEstimator estimator) {
        return estimator.estimate(workoutSession);
    }
}
