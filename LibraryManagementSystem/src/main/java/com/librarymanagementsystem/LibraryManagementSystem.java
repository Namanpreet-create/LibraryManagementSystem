
package com.librarymanagementsystem;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public class LibraryManagementSystem {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            try {
                UIManager.setLookAndFeel(
                        UIManager.getSystemLookAndFeelClassName()
                );
            } catch (Exception e) {
                System.out.println("Using default application theme.");
            }

            MainFrame frame = new MainFrame();

            frame.setVisible(true);
        });
    }
}
