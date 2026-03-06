package gm.carlos.app.model.service;

import gm.carlos.app.model.Entity.Bag;
import gm.carlos.app.model.data.BagDAO;
import gm.carlos.app.util.Utilities;
import org.bson.types.ObjectId;

import java.util.List;

public class BagService {

    private BagDAO bagDAO = new BagDAO();

    public void save(Bag bag) {

        Bag existing = bagDAO.getByCode(bag.getCode());

        if (existing != null) {
            Utilities.showErrorAlert("Bag code already exists.");
            return;
        }

        Bag saved = bagDAO.save(bag);

        if(saved == null){
            Utilities.showErrorAlert("Error saving a Bag");
        }else{
            Utilities.showInfoAlert("Bag has been saved successfully.");
        }

    }


    public void update(Bag bag) {

        if (bag.getIdBag() == null){
            Utilities.showWarningAlert("Bag ID Required");
            return;
        }

        Bag updated = bagDAO.update(bag);

        if(updated == null){
            Utilities.showErrorAlert("Error Updating a Bag");
        }else{
            Utilities.showInfoAlert("Bag has been Updated successfully.");
        }

    }


    public void delete(Bag bag) {

        if (bag.getIdBag()== null){
            Utilities.showWarningAlert("Bag ID Required");
            return;
        }

        if(bagDAO.deleteById(bag.getIdBag())){
            Utilities.showInfoAlert("Bag has been Delete");
        }else{
            Utilities.showErrorAlert("Error Deleting Bag");
        }

    }


    public List<Bag> getAll() {
        return bagDAO.getAll();
    }


    public Bag getByCode(String code) {
        return bagDAO.getByCode(code);
    }


    public Bag getById(ObjectId id) {
        return bagDAO.getById(id);
    }

    public String generateNextCode() {

        String lastCode = lastCode();

        if (lastCode == null) {
            return "PROD001";
        }

        String numberPart = lastCode.replace("PROD", "");

        int nextNumber = Integer.parseInt(numberPart) + 1;

        return String.format("PROD%03d", nextNumber);
    }

    public String lastCode() {
        return  bagDAO.getLastCode();
    }

    public List<Bag> getByText(String text){

        if(text.isEmpty()){
            return getAll();
        }

        return bagDAO.getByText(text);
    }
}