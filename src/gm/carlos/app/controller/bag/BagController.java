package gm.carlos.app.controller.bag;

import gm.carlos.app.model.Entity.Bag;
import gm.carlos.app.model.Entity.Location;
import gm.carlos.app.model.Entity.Supplier;
import gm.carlos.app.model.Entity.enums.ColorEnum;
import gm.carlos.app.model.Entity.enums.Material;
import gm.carlos.app.model.Entity.enums.ModelEnum;
import gm.carlos.app.model.Entity.enums.Status;
import gm.carlos.app.model.Model;
import gm.carlos.app.model.repository.ITransitionScreen;
import gm.carlos.app.util.Utilities;
import gm.carlos.app.view.bag.BagView;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.math.BigDecimal;
import java.sql.Date;
import java.time.LocalDate;

public class BagController implements ActionListener {

    private BagView bagView;
    private Model model;
    private Bag currentBag;

    private ITransitionScreen navigation;

    public BagController(BagView bagView, Model model, ITransitionScreen navigation) {
        this.bagView = bagView;
        this.model = model;
        this.navigation = navigation;
        addActionListener(this);
        initComponent();
    }

    private void addActionListener(ActionListener actionListener) {
        bagView.btnSave.addActionListener(actionListener);
        bagView.btnUpdate.addActionListener(actionListener);
        bagView.btnClean.addActionListener(actionListener);
        bagView.btnHome.addActionListener(actionListener);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String evt = e.getActionCommand();
        switch (evt) {
            case "btnSave": {
                save();
                break;
            }
            case "btnUpdate": {
                update();
                break;
            }
            case "btnClean": {
                clearForm();
                break;
            }
            case "btnHome": {
                System.out.println("btnHome");
                navigation.confirmNavigation(currentBag, n -> navigation.goToDashboard());
                break;
            }
        }
    }

    public Bag getCurrentBag() {
        return currentBag;
    }

    private void save() {
        String code = bagView.txtCode.getText().trim();
        Location location = (Location) bagView.cbLocation.getSelectedItem();
        Supplier supplier = (Supplier) bagView.cbSupplier.getSelectedItem();
        int quantity = ((Number) bagView.spQuantity.getValue()).intValue();
        double price = ((Number) bagView.spPrice.getValue()).doubleValue();
        BigDecimal weight = BigDecimal.valueOf(((Number) bagView.spWeight.getValue()).doubleValue());
        String modelName = bagView.cbModel.getSelectedItem().toString();
        String status = bagView.cbStatus.getSelectedItem().toString();
        String material = bagView.cbMaterial.getSelectedItem().toString();
        String color = bagView.cbColor.getSelectedItem().toString();
        LocalDate entryDate = bagView.dpDateEntry.getDate();

        if (!validateForm(code, location, supplier, entryDate, quantity, price, weight)) return;

        Bag newBag = new Bag();
        newBag.setCode(code);
        newBag.setModel(modelName);
        newBag.setStatus(status);
        newBag.setEntryDate(Date.valueOf(entryDate));
        newBag.setQuantity(quantity);
        newBag.setPrice(price);
        newBag.setWeight(weight.doubleValue());
        newBag.setMaterial(material);
        newBag.setColor(color);
        newBag.setSupplierId(supplier.getIdSupplier());
        newBag.setLocationId(location.getLocationId());
        model.getBagService().save(newBag);
        clearForm();
    }

    private void update() {
        if (currentBag == null) {
            Utilities.showErrorAlert("No bag selected to update");
            return;
        }

        String code = bagView.txtCode.getText().trim();
        Location location = (Location) bagView.cbLocation.getSelectedItem();
        Supplier supplier = (Supplier) bagView.cbSupplier.getSelectedItem();
        int quantity = ((Number) bagView.spQuantity.getValue()).intValue();
        double price = ((Number) bagView.spPrice.getValue()).doubleValue();
        BigDecimal weight = BigDecimal.valueOf(((Number) bagView.spWeight.getValue()).doubleValue());
        String modelName = bagView.cbModel.getSelectedItem().toString();
        String status = bagView.cbStatus.getSelectedItem().toString();
        String material = bagView.cbMaterial.getSelectedItem().toString();
        String color = bagView.cbColor.getSelectedItem().toString();
        LocalDate entryDate = bagView.dpDateEntry.getDate();

        if (!validateForm(code, location, supplier, entryDate, quantity, price, weight)) return;

        currentBag.setCode(code);
        currentBag.setModel(modelName);
        currentBag.setStatus(status);
        currentBag.setEntryDate(Date.valueOf(entryDate));
        currentBag.setQuantity(quantity);
        currentBag.setPrice(price);
        currentBag.setWeight(weight.doubleValue());
        currentBag.setMaterial(material);
        currentBag.setColor(color);


        currentBag.setSupplierId(supplier.getIdSupplier());
        currentBag.setLocationId(location.getLocationId());

        model.getBagService().update(currentBag);

        clearForm();

    }

    private boolean validateForm(String code, Location location, Supplier supplier,
                                 LocalDate entryDate, int quantity, double price, BigDecimal weight) {

        if (location == null) {
            Utilities.showErrorAlert("Choose a location");
            return false;
        }
        if (supplier == null) {
            Utilities.showErrorAlert("Choose a supplier");
            return false;
        }
        if (code.isEmpty()) {
            Utilities.showErrorAlert("Type a code");
            return false;
        }
        if (!code.matches("^PROD\\d+$")) {
            Utilities.showErrorAlert("Code format PROD001");
            return false;
        }
        if (entryDate == null) {
            Utilities.showErrorAlert("Select a date");
            return false;
        }
        if (quantity <= 0) {
            Utilities.showErrorAlert("Quantity must be > 0");
            return false;
        }
        if (price <= 0) {
            Utilities.showErrorAlert("Price must be > 0");
            return false;
        }
        if (weight.doubleValue() <= 0) {
            Utilities.showErrorAlert("Weight must be > 0");
            return false;
        }
        return true;
    }

    private void reloadComboBoxes() {
        bagView.cbLocation.removeAllItems();
        for (Location loc : model.getLocationService().getAll()) {
            bagView.cbLocation.addItem(loc);
        }

        bagView.cbSupplier.removeAllItems();
        for (Supplier sup : model.getSupplierService().getAllSupplier()) {
            bagView.cbSupplier.addItem(sup);
        }
    }

    public void initComponent() {
        reloadComboBoxes();
        clearForm();
    }

    public void clearForm() {
        bagView.txtLastCode.setText(model.getBagService().lastCode());
        bagView.txtCode.setText(model.getBagService().generateNextCode());
        bagView.spQuantity.setValue(1);
        bagView.spPrice.setValue(1.0);
        bagView.spWeight.setValue(1.0);
        bagView.cbLocation.setSelectedIndex(-1);
        bagView.cbSupplier.setSelectedIndex(-1);
        bagView.cbColor.setSelectedIndex(-1);
        bagView.cbMaterial.setSelectedIndex(-1);
        bagView.cbModel.setSelectedIndex(-1);
        bagView.cbStatus.setSelectedIndex(-1);
        bagView.dpDateEntry.setDate(LocalDate.now());
        currentBag = null;
    }

    public void loadBagForEdit(Bag bag) {
        this.currentBag = bag;
        System.out.println(bag.getCode());
        bagView.txtCode.setText(bag.getCode());
        bagView.cbModel.setSelectedItem(ModelEnum.valueOf(bag.getModel()));
        bagView.cbStatus.setSelectedItem(Status.valueOf(bag.getStatus()));
        bagView.dpDateEntry.setDate(bag.getEntryDate().toLocalDate());

        bagView.spQuantity.setValue(bag.getQuantity());
        bagView.spPrice.setValue(bag.getPrice());
        bagView.spWeight.setValue(bag.getWeight());

        bagView.cbMaterial.setSelectedItem(
                Material.valueOf(bag.getMaterial())
        );
        bagView.cbColor.setSelectedItem(
                ColorEnum.valueOf(bag.getColor())
        );

        if (bag.getSupplierId() != null) {
            Supplier supplier = model.getSupplierService().getById(bag.getSupplierId());
            bagView.cbSupplier.setSelectedItem(supplier);
        }

        if (bag.getLocationId() != null) {
            bagView.cbLocation.setSelectedItem(
                    model.getLocationService().getById(bag.getLocationId())
            );
        }
    }
}