/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.kamus;

/**
 *
 * @author ASUS
 */

import com.kamus.dictionary.Dictionary;
import com.kamus.gimmick.GimmickHashMap;
import com.kamus.gimmick.GimmickInterface;
import com.kamus.gimmick.ImageGimmick;
import com.kamus.utils.CsvLoader;
import com.kamus.utils.State;
import java.awt.Color;
import java.util.List;
import javax.swing.DefaultListModel;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JWindow;
import javax.swing.Timer;

public class KamusForm extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(KamusForm.class.getName());

    /**
     * Creates new form KamusForm
     */
    private final Dictionary dictionary = new Dictionary();
    private final GimmickHashMap gimmickMap = new GimmickHashMap();
    private final DefaultListModel<String> listModel = new DefaultListModel<>();
    private List<String> allWords = List.of();
    private boolean updatingFromList = false;

    public KamusForm() {
        initComponents();
        setLocationRelativeTo(null);

        CsvLoader.load("/dataset/data.csv", dictionary);
        // Registrasi Easter Egg
        gimmickMap.put("walikota",
            new ImageGimmick("/images/rahmad-masud.png"));

        gimmickMap.put("gubernur",
            new ImageGimmick("/images/rudy-masud.png"));

        wordList.setModel(listModel);
        wordCountLabel.setText(dictionary.getTotalWords() + " kata tersimpan dalam Red-Black Tree");

        // mengetik -> daftar kata tersaring
        searchField.getDocument().addDocumentListener(new DocumentListener() {
            @Override public void insertUpdate(DocumentEvent e)  { filterList(); }
            @Override public void removeUpdate(DocumentEvent e)  { filterList(); }
            @Override public void changedUpdate(DocumentEvent e) { filterList(); }
        });

        // klik kata di daftar -> langsung dicari
        wordList.addListSelectionListener(e -> {
            if (e.getValueIsAdjusting()) return;
            String word = wordList.getSelectedValue();
            if (word != null) {
                updatingFromList = true;
                searchField.setText(word);
                updatingFromList = false;
                handleSearch();
            }
        });

        onDirectionChanged();
    }

    private State currentState() {
        return directionCombo.getSelectedIndex() == 1 ? State.ENG_TO_INDO : State.INDO_TO_ENG;
    }

    private void onDirectionChanged() {
        boolean toIndo = currentState() == State.ENG_TO_INDO;
        String hint = toIndo
                ? "Ketik kata Inggris (contoh: house, to eat)"
                : "Ketik kata Indonesia (contoh: rumah, makan)";
        searchField.setToolTipText(hint);
        listTitle.setText(toIndo ? "DAFTAR KATA INGGRIS (A-Z)" : "DAFTAR KATA INDONESIA (A-Z)");

        allWords = dictionary.getWords(currentState());
        searchField.setText("");
        filterList();
        showResult("Siap mencari", hint + " atau pilih dari daftar di kanan.", 1);
    }

    private void handleSwap() {
        directionCombo.setSelectedIndex(currentState() == State.ENG_TO_INDO ? 0 : 1);
    }

    private void filterList() {
        if (updatingFromList) return;
        String prefix = searchField.getText().trim().toLowerCase();
        listModel.clear();
        for (String w : allWords) {
            if (w.startsWith(prefix)) listModel.addElement(w);
        }
    }

    
    private void handleSearch() {
    String query = searchField.getText();

    if (query == null || query.isBlank()) {
        showResult("Kata kosong",
                "Masukkan kata yang ingin dicari.", 1);
        return;
    }

    query = query.trim().toLowerCase();

    // Periksa gimmick
    GimmickInterface gimmick = gimmickMap.get(query);

    System.out.println("Kata dicari: " + query);
    System.out.println("Gimmick ditemukan: " + (gimmick != null));

    if (gimmick != null) {
        String path = gimmick.trigger();
        System.out.println("Path gambar: " + path);
        showImageGimmick(path);
    }

    // Tetap lakukan pencarian Red-Black Tree
    String result = dictionary.lookup(query, currentState());

    if (result != null) {
        showResult(query, result, 0);
    } else {
        showResult("Tidak ditemukan",
                "Kata '" + query + "' tidak ada di kamus.", 1);
    }
}
    
    
    private void showImageGimmick(String imagePath) {

        java.net.URL imageURL =
                getClass().getResource(imagePath);
        System.out.println("URL gambar: " + imageURL);

        if (imageURL == null) {
            System.out.println(
                    "Gambar tidak ditemukan: " + imagePath
            );
            return;
        }

        ImageIcon icon = new ImageIcon(imageURL);
        JLabel imageLabel = new JLabel(icon);

        JWindow popup = new JWindow(this);
        popup.add(imageLabel);

        popup.pack();
        popup.setLocationRelativeTo(this);
        popup.setAlwaysOnTop(true);
        popup.setVisible(true);

        // Gambar menghilang setelah 1,5 detik
        Timer timer = new Timer(1500, e -> popup.dispose());

        timer.setRepeats(false);
        timer.start();
    }



    /** mode: 0 = normal, 1 = kosong/abu-abu, 2 = easter egg (kuning) */
    private void showResult(String title, String body, int mode) {
        Color accent = new Color(0x4F46E5);
        Color muted = new Color(0x6B7280);
        Color text = new Color(0x1F2937);

        resultCard.setBackground(mode == 2 ? new Color(0xFFFBEB) : Color.WHITE);
        resultTitle.setText(title);
        resultTitle.setForeground(mode == 0 ? accent : mode == 1 ? muted : new Color(0xF59E0B));
        resultBody.setText(body);
        resultBody.setForeground(mode == 1 ? muted : text);
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        titleLabel = new javax.swing.JLabel();
        wordCountLabel = new javax.swing.JLabel();
        directionCombo = new javax.swing.JComboBox<>();
        swapButton = new javax.swing.JButton();
        searchField = new javax.swing.JTextField();
        searchButton = new javax.swing.JButton();
        resultCard = new javax.swing.JPanel();
        resultTitle = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        resultBody = new javax.swing.JTextArea();
        listTitle = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        wordList = new javax.swing.JList<>();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        titleLabel.setText("Kamus Dwibahasa Indonesia - Inggris");

        directionCombo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "ID -> EN", "EN -> ID" }));
        directionCombo.addActionListener(this::directionComboActionPerformed);

        swapButton.setText("Tukar");
        swapButton.addActionListener(this::swapButtonActionPerformed);

        searchField.addActionListener(this::searchFieldActionPerformed);

        searchButton.setText("Cari");
        searchButton.addActionListener(this::searchButtonActionPerformed);

        resultCard.setBackground(new java.awt.Color(255, 255, 255));
        resultCard.setPreferredSize(new java.awt.Dimension(264, 113));

        resultTitle.setText("jLabel1");

        resultBody.setEditable(false);
        resultBody.setColumns(20);
        resultBody.setLineWrap(true);
        resultBody.setRows(5);
        resultBody.setWrapStyleWord(true);
        jScrollPane1.setViewportView(resultBody);

        javax.swing.GroupLayout resultCardLayout = new javax.swing.GroupLayout(resultCard);
        resultCard.setLayout(resultCardLayout);
        resultCardLayout.setHorizontalGroup(
            resultCardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, resultCardLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(resultCardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 252, Short.MAX_VALUE)
                    .addComponent(resultTitle, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        resultCardLayout.setVerticalGroup(
            resultCardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(resultCardLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(resultTitle)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 73, Short.MAX_VALUE)
                .addContainerGap())
        );

        wordList.setModel(new javax.swing.AbstractListModel<String>() {
            String[] strings = { "Item 1", "Item 2", "Item 3", "Item 4", "Item 5" };
            public int getSize() { return strings.length; }
            public String getElementAt(int i) { return strings[i]; }
        });
        jScrollPane2.setViewportView(wordList);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                        .addComponent(searchField, javax.swing.GroupLayout.PREFERRED_SIZE, 204, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(searchButton, javax.swing.GroupLayout.PREFERRED_SIZE, 55, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(directionCombo, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                        .addGap(1, 1, 1)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 264, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(resultCard, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(listTitle, javax.swing.GroupLayout.PREFERRED_SIZE, 194, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(wordCountLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 210, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(swapButton, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(titleLabel)
                .addGap(100, 100, 100))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(titleLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(directionCombo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(searchField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(searchButton))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(resultCard, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(swapButton))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(listTitle, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(4, 4, 4)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 113, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(wordCountLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 19, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(34, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void directionComboActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_directionComboActionPerformed
       onDirectionChanged();        // TODO add your handling code here:
    }//GEN-LAST:event_directionComboActionPerformed

    private void swapButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_swapButtonActionPerformed
handleSwap();        // TODO add your handling code here:
    }//GEN-LAST:event_swapButtonActionPerformed

    private void searchFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_searchFieldActionPerformed
handleSearch();        // TODO add your handling code here:
    }//GEN-LAST:event_searchFieldActionPerformed

    private void searchButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_searchButtonActionPerformed
handleSearch();        // TODO add your handling code here:
    }//GEN-LAST:event_searchButtonActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new KamusForm().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JComboBox<String> directionCombo;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JLabel listTitle;
    private javax.swing.JTextArea resultBody;
    private javax.swing.JPanel resultCard;
    private javax.swing.JLabel resultTitle;
    private javax.swing.JButton searchButton;
    private javax.swing.JTextField searchField;
    private javax.swing.JButton swapButton;
    private javax.swing.JLabel titleLabel;
    private javax.swing.JLabel wordCountLabel;
    private javax.swing.JList<String> wordList;
    // End of variables declaration//GEN-END:variables
}
