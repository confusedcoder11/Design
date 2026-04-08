package org.bhupendra.lld.rideSharingApp.v2;

// Because we don't want to create of object of user
abstract class User {
    protected Location location;
    protected String name;
    protected String email;

    public User(String name,String email,Location location) {
        this.name = name;
        this.email = email;
        this.location = location;
    }

    public String getName() {
        return name;
    }
    public String getEmail() {
        return email;
    }

    public void setLocation(Location location) {
        this.location = location;
    }

    public Location getLocation() {
        return location;
    }

    public abstract void notify(String msg);

}
class Rider extends User {

    public Rider(String name,String email,Location location) {
        super(name,email,location);
    }
    // this method is responsible for notifying the rider
    public void notify(String msg){
        System.out.println(msg);
    }

}

class Captain extends User{
    private Vehicle vehicle;

    public Captain(String name,String email,Location location, Vehicle vehicle) {
        super(name,email,location);
        this.vehicle=vehicle;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    // this method is responsible for notifying the driver
    public void notify(String msg){
        System.out.println(msg);
    }
}
