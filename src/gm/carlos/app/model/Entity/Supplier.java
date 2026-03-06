package gm.carlos.app.model.Entity;

import org.bson.types.ObjectId;

public class Supplier {

    private ObjectId idSupplier;
    private String name;
    private String contact;

    public Supplier(String name, String contact) {
        this.name = name;
        this.contact = contact;
    }

    public Supplier() {
    }

    public ObjectId getIdSupplier() {
        return idSupplier;
    }

    public void setIdSupplier(ObjectId idSupplier) {
        this.idSupplier = idSupplier;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }

    @Override
    public String toString() {
        return "name: " + name + ", contact: '" + contact;
    }
}
