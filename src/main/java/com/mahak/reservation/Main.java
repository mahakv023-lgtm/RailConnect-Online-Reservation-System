
package com.mahak.reservation;

import javax.swing.SwingUtilities;

public class Main {

    public static void main(String[] args) {

        DatabaseSetup.createTables();
        TrainData.insertSampleTrains();

        SwingUtilities.invokeLater(() -> {
            LoginFrame loginFrame = new LoginFrame();
            loginFrame.setVisible(true);
        });
    }
}
