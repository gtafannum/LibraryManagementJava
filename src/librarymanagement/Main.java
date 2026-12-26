package librarymanagement;

import librarymanagement.data.DataStore;
import librarymanagement.gui.MainFrame;
import librarymanagement.gui.Theme;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

public class Main {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> startProgram());
    }

    private static void startProgram() {
        try {
            Theme.install();
            DataStore store = new DataStore("data");
            MainFrame frame = new MainFrame(store);
            frame.setVisible(true);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Could not open the records: " + e.getMessage());
        }
    }
}
