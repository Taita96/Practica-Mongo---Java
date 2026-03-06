package gm.carlos.app.util;

import com.mongodb.MongoClient;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;

public class MongoConnection {

    private static final String DATABASE = "warehouse";

    private MongoClient client;
    private MongoDatabase database;

    public void connected() {
        client = new MongoClient("localhost", 27017);
        database = client.getDatabase(DATABASE);
        System.out.println("Conectado");
    }

    public MongoCollection<Document> getCollection(String name) {
        return database.getCollection(name);
    }


    public void disconnected() {
        if (client != null) {
            client.close();
            System.out.println("Conexión cerrada");
        }
    }
}
