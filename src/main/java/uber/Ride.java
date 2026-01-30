package uber;

import java.sql.Time;
import java.sql.Timestamp;

public class Ride {
    private String rideId;
    private int driver;
    private int user;
    private String status;
    private Time createdAt;
    private Time endedAt;

    public String getRideId() {
        return rideId;
    }

    public void setRideId(String rideId) {
        this.rideId = rideId;
    }

    public int getDriver() {
        return driver;
    }

    public void setDriver(int driver) {
        this.driver = driver;
    }

    public int getUser() {
        return user;
    }

    public void setUser(int user) {
        this.user = user;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Time getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Time createdAt) {
        this.createdAt = createdAt;
    }

    public Time getEndedAt() {
        return endedAt;
    }

    public void setEndedAt(Time endedAt) {
        this.endedAt = endedAt;
    }

    public String getPickup_location() {
        return pickup_location;
    }

    public void setPickup_location(String pickup_location) {
        this.pickup_location = pickup_location;
    }

    public String getDrop_location() {
        return drop_location;
    }

    public void setDrop_location(String drop_location) {
        this.drop_location = drop_location;
    }

    private String pickup_location;
    private String drop_location;

    public Ride(int user, String pickup_location, String drop_location){
        this.user = user;
        this.pickup_location = pickup_location;
        this.drop_location = drop_location;
    }
}
