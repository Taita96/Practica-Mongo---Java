package gm.carlos.app;

import gm.carlos.app.controller.IndexController;
import gm.carlos.app.model.Model;
import gm.carlos.app.view.View;

import javax.swing.*;

public class App {
    public static void main(final String[] args) throws Exception {
        try {
            SwingUtilities.invokeLater(() -> {
                Model model = new Model();
                View view = new View();
                new IndexController(view,model);
            });
        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}
