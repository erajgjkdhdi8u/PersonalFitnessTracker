package fitness.tracker;

public class FitnessApp {

    private String name;
    private String version;

    public FitnessApp(String name, String version) {
        this.name = name;
        this.version = version;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getVersion() {
        return version;
    }

    public void setVersion(String version) {
        this.version = version;
    }

    public void showAppInfo() {
        System.out.println("App: " + name + ", version " + version);
    }

    public String toString() {
        return "FitnessApp: " + name + " (" + version + ")";
    }
}
