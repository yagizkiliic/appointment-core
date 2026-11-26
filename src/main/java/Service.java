public class Service {

    private String name;
    private int durationMinutes;

    public Service(String name, int durationMinutes) {
        if (durationMinutes <= 0) {
            throw  new IllegalArgumentException("Service duration must be positive!");
        }else  {
            this.name = name;
            this.durationMinutes = durationMinutes;
        }
    }

    public String getName() {
        return name;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }
}
