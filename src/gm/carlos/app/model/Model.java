package gm.carlos.app.model;

import gm.carlos.app.model.service.BagService;
import gm.carlos.app.model.service.LocationService;
import gm.carlos.app.model.service.SupplierService;

public class Model {


    private SupplierService supplierService;
    private BagService bagService;
    private LocationService locationService;


    public Model(){
        supplierService = new SupplierService();
        bagService = new BagService();
        locationService = new LocationService();
    }

    public SupplierService getSupplierService() {
        return supplierService;
    }

    public BagService getBagService() {
        return bagService;
    }

    public LocationService getLocationService() {
        return locationService;
    }

}
