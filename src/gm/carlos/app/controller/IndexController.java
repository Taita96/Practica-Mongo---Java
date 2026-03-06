package gm.carlos.app.controller;

import gm.carlos.app.controller.bag.BagController;
import gm.carlos.app.controller.dashboard.DashboardController;
import gm.carlos.app.controller.location.LocationController;
import gm.carlos.app.controller.supplier.SupplierController;
import gm.carlos.app.model.Entity.Bag;
import gm.carlos.app.model.Entity.Location;
import gm.carlos.app.model.Entity.Supplier;
import gm.carlos.app.model.Model;
import gm.carlos.app.model.repository.ITransitionScreen;
import gm.carlos.app.util.Utilities;
import gm.carlos.app.view.View;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowEvent;
import java.awt.event.WindowListener;
import java.util.function.Consumer;


public class IndexController implements ActionListener, ITransitionScreen, WindowListener {

    private View view;
    private Model model;

    private SupplierController supplierController;
    private LocationController locationController;
    private BagController bagController;
    private DashboardController dashboardController;


    public IndexController(View view, Model model) {
        this.view = view;
        this.model = model;
        addActionListener(this);
        addWindowListener(this);
        this.supplierController = new SupplierController(view.supplierView, model, this);
        this.locationController = new LocationController(view.locationView, model, this);
        this.bagController = new BagController(view.BAG_VIEW, model, this);
        this.dashboardController = new DashboardController(view.DASHBOARD_VIEW, model, this);
    }

    private void addWindowListener(WindowListener e) {
        this.view.addWindowListener(e);
    }

    private void addActionListener(ActionListener actionListener) {
        view.btnDashboard.addActionListener(actionListener);
        view.btnWestBags.addActionListener(actionListener);
        view.btnWestLocation.addActionListener(actionListener);
        view.btnWestSuppliers.addActionListener(actionListener);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String evt = e.getActionCommand();

        switch (evt) {
            case "btnWestSuppliers": {
                navigateControl(n -> {
                    goToSupplier();
                });
                break;
            }
            case "btnWestLocation": {
                navigateControl(n -> {
                    goToLocation();
                });
                break;
            }
            case "btnWestBags": {
                navigateControl(n -> {
                    goToBag();
                });
                break;
            }
            case "btnDashboard": {
                navigateControl(n -> {
                    goToDashboard();
                });
                break;
            }
        }
    }

    @Override
    public void navigateControl(Consumer<ITransitionScreen> accion) {

        if (bagController.getCurrentBag() != null) {
            confirmNavigation(bagController.getCurrentBag(), accion);
        } else if (supplierController.getCurrentSupplier() != null) {
            confirmNavigation(supplierController.getCurrentSupplier(), accion);
        } else if (locationController.getCurrentLocation() != null) {
            confirmNavigation(locationController.getCurrentLocation(), accion);
        } else {
            goScreen(accion);
        }
    }

    @Override
    public void goScreen(Consumer<ITransitionScreen> accion) {
        accion.accept(this);
    }


    @Override
    public void confirmNavigation(Object object, Consumer<ITransitionScreen> accion) {
        int option = 0;
        String title = "Alert";
        String message = "You're currently updating a Item, are you sure want to go to Home?";
        if (object != null) {

            if (object instanceof Bag) {
                option = Utilities.confirmMessage(message, title);
                if (option == JOptionPane.YES_NO_OPTION) {
                    bagController.clearForm();
                    goScreen(accion);
                }
            } else if (object instanceof Supplier) {
                option = Utilities.confirmMessage(message, title);
                if (option == JOptionPane.YES_NO_OPTION) {
                    supplierController.cleanUI();
                    goScreen(accion);
                }

            } else if (object instanceof Location) {
                option = Utilities.confirmMessage(message, title);
                if (option == JOptionPane.YES_NO_OPTION) {
                    locationController.cleanUI();
                    goScreen(accion);
                }
            }
        }
    }


    @Override
    public void goToBag() {
        showCard("bagCard");
        bagController.initComponent();
    }


    @Override
    public void goToDashboard() {
        showCard("dashboardCard");
        dashboardController.reloadTable();
    }

    @Override
    public void goToSupplier() {
        showCard("supplierCard");
    }


    @Override
    public void goToLocation() {
        showCard("locationCard");
    }


    @Override
    public void goToBagWithBag(Bag bag) {
        showCard("bagCard");
        bagController.loadBagForEdit(bag);
    }


    private void showCard(String cardName) {
        CardLayout card = (CardLayout) view.panelCenter.getLayout();
        card.show(view.panelCenter, cardName);
    }


    @Override
    public void windowOpened(WindowEvent e) {

    }


    @Override
    public void windowClosing(WindowEvent e) {
        int option = Utilities.confirmMessage("Do you really want to exit the application?", "Exit Application");
        if (option == JOptionPane.YES_OPTION) {
            System.exit(0);
        }
    }

    @Override
    public void windowClosed(WindowEvent e) {

    }

    @Override
    public void windowIconified(WindowEvent e) {

    }

    @Override
    public void windowDeiconified(WindowEvent e) {

    }

    @Override
    public void windowActivated(WindowEvent e) {

    }

    @Override
    public void windowDeactivated(WindowEvent e) {

    }
}
