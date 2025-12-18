package fitness.tracker;

public class Main {

    public static void main(String[] args) {

        User user1 = new User(1, "Alex", 20);
        User user2 = new User(2, "Maria", 25);

        WorkoutRoutine workout1 = new WorkoutRoutine("Cardio", 30, 300);
        WorkoutRoutine workout2 = new WorkoutRoutine("Strength", 45, 500);

        FitnessApp app = new FitnessApp("MyFitness", "1.0");

        System.out.println(user1);
        System.out.println(user2);

        System.out.println(workout1);
        System.out.println(workout2);

        System.out.println(app);

        user1.train();
        workout1.startWorkout();
        app.showAppInfo();

        if (user1.getAge() > user2.getAge()) {
            System.out.println(user1.getName() + " is older");
        } else {
            System.out.println(user2.getName() + " is older");
        }
    }
}
