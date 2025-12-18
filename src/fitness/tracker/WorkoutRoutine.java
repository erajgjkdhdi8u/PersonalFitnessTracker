package fitness.tracker;

public class WorkoutRoutine {

    private String title;
    private int duration;
    private int calories;

    public WorkoutRoutine(String title, int duration, int calories) {
        this.title = title;
        this.duration = duration;
        this.calories = calories;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    public int getCalories() {
        return calories;
    }

    public void setCalories(int calories) {
        this.calories = calories;
    }

    public void startWorkout() {
        System.out.println("Workout started: " + title);
    }

    public String toString() {
        return "Workout: " + title + ", duration=" + duration + " min, calories=" + calories;
    }
}
