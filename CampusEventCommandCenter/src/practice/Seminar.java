package practice;

public class Seminar extends CampusActivity {
    private String speaker;

    public Seminar(String activityName, String coordinator, String speaker) {
        super(activityName, coordinator);
        this.speaker = speaker;
    }

    @Override
    public void showActivityType() {
        System.out.println("Activity Type: Seminar");
    }

    @Override
    public void displayDetails() {
        showActivityType();
        System.out.println("Name: " + getActivityName());
        System.out.println("Coordinator: " + getCoordinator());
        System.out.println("Speaker: " + speaker);
    }
}
