public class Barber {

    private int  id;
    private String name;

    public Barber(int id, String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Barber name must not be blank.");
        } else if (id <= 0) {
            throw new IllegalArgumentException("Barber id must not be positive.");
        }
        this.id = id;
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }
}
