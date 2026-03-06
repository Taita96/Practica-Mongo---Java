package gm.carlos.app.model.data;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoCursor;
import com.mongodb.client.model.Filters;
import com.mongodb.client.result.DeleteResult;
import gm.carlos.app.model.Entity.Location;
import gm.carlos.app.model.repository.ILocationDAO;
import gm.carlos.app.util.MongoConnection;
import org.bson.Document;
import org.bson.types.ObjectId;

import java.util.ArrayList;
import java.util.List;

public class LocationDAO implements ILocationDAO {

    private static final String COLLECTION = "location";

    @Override
    public Location save(Location location) {

        MongoConnection connection = new MongoConnection();
        connection.connected();

        MongoCollection<Document> col = connection.getCollection(COLLECTION);

        Document doc = new Document("aisle", location.getAisle())
                .append("shelf", location.getShelf());

        col.insertOne(doc);
        location.setLocationId(doc.getObjectId("_id"));

        connection.disconnected();
        return location;
    }

    @Override
    public Location update(Location location) {

        MongoConnection connection = new MongoConnection();
        connection.connected();

        MongoCollection<Document> col = connection.getCollection(COLLECTION);

        Document update = new Document("aisle", location.getAisle())
                .append("shelf", location.getShelf());

        col.updateOne(
                Filters.eq("_id", location.getLocationId()),
                new Document("$set", update)
        );
        location.setLocationId(update.getObjectId("_id"));
        connection.disconnected();
        return location;
    }

    @Override
    public boolean delete(Location location) {

        MongoConnection connection = new MongoConnection();
        connection.connected();

        MongoCollection<Document> col = connection.getCollection(COLLECTION);
        DeleteResult dl = col.deleteOne(Filters.eq("_id", location.getLocationId()));
        boolean result = dl.getDeletedCount() > 0;
        connection.disconnected();
        return result;
    }

    @Override
    public List<Location> getAll() {

        MongoConnection connection = new MongoConnection();
        connection.connected();

        MongoCollection<Document> col = connection.getCollection(COLLECTION);

        List<Location> list = new ArrayList<>();
        MongoCursor<Document> cursor = col.find().iterator();

        while (cursor.hasNext()) {
            Document doc = cursor.next();

            Location loc = new Location();
            loc.setLocationId(doc.getObjectId("_id"));
            loc.setAisle(doc.getString("aisle"));
            loc.setShelf(doc.getString("shelf"));

            list.add(loc);
        }

        connection.disconnected();
        return list;
    }

    @Override
    public Location getById(ObjectId id) {

        MongoConnection connection = new MongoConnection();
        connection.connected();

        MongoCollection<Document> col = connection.getCollection(COLLECTION);

        Document doc = col.find(Filters.eq("_id", id)).first();

        connection.disconnected();

        if (doc == null) return null;

        Location loc = new Location();
        loc.setLocationId(doc.getObjectId("_id"));
        loc.setAisle(doc.getString("aisle"));
        loc.setShelf(doc.getString("shelf"));

        return loc;
    }

    @Override
    public Location findByAisleAndShelf(String aisle, String shelf) {

        MongoConnection connection = new MongoConnection();
        connection.connected();

        MongoCollection<Document> col = connection.getCollection(COLLECTION);

        Document doc = col.find(
                Filters.and(
                        Filters.eq("aisle", aisle),
                        Filters.eq("shelf", shelf)
                )
        ).first();

        connection.disconnected();

        if (doc == null) return null;

        Location loc = new Location();
        loc.setLocationId(doc.getObjectId("_id"));
        loc.setAisle(doc.getString("aisle"));
        loc.setShelf(doc.getString("shelf"));

        return loc;
    }

    @Override
    public boolean hasBags(ObjectId locationId) {

        MongoConnection connection = new MongoConnection();
        connection.connected();

        MongoCollection<Document> bagCol = connection.getCollection("bag");

        Document doc = bagCol.find(Filters.eq("locationId", locationId)).first();

        connection.disconnected();

        return doc != null;
    }
}
