package uber;

import java.sql.Timestamp;

public class User {
    private int id;
    private String name;
    private boolean isOnRide;
    private boolean isSearchingRide;

    public User(){
        this.isOnRide = false;
    }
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

    public boolean isSearchingRide() {
        return isSearchingRide;
    }

    public void setSearchingRide(boolean searchingRide) {
        isSearchingRide = searchingRide;
    }

    public Ride startSearching(String pickupLocation, String dropLocation){
        Ride ride = new Ride(this.id, pickupLocation, dropLocation);
        return ride;
    }

}
