package gm.carlos.app.model.repository;


import gm.carlos.app.model.Entity.Bag;
import org.bson.types.ObjectId;

import java.util.List;

public interface IBagDAO {

    Bag save(Bag bag);
    Bag update(Bag bag);
    boolean delete(Bag bag);
    List<Bag> getAll();
    Bag getByCode(String code);
    Bag getById(ObjectId id);
    boolean deleteById(ObjectId id);
    String getLastCode();
    List<Bag> getByText(String text);

}
