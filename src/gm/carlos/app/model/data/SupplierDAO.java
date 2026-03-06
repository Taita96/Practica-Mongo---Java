package gm.carlos.app.model.data;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoCursor;
import com.mongodb.client.model.Filters;
import com.mongodb.client.result.DeleteResult;
import gm.carlos.app.model.Entity.Location;
import gm.carlos.app.model.Entity.Supplier;
import gm.carlos.app.model.repository.ISupplierDAO;
import gm.carlos.app.util.MongoConnection;
import org.bson.Document;
import org.bson.types.ObjectId;

import java.util.ArrayList;
import java.util.List;

public class SupplierDAO implements ISupplierDAO {

    private static final String COLLECTION = "supplier";

    @Override
    public Supplier save(Supplier supplier) {

        MongoConnection connection = new MongoConnection();
        connection.connected();

        MongoCollection<Document> collection = connection.getCollection(COLLECTION);

        Document doc = new Document("name", supplier.getName())
                .append("contact", supplier.getContact());

        collection.insertOne(doc);
        supplier.setIdSupplier(doc.getObjectId("_id"));

        connection.disconnected();
        return supplier;
    }

    @Override
    public Supplier update(Supplier supplier) {

        MongoConnection connection = new MongoConnection();
        connection.connected();

        MongoCollection<Document> collection = connection.getCollection(COLLECTION);

        Document update = new Document("name", supplier.getName())
                .append("contact", supplier.getContact());

        collection.updateOne(
                Filters.eq("_id", supplier.getIdSupplier()),
                new Document("$set", update)
        );
        supplier.setIdSupplier(update.getObjectId("_id"));
        connection.disconnected();
        return supplier;
    }

    @Override
    public boolean delete(Supplier supplier) {

        MongoConnection connection = new MongoConnection();
        connection.connected();

        MongoCollection<Document> col = connection.getCollection(COLLECTION);
        DeleteResult dl = col.deleteOne(Filters.eq("_id", supplier.getIdSupplier()));
        boolean result = dl.getDeletedCount() > 0;
        connection.disconnected();
        return result;
    }

    @Override
    public List<Supplier> getAll() {

        MongoConnection connection = new MongoConnection();
        connection.connected();

        MongoCollection<Document> col = connection.getCollection(COLLECTION);

        List<Supplier> list = new ArrayList<>();
        MongoCursor<Document> cursor = col.find().iterator();

        while (cursor.hasNext()) {
            Document doc = cursor.next();
            list.add(mapDocumentToSupplier(doc));
        }

        connection.disconnected();
        return list;
    }

    @Override
    public Supplier getByContact(String contact) {

        MongoConnection connection = new MongoConnection();
        connection.connected();

        MongoCollection<Document> col = connection.getCollection(COLLECTION);

        Document doc = col.find(Filters.eq("contact", contact)).first();

        connection.disconnected();

        if (doc == null) return null;

        return mapDocumentToSupplier(doc);
    }

    @Override
    public Supplier findByNameAndContact(String name, String contact) {

        MongoConnection connection = new MongoConnection();
        connection.connected();

        MongoCollection<Document> col = connection.getCollection(COLLECTION);

        Document doc = col.find(
                Filters.and(
                        Filters.eq("name", name),
                        Filters.eq("contact", contact)
                )
        ).first();

        connection.disconnected();

        if (doc == null) return null;

        return mapDocumentToSupplier(doc);
    }

    @Override
    public boolean hasBags(ObjectId supplierId) {

        MongoConnection connection = new MongoConnection();
        connection.connected();

        MongoCollection<Document> bagCol = connection.getCollection("bag");

        Document doc = bagCol.find(Filters.eq("supplierId", supplierId)).first();

        connection.disconnected();

        return doc != null;
    }

    private Supplier mapDocumentToSupplier(Document doc) {

        Supplier supplier = new Supplier();

        supplier.setIdSupplier(doc.getObjectId("_id"));
        supplier.setName(doc.getString("name"));
        supplier.setContact(doc.getString("contact"));

        return supplier;
    }

    @Override
    public Supplier getById(ObjectId id) {

        MongoConnection connection = new MongoConnection();
        connection.connected();

        MongoCollection<Document> col = connection.getCollection(COLLECTION);

        Document doc = col.find(Filters.eq("_id", id)).first();

        connection.disconnected();

        if (doc == null) return null;

        Supplier supplier = new Supplier();
        supplier.setIdSupplier(doc.getObjectId("_id"));
        supplier.setContact(doc.getString("contact"));
        supplier.setName(doc.getString("name"));

        return supplier;
    }
}