package ua.uni.first;

@FunctionalInterface
public interface CalorieEstimator {
    int estimate(WorkoutSession session);
}
