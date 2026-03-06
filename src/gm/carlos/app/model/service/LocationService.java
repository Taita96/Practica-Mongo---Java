package gm.carlos.app.model.service;

import gm.carlos.app.model.Entity.Location;
import gm.carlos.app.model.data.LocationDAO;
import gm.carlos.app.util.Utilities;
import org.bson.types.ObjectId;

import java.util.List;

public class LocationService {

    private LocationDAO locationDAO = new LocationDAO();

    public void save(Location location){

        Location existing = locationDAO.findByAisleAndShelf(
                location.getAisle(),
                location.getShelf()
        );

        if (existing != null){
            Utilities.showErrorAlert("Supplier already exists");
            return;
        }

        Location saved = locationDAO.save(location);

        if(saved == null){
            Utilities.showErrorAlert("Error saving a location");
        }else{
            Utilities.showInfoAlert("Location has been saved successfully.");
        }
    }

    public void update(Location location){

        if (location.getLocationId() == null){
            Utilities.showWarningAlert("Location ID Required");
            return;
        }

        Location existing = locationDAO.findByAisleAndShelf(
                location.getAisle(),
                location.getShelf()
        );

        if (existing != null){
            Utilities.showErrorAlert("Location already exists");
            return;
        }

        Location updated =  locationDAO.update(location);

        if(updated == null){
            Utilities.showErrorAlert("Error Updating a location");
        }else{
            Utilities.showInfoAlert("Location has been Updated successfully.");
        }

    }

    public void delete(Location location){

        if (location.getLocationId() == null){
            Utilities.showWarningAlert("Location ID Required");
            return;
        }

        if (locationDAO.hasBags(location.getLocationId())){
            Utilities.showWarningAlert("Cannot delete location. It is associated with one or more Bags.");
            return;
        }

        if(locationDAO.delete(location)){
            Utilities.showInfoAlert("Location has been Delete successfully.");
        }else{
            Utilities.showWarningAlert("Error Deleting Location");
        }
    }

    public List<Location> getAll(){ return locationDAO.getAll(); }

    public Location getById(ObjectId id){
        return locationDAO.getById(id);
    }

    public Location find(String aisle, String shelf){
        return locationDAO.findByAisleAndShelf(aisle, shelf);
    }
}
