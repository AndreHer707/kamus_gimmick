package com.kamus;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public class Main {
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {
            // jika gagal, Swing memakai tampilan bawaan
        }
        SwingUtilities.invokeLater(() -> new KamusForm().setVisible(true));
    }
}
