package gm.carlos.app.model.service;

import gm.carlos.app.model.Entity.Supplier;
import gm.carlos.app.model.data.SupplierDAO;
import gm.carlos.app.model.repository.ISupplierDAO;
import gm.carlos.app.util.Utilities;
import org.bson.types.ObjectId;

import java.util.List;

public class SupplierService {

    private final ISupplierDAO supplierDAO = new SupplierDAO();


    public void save(Supplier supplier) {

        Supplier existing = supplierDAO.findByNameAndContact(
                supplier.getName(),
                supplier.getContact()
        );

        if (existing != null){
            Utilities.showErrorAlert("Supplier already exists");
            return;
        }

        Supplier saved = supplierDAO.save(supplier);

        if(saved == null){
            Utilities.showErrorAlert("Error saving a location");
        }else{
            Utilities.showInfoAlert("Location has been saved successfully.");
        }
    }


    public void update(Supplier supplier) {

        if (supplier.getIdSupplier() == null){
            Utilities.showWarningAlert("Supplier ID Required");
            return;
        }

        Supplier existing = supplierDAO.findByNameAndContact(
                supplier.getName(),
                supplier.getContact()
        );

        if (existing != null){
            Utilities.showErrorAlert("Supplier already exists");
            return;
        }

        Supplier updated = supplierDAO.update(supplier);

        if(updated == null){
            Utilities.showErrorAlert("Error Updating a location");
        }else{
            Utilities.showInfoAlert("Location has been Updated successfully.");
        }
    }


    public void delete(Supplier supplier) {

        if (supplier.getIdSupplier() == null){
            Utilities.showWarningAlert("Supplier ID Required");
            return;
        }

        if (supplierDAO.hasBags(supplier.getIdSupplier())){
            Utilities.showWarningAlert("Cannot delete Supplier. It is associated with one or more Bags.");
            return;
        }

        if(supplierDAO.delete(supplier)){
            Utilities.showInfoAlert("Supplier has been Delete successfully.");
        }else{
            Utilities.showWarningAlert("Error Deleting Supplier");
        }

    }


    public List<Supplier> getAllSupplier() {
        return supplierDAO.getAll();
    }


    public Supplier getByContact(String contact) {
        return supplierDAO.getByContact(contact);
    }

    public Supplier getById(ObjectId id){
        return supplierDAO.getById(id);
    }

}