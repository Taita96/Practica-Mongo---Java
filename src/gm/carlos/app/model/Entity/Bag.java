package gm.carlos.app.model.Entity;


import org.bson.types.ObjectId;

import java.sql.Date;

public class Bag {

    private ObjectId idBag;
    private String code;
    private String model;
    private String status;
    private Date entryDate;
    private int quantity;
    private double price;
    private String material;
    private double weight;
    private String color;

    // location lo cargare embebido
    private ObjectId locationId;

    // supplier lo cargare referenciado
    private ObjectId supplierId;

    public Bag() {}

    public ObjectId getIdBag() {
        return idBag;
    }

    public void setIdBag(ObjectId idBag) {
        this.idBag = idBag;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Date getEntryDate() {
        return entryDate;
    }

    public void setEntryDate(Date entryDate) {
        this.entryDate = entryDate;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getMaterial() {
        return material;
    }

    public void setMaterial(String material) {
        this.material = material;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public ObjectId getSupplierId() {
        return supplierId;
    }

    public void setSupplierId(ObjectId supplierId) {
        this.supplierId = supplierId;
    }

    public ObjectId getLocationId() {
        return locationId;
    }

    public void setLocationId(ObjectId locationId) {
        this.locationId = locationId;
    }


}
