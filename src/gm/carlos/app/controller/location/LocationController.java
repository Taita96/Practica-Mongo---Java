package gm.carlos.app.controller.location;

import gm.carlos.app.model.Entity.Location;
import gm.carlos.app.model.Model;
import gm.carlos.app.model.repository.ITransitionScreen;
import gm.carlos.app.util.Utilities;
import gm.carlos.app.view.location.LocationView;

import javax.swing.*;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.event.TableModelEvent;
import javax.swing.event.TableModelListener;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

public class LocationController implements ActionListener, ListSelectionListener, TableModelListener {

    private LocationView locationView;
    private Model model;
    private Location currentLocation;
    private List<Location> locationBuffer = new ArrayList<>();
    private boolean loadingTable = false;

    private ITransitionScreen navigation;

    public LocationController(LocationView locationView, Model model, ITransitionScreen navigation) {
        this.locationView = locationView;
        this.model = model;
        this.navigation = navigation;
        addActionListener(this);
        addListSelectionListener(this);
        addTableModelListener(this);
        cleanUI();
    }

    private void addActionListener(ActionListener actionListener) {
        locationView.btnFormClean.addActionListener(actionListener);
        locationView.btnFormSave.addActionListener(actionListener);
        locationView.btnFormUpdate.addActionListener(actionListener);
        locationView.btnTableDelete.addActionListener(actionListener);
        locationView.btnTableGoHome.addActionListener(actionListener);
    }

    private void addListSelectionListener(ListSelectionListener e) {
        locationView.tableLocation.setCellSelectionEnabled(true);
        ListSelectionModel tableSelection = locationView.tableLocation.getSelectionModel();
        tableSelection.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tableSelection.addListSelectionListener(e);
    }

    private void addTableModelListener(TableModelListener e) {
        locationView.dtmTableLocation.addTableModelListener(e);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String evt = e.getActionCommand();

        switch (evt) {
            case "btnFormSave": {
                save();
                break;
            }

            case "btnFormUpdate":{
                updateForm();
                break;
            }
            case "btnFormClean":{
                cleanForm();
                break;
            }
            case "btnTableGoHome":{
                navigation.confirmNavigation(currentLocation, n -> navigation.goToDashboard());
                break;
            }
            case "btnTableDelete":{
                delete();
                break;
            }

        }
    }

    public Location getCurrentLocation() {
        return currentLocation;
    }

    private void delete() {

        int row = locationView.tableLocation.getSelectedRow();

        if (row < 0 || currentLocation == null) {
            Utilities.showErrorAlert("Select a Location first");
            return;
        }

        model.getLocationService().delete(currentLocation);

        cleanUI();
    }

    private void updateForm() {
        String aisle = locationView.txtAisle.getText();
        String shelf = locationView.txtShelf.getText();

        if (validateForm(aisle, shelf)) return;

        if (currentLocation != null) {
            currentLocation.setAisle(aisle);
            currentLocation.setShelf(shelf);
            model.getLocationService().update(currentLocation);
        }

        cleanUI();
    }

    private void save() {
        String aisle = locationView.txtAisle.getText();
        String shelf = locationView.txtShelf.getText();

        if (validateForm(aisle, shelf)) return;

        if (currentLocation == null) {
            Location location = new Location(aisle, shelf);
            model.getLocationService().save(location);
            cleanUI();
        } else {
            Utilities.showWarningAlert("You should click on Update button.");
            locationView.btnFormUpdate.requestFocus();
        }
    }

    private boolean validateForm(String aisle, String shelf) {
        if (aisle.isEmpty()) {
            Utilities.showErrorAlert("Please fill field Aisle");
            locationView.txtAisle.requestFocus();
            return true;
        }
        if (shelf.isEmpty()) {
            Utilities.showErrorAlert("Please fill field Shelf");
            locationView.txtShelf.requestFocus();
            return true;
        }
        return false;
    }

    private void cleanForm() {
        currentLocation = null;
        locationView.txtAisle.setText("");
        locationView.txtShelf.setText("");
        locationView.tableLocation.clearSelection();
    }

    public void cleanUI() {
        cleanForm();
        reloadTable();
    }

    private void reloadTable() {
        loadingTable = true;
        locationBuffer = model.getLocationService().getAll();

        String[] columns = {"Aisle", "Shelf"};
        locationView.dtmTableLocation.setRowCount(0);
        locationView.dtmTableLocation.setColumnIdentifiers(columns);

        for (Location loc : locationBuffer) {
            locationView.dtmTableLocation.addRow(new Object[]{
                    loc.getAisle(),
                    loc.getShelf()
            });
        }

        Utilities.centerTable(locationView.tableLocation);
        loadingTable = false;
    }

    @Override
    public void valueChanged(ListSelectionEvent e) {
        if (!e.getValueIsAdjusting() && !((ListSelectionModel) e.getSource()).isSelectionEmpty()) {
            if (e.getSource().equals(locationView.tableLocation.getSelectionModel())) {
                int row = locationView.tableLocation.getSelectedRow();
                if (row < 0 || row >= locationBuffer.size()) {
                    return;
                }

                currentLocation = locationBuffer.get(row);
                System.out.println(currentLocation);
                locationView.txtAisle.setText(currentLocation.getAisle());
                locationView.txtShelf.setText(currentLocation.getShelf());

            } else if (e.getValueIsAdjusting() && ((ListSelectionModel) e.getSource()).isSelectionEmpty()) {
                if (e.getSource().equals(locationView.tableLocation.getSelectionModel())) {
                    cleanUI();
                }
            }
        }
    }

    @Override
    public void tableChanged(TableModelEvent e) {
        if (loadingTable) {
            return;
        }

        int row = e.getFirstRow();
        int column = e.getColumn();

        if (row < 0 || row >= locationBuffer.size()) {
            return;
        }

        Location location = locationBuffer.get(row);
        Object newValue = locationView.tableLocation.getValueAt(row, column);

        switch (column) {
            case 0: {
                location.setAisle(newValue.toString().trim());
            }
            break;
            case 1: {
                location.setShelf(newValue.toString().trim());
                break;
            }
        }
        model.getLocationService().update(location);
        cleanUI();
    }
}