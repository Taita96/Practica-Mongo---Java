package gm.carlos.app.model.repository;

import gm.carlos.app.model.Entity.Location;
import org.bson.types.ObjectId;

import java.util.List;

public interface ILocationDAO {

    Location save(Location location);
    Location update(Location location);
    boolean delete(Location location);
    List<Location> getAll();
    Location getById(ObjectId id);
    Location findByAisleAndShelf(String aisle, String shelf);
    boolean hasBags(ObjectId locationId);
}
