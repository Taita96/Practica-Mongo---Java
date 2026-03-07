package gm.carlos.app.model.Entity;

import org.bson.types.ObjectId;

public class Location {

    private ObjectId locationId;
    private String aisle;
    private String shelf;


    public Location(String aisle, String shelf) {
        this.aisle = aisle;
        this.shelf = shelf;
    }

    public Location() {
    }

    public ObjectId getLocationId() {
        return locationId;
    }

    public void setLocationId(ObjectId locationId) {
        this.locationId = locationId;
    }

    public String getAisle() {
        return aisle;
    }

    public void setAisle(String aisle) {
        this.aisle = aisle;
    }

    public String getShelf() {
        return shelf;
    }

    public void setShelf(String shelf) {
        this.shelf = shelf;
    }

    @Override
    public String toString() {
        return "aisle: " + aisle + ", shelf: " + shelf;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Location)) return false;

        Location other = (Location) obj;
        return locationId != null && locationId.equals(other.locationId);
    }

    @Override
    public int hashCode() {
        return locationId != null ? locationId.hashCode() : 0;
    }
}
