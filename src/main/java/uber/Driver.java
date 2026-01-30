package uber;

public class Driver {

    private int id;
    private String name;
    private boolean isOnRide;
    private boolean isAvailable;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public boolean isOnRide() {
        return isOnRide;
    }

    public void setOnRide(boolean onRide) {
        isOnRide = onRide;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean available) {
        isAvailable = available;
    }

}
