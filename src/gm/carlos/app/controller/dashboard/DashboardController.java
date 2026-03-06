package gm.carlos.app.controller.dashboard;

import gm.carlos.app.model.Entity.Bag;
import gm.carlos.app.model.Entity.Location;
import gm.carlos.app.model.Entity.Supplier;
import gm.carlos.app.model.Model;
import gm.carlos.app.model.repository.ITransitionScreen;
import gm.carlos.app.util.Utilities;
import gm.carlos.app.view.dashboard.DashboardView;
import org.bson.types.ObjectId;

import javax.swing.*;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.event.TableModelEvent;
import javax.swing.event.TableModelListener;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.List;

public class DashboardController implements ActionListener, KeyListener,ListSelectionListener, TableModelListener {

    private DashboardView dashboardView;
    private Model model;
    private ITransitionScreen navigator;
    private  List<Bag> bagList;

    public DashboardController(DashboardView dashboardView, Model model, ITransitionScreen navigator) {
        this.dashboardView = dashboardView;
        this.model = model;
        this.navigator = navigator;
        addActionListener(this);
        addListSelectionListener(this);
        addTableModelListener(this);
        addKeyListeners(this);
        reloadTable();
    }

    private void addKeyListeners(KeyListener listener){
        dashboardView.txtFindByCode.addKeyListener(listener);
    }

    private void addActionListener(ActionListener actionListener) {
        dashboardView.btnRegister.addActionListener(actionListener);
        dashboardView.btnUpdate.addActionListener(actionListener);
        dashboardView.btnDelete.addActionListener(actionListener);
    }

    private void addListSelectionListener(ListSelectionListener e) {
        dashboardView.table.setCellSelectionEnabled(true);
        ListSelectionModel selectionModel = dashboardView.table.getSelectionModel();
        selectionModel.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        selectionModel.addListSelectionListener(e);
    }

    private void addTableModelListener(TableModelListener e) {
        dashboardView.dtmTableDasboard.addTableModelListener(e);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String evt = e.getActionCommand();

        switch (evt) {
            case "btnRegister":{
                navigator.goToBag();
                break;
            }
            case "btnUpdate":{
                updateFromForm();
                break;
            }
            case "btnDelete":{
                deleteBag();
                break;
            }
        }
    }

    private void deleteBag() {

        int row = dashboardView.table.getSelectedRow();

        if (row < 0) {
            Utilities.showErrorAlert("Select a product first");
            return;
        }

        String code = dashboardView.table.getValueAt(row, 0).toString();

        Bag bag = model.getBagService().getByCode(code);

        if (bag == null) {
            Utilities.showErrorAlert("Bag not found");
            return;
        }

        model.getBagService().delete(bag);

        reloadTable();
    }

    private void updateFromForm() {

        int row = dashboardView.table.getSelectedRow();

        if (row < 0) {
            Utilities.showErrorAlert("Select a product first");
            return;
        }

        String code = dashboardView.table.getValueAt(row, 0).toString();

        Bag bag = model.getBagService().getByCode(code);

        if (bag == null) {
            Utilities.showErrorAlert("Bag not found");
            return;
        }

        navigator.goToBagWithBag(bag);
    }

    private void loadTable(List<Bag> list) {

        dashboardView.dtmTableDasboard.setRowCount(0);

        for (Bag bag : list) {

            Location location = model.getLocationService().getById(bag.getLocationId());
            Supplier supplier = model.getSupplierService().getById(bag.getSupplierId());

            dashboardView.dtmTableDasboard.addRow(new Object[]{
                    bag.getCode(),
                    bag.getStatus(),
                    bag.getModel(),
                    bag.getEntryDate(),
                    bag.getMaterial(),
                    bag.getColor(),
                    bag.getWeight(),
                    bag.getQuantity(),
                    bag.getPrice(),
                    location != null ? location.getAisle() + " - " + location.getShelf() : "",
                    supplier != null ? supplier.getName() : ""
            });
        }
    }

    public void reloadTable() {

        bagList = model.getBagService().getAll();

        String[] columns = {
                "Code",
                "Status",
                "Model",
                "Entry Date",
                "Material",
                "Color",
                "Weight",
                "Quantity",
                "Price",
                "Location",
                "Supplier"
        };

        dashboardView.dtmTableDasboard.setRowCount(0);
        dashboardView.dtmTableDasboard.setColumnIdentifiers(columns);

        for (Bag bag : bagList) {

            Location location = model.getLocationService().getById(bag.getLocationId());
            Supplier supplier = model.getSupplierService().getById(bag.getSupplierId());

            dashboardView.dtmTableDasboard.addRow(new Object[]{
                    bag.getCode(),
                    bag.getStatus(),
                    bag.getModel(),
                    bag.getEntryDate(),
                    bag.getMaterial(),
                    bag.getColor(),
                    bag.getWeight(),
                    bag.getQuantity(),
                    bag.getPrice(),
                    location != null ? location.getAisle() + " - " + location.getShelf() : "",
                    supplier != null ? supplier.getName() : ""
            });
        }

        Utilities.centerTable(dashboardView.table);
    }

    @Override
    public void valueChanged(ListSelectionEvent e) {}

    @Override
    public void tableChanged(TableModelEvent e) {}

    @Override
    public void keyTyped(KeyEvent e) {

    }

    @Override
    public void keyPressed(KeyEvent e) {

    }

    @Override
    public void keyReleased(KeyEvent e) {

        if (e.getSource() == dashboardView.txtFindByCode) {

            String text = dashboardView.txtFindByCode.getText();

            if (text.isEmpty()) {
                reloadTable();
            } else {
                List<Bag> result = model.getBagService().getByText(text);
                loadTable(result);
            }
        }
    }
}