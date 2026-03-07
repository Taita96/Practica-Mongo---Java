package gm.carlos.app.model.data;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoCursor;
import com.mongodb.client.model.Filters;
import gm.carlos.app.model.Entity.Bag;
import gm.carlos.app.model.Entity.enums.Status;
import gm.carlos.app.model.repository.IBagDAO;
import gm.carlos.app.util.MongoConnection;
import org.bson.Document;
import org.bson.types.ObjectId;

import java.util.Date;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class BagDAO implements IBagDAO {

    private static final String COLLECTION = "bag";

    @Override
    public Bag save(Bag bag) {

        MongoConnection connection = new MongoConnection();
        connection.connected();

        MongoCollection<Document> col = connection.getCollection(COLLECTION);

        Document doc = new Document("code", bag.getCode())
                .append("model", bag.getModel())
                .append("status", bag.getStatus())
                .append("entryDate", bag.getEntryDate())
                .append("quantity", bag.getQuantity())
                .append("price", bag.getPrice())
                .append("material", bag.getMaterial())
                .append("weight", bag.getWeight())
                .append("color", bag.getColor())
                .append("supplierId", bag.getSupplierId())
                .append("locationId", bag.getLocationId());

        col.insertOne(doc);
        bag.setIdBag(doc.getObjectId("_id"));

        connection.disconnected();
        return bag;
    }

    @Override
    public Bag update(Bag bag) {

        MongoConnection connection = new MongoConnection();
        connection.connected();

        MongoCollection<Document> col = connection.getCollection(COLLECTION);

        Document update = new Document("code", bag.getCode())
                .append("model", bag.getModel())
                .append("status", bag.getStatus())
                .append("entryDate", bag.getEntryDate())
                .append("quantity", bag.getQuantity())
                .append("price", bag.getPrice())
                .append("material", bag.getMaterial())
                .append("weight", bag.getWeight())
                .append("color", bag.getColor())
                .append("supplierId", bag.getSupplierId())
                .append("locationId", bag.getLocationId());

        col.updateOne(
                Filters.eq("_id", bag.getIdBag()),
                new Document("$set", update)
        );

        bag.setIdBag(update.getObjectId("_id"));
        connection.disconnected();
        return bag;
    }

    @Override
    public boolean delete(Bag bag) {

        MongoConnection connection = new MongoConnection();
        connection.connected();

        MongoCollection<Document> col = connection.getCollection(COLLECTION);
        col.deleteOne(Filters.eq("_id", bag.getIdBag()));

        connection.disconnected();
        return true;
    }

    @Override
    public List<Bag> getAll() {

        MongoConnection connection = new MongoConnection();
        connection.connected();

        MongoCollection<Document> col = connection.getCollection(COLLECTION);

        List<Bag> list = new ArrayList<>();
        MongoCursor<Document> cursor =
                col.find(Filters.eq("status", Status.ACTIVE.name()))
                        .iterator();

        while (cursor.hasNext()) {
            Document doc = cursor.next();
            list.add(mapDocumentToBag(doc));
        }

        connection.disconnected();
        return list;
    }

    @Override
    public List<Bag> getByText(String text) {

        MongoConnection connection = new MongoConnection();
        connection.connected();

        MongoCollection<Document> col = connection.getCollection(COLLECTION);

        List<Bag> list = new ArrayList<>();

        List<Document> criterios = new ArrayList<>();

        criterios.add(new Document("code",new Document("$regex","/*"+text+"/*")));
        criterios.add(new Document("status", text));

        Document query = new Document("$or", criterios);

        MongoCursor<Document> cursor = col.find(query).iterator();

        while (cursor.hasNext()) {
            Document doc = cursor.next();
            list.add(mapDocumentToBag(doc));
        }

        connection.disconnected();

        return list;
    }

    @Override
    public Bag getByCode(String code) {

        MongoConnection connection = new MongoConnection();
        connection.connected();

        MongoCollection<Document> col = connection.getCollection(COLLECTION);

        Document doc = col.find(Filters.eq("code", code)).first();
        connection.disconnected();

        if (doc == null) return null;

        return mapDocumentToBag(doc);
    }


    private Bag mapDocumentToBag(Document doc) {

        Bag bag = new Bag();

        bag.setIdBag(doc.getObjectId("_id"));
        bag.setCode(doc.getString("code"));
        bag.setModel(doc.getString("model"));
        bag.setStatus(doc.getString("status"));

        Date utilDate = doc.getDate("entryDate");

        if (utilDate != null) {
            bag.setEntryDate(new java.sql.Date(utilDate.getTime()));
        }

        bag.setQuantity(doc.getInteger("quantity"));
        bag.setPrice(doc.getDouble("price"));
        bag.setMaterial(doc.getString("material"));
        bag.setWeight(doc.getDouble("weight"));
        bag.setColor(doc.getString("color"));
        bag.setSupplierId(doc.getObjectId("supplierId"));
        bag.setLocationId(doc.getObjectId("locationId"));

        return bag;
    }

    @Override
    public Bag getById(ObjectId id) {

        MongoConnection connection = new MongoConnection();
        connection.connected();

        MongoCollection<Document> col = connection.getCollection(COLLECTION);

        Document doc = col.find(Filters.eq("_id", id)).first();

        connection.disconnected();

        if (doc == null) return null;

        return mapDocumentToBag(doc);
    }

    @Override
    public boolean deleteById(ObjectId id) {

        MongoConnection connection = new MongoConnection();
        connection.connected();

        MongoCollection<Document> col = connection.getCollection(COLLECTION);

        col.updateOne(
                Filters.eq("_id", id),
                new Document("$set",
                        new Document("status", Status.INACTIVE.name()))
        );

        connection.disconnected();
        return true;
    }

    @Override
    public String getLastCode() {

        MongoConnection connection = new MongoConnection();
        connection.connected();

        MongoCollection<Document> col = connection.getCollection(COLLECTION);

        Document doc = col.find()
                .sort(new Document("code", -1))
                .limit(1)
                .first();

        connection.disconnected();

        if (doc == null) return null;

        return doc.getString("code");
    }



}