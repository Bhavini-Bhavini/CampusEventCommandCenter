package practice;

public class Workshop extends CampusActivity {
    private String skill;

    public Workshop(String activityName, String coordinator, String skill) {
        super(activityName, coordinator);
        this.skill = skill;
    }

    @Override
    public void showActivityType() {
        System.out.println("Activity Type: Workshop");
    }

    @Override
    public void displayDetails() {
        showActivityType();
        System.out.println("Name: " + getActivityName());
        System.out.println("Coordinator: " + getCoordinator());
        System.out.println("Skill: " + skill);
    }
}
