package practice;

public abstract class CampusActivity implements Displayable {
    private String activityName;
    private String coordinator;

    public CampusActivity(String activityName, String coordinator) {
        this.activityName = activityName;
        this.coordinator = coordinator;
    }

    public String getActivityName() {
        return activityName;
    }

    public String getCoordinator() {
        return coordinator;
    }

    public abstract void showActivityType();
}
