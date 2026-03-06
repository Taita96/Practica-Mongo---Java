package gm.carlos.app.model.repository;


import gm.carlos.app.model.Entity.Supplier;
import org.bson.types.ObjectId;

import java.util.List;

public interface ISupplierDAO  {

    Supplier save(Supplier supplier);
    Supplier update(Supplier supplier);
    boolean delete(Supplier supplier);
    List<Supplier> getAll();
    Supplier getByContact(String contact);
    Supplier findByNameAndContact(String name, String contact);
    boolean hasBags(ObjectId supplierId);
    Supplier getById(ObjectId id);
}
