package librarymanagement.gui;

import java.awt.Color;
import java.awt.Font;
import javax.swing.JTable;
import javax.swing.UIManager;

public class Theme {

    public static final Color MAIN_COLOR = new Color(44, 79, 143);
    public static final Color BACKGROUND = new Color(243, 244, 248);
    public static final Font TITLE_FONT = new Font("Segoe UI", Font.BOLD, 24);
    public static final Font LABEL_FONT = new Font("Segoe UI", Font.BOLD, 13);

    public static void install() throws Exception {
        UIManager.put("control", BACKGROUND);
        UIManager.put("nimbusBase", new Color(44, 71, 120));
        UIManager.put("nimbusSelectionBackground", MAIN_COLOR);
        UIManager.setLookAndFeel("javax.swing.plaf.nimbus.NimbusLookAndFeel");
    }

    public static void styleTable(JTable table) {
        table.setRowHeight(28);
        table.setFillsViewportHeight(true);
        table.setDefaultEditor(Object.class, null);
        table.getColumnModel().getColumn(0).setMaxWidth(70);
        table.getTableHeader().setFont(LABEL_FONT);
        table.getTableHeader().setReorderingAllowed(false);
    }
}
