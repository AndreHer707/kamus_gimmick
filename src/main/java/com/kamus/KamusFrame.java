package com.kamus;

import com.kamus.dictionary.Dictionary;
import com.kamus.gimmick.GimmickHashMap;
import com.kamus.gimmick.GimmickInterface;
import com.kamus.gimmick.HelloGimmick;
import com.kamus.utils.CsvLoader;
import com.kamus.utils.Language;
import com.kamus.utils.State;

import javax.swing.BorderFactory;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.util.List;

public class KamusFrame extends JFrame {

    // ===== PALET WARNA — ubah di sini untuk ganti tema =====
    private static final Color ACCENT     = new Color(0x4F46E5); // header & tombol
    private static final Color BG         = new Color(0xF5F6FA); // latar jendela
    private static final Color CARD       = Color.WHITE;         // latar kartu/panel
    private static final Color TEXT       = new Color(0x1F2937);
    private static final Color MUTED      = new Color(0x6B7280);
    private static final Color BORDER     = new Color(0xE5E7EB);
    private static final Color GIMMICK    = new Color(0xF59E0B); // garis/judul easter egg
    private static final Color GIMMICK_BG = new Color(0xFFFBEB); // latar easter egg

    private enum Mode { NORMAL, EMPTY, GIMMICK }

    // ===== Komponen GUI =====
    private final JComboBox<Language> directionCombo = new JComboBox<>();
    private final JButton swapButton = new JButton("Tukar");
    private final JTextField searchField = new JTextField();
    private final JButton searchButton = new JButton("Cari");
    private final JPanel resultCard = new JPanel(new BorderLayout(0, 8));
    private final JLabel resultTitle = new JLabel();
    private final JTextArea resultBody = new JTextArea();
    private final JLabel wordCountLabel = new JLabel();
    private final JLabel listTitle = new JLabel();
    private final DefaultListModel<String> listModel = new DefaultListModel<>();
    private final JList<String> wordList = new JList<>(listModel);

    // ===== Logika (tidak diubah) =====
    private final Dictionary dictionary = new Dictionary();
    private final GimmickHashMap gimmickMap = new GimmickHashMap();

    private List<String> allWords = List.of();
    private boolean updatingFromList = false;

    public KamusFrame() {
        super("Kamus Bahasa Indonesia - Red-Black Tree");

        CsvLoader.load("/dataset/data.csv", dictionary);
        gimmickMap.put("halo", new HelloGimmick());
        gimmickMap.put("rbt", new HelloGimmick());

        buildUi();
        wireEvents();
        onDirectionChanged();

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(900, 540);
        setMinimumSize(new Dimension(720, 440));
        setLocationRelativeTo(null); // tampil di tengah layar
    }

    // =====================================================================
    //  MEMBANGUN TAMPILAN
    // =====================================================================
    private void buildUi() {
        getContentPane().setBackground(BG);
        setLayout(new BorderLayout());

        // ---- Header (atas) ----
        JPanel header = new JPanel(new GridLayout(2, 1, 0, 2));
        header.setBackground(ACCENT);
        header.setBorder(new EmptyBorder(16, 24, 16, 24));

        JLabel title = new JLabel("Kamus Indonesia - Inggris");
        title.setFont(title.getFont().deriveFont(Font.BOLD, 22f));
        title.setForeground(Color.WHITE);

        wordCountLabel.setText(dictionary.getTotalWords() + " kata tersimpan dalam Red-Black Tree");
        wordCountLabel.setForeground(new Color(255, 255, 255, 210));

        header.add(title);
        header.add(wordCountLabel);
        add(header, BorderLayout.NORTH);

        // ---- Area tengah: arah + kolom cari + kartu hasil ----
        JPanel center = new JPanel(new BorderLayout(0, 14));
        center.setOpaque(false);
        center.setBorder(new EmptyBorder(20, 24, 20, 16));

        directionCombo.addItem(Language.INDONESIAN);
        directionCombo.addItem(Language.ENGLISH);
        directionCombo.setPreferredSize(new Dimension(200, 30));

        JPanel directionRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        directionRow.setOpaque(false);
        directionRow.add(directionCombo);
        directionRow.add(swapButton);

        searchField.setFont(searchField.getFont().deriveFont(15f));
        searchField.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(BORDER), new EmptyBorder(8, 10, 8, 10)));

        searchButton.setBackground(ACCENT);
        searchButton.setForeground(Color.WHITE);
        searchButton.setFocusPainted(false);
        searchButton.setPreferredSize(new Dimension(90, 36));

        JPanel searchRow = new JPanel(new BorderLayout(8, 0));
        searchRow.setOpaque(false);
        searchRow.add(searchField, BorderLayout.CENTER);
        searchRow.add(searchButton, BorderLayout.EAST);

        JPanel top = new JPanel(new GridLayout(2, 1, 0, 10));
        top.setOpaque(false);
        top.add(directionRow);
        top.add(searchRow);

        resultTitle.setFont(resultTitle.getFont().deriveFont(Font.BOLD, 24f));
        resultBody.setEditable(false);
        resultBody.setLineWrap(true);
        resultBody.setWrapStyleWord(true);
        resultBody.setOpaque(false);
        resultBody.setBorder(null);
        resultBody.setFont(resultBody.getFont().deriveFont(18f));
        resultCard.add(resultTitle, BorderLayout.NORTH);
        resultCard.add(resultBody, BorderLayout.CENTER);

        center.add(top, BorderLayout.NORTH);
        center.add(resultCard, BorderLayout.CENTER);
        add(center, BorderLayout.CENTER);

        // ---- Panel kanan: daftar kata (urut abjad dari in-order RBT) ----
        JPanel side = new JPanel(new BorderLayout(0, 8));
        side.setBackground(CARD);
        side.setBorder(new EmptyBorder(20, 16, 16, 16));
        side.setPreferredSize(new Dimension(230, 0));

        listTitle.setFont(listTitle.getFont().deriveFont(Font.BOLD, 12f));
        listTitle.setForeground(MUTED);

        wordList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        wordList.setFixedCellHeight(26);
        JScrollPane scroll = new JScrollPane(wordList);
        scroll.setBorder(new LineBorder(BORDER));

        side.add(listTitle, BorderLayout.NORTH);
        side.add(scroll, BorderLayout.CENTER);
        add(side, BorderLayout.EAST);
    }

    // =====================================================================
    //  EVENT (pengganti onAction="#..." di FXML)
    // =====================================================================
    private void wireEvents() {
        directionCombo.addActionListener(e -> onDirectionChanged());
        swapButton.addActionListener(e -> handleSwap());
        searchButton.addActionListener(e -> handleSearch());
        searchField.addActionListener(e -> handleSearch()); // tekan Enter

        // Mengetik -> daftar kata disaring berdasarkan awalan
        searchField.getDocument().addDocumentListener(new DocumentListener() {
            @Override public void insertUpdate(DocumentEvent e)  { filterList(); }
            @Override public void removeUpdate(DocumentEvent e)  { filterList(); }
            @Override public void changedUpdate(DocumentEvent e) { filterList(); }
        });

        // Klik satu kata di daftar -> langsung dicari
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
    }

    // =====================================================================
    //  LOGIKA TAMPILAN
    // =====================================================================
    private State currentState() {
        return directionCombo.getSelectedItem() == Language.ENGLISH
                ? State.ENG_TO_INDO
                : State.INDO_TO_ENG;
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
        showResult("Siap mencari", hint + " atau pilih dari daftar di kanan.", Mode.EMPTY);
    }

    private void handleSwap() {
        directionCombo.setSelectedItem(
                currentState() == State.ENG_TO_INDO ? Language.INDONESIAN : Language.ENGLISH);
    }

    private void filterList() {
        if (updatingFromList) return;
        String prefix = searchField.getText().trim().toLowerCase();
        listModel.clear();
        for (String w : allWords) {
            if (w.startsWith(prefix)) {
                listModel.addElement(w);
            }
        }
    }

    private void handleSearch() {
        String query = searchField.getText();
        if (query == null || query.isBlank()) {
            showResult("Kata kosong", "Masukkan kata yang ingin dicari.", Mode.EMPTY);
            return;
        }
        query = query.trim();

        GimmickInterface gimmick = gimmickMap.get(query);
        if (gimmick != null) {
            showResult("Easter Egg!", gimmick.trigger(), Mode.GIMMICK);
            return;
        }

        String result = dictionary.lookup(query, currentState());
        if (result != null) {
            showResult(query, result, Mode.NORMAL);
        } else {
            showResult("Tidak ditemukan", "Kata '" + query + "' tidak ada di kamus.", Mode.EMPTY);
        }
    }

    /** Menampilkan hasil pada kartu; warna menyesuaikan mode. */
    private void showResult(String title, String body, Mode mode) {
        Color bg = CARD;
        Color border = BORDER;
        Color titleColor = ACCENT;
        Color bodyColor = TEXT;

        switch (mode) {
            case EMPTY:
                titleColor = MUTED;
                bodyColor = MUTED;
                break;
            case GIMMICK:
                bg = GIMMICK_BG;
                border = GIMMICK;
                titleColor = GIMMICK;
                break;
            default:
                break;
        }

        resultCard.setBackground(bg);
        resultCard.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(border), new EmptyBorder(20, 20, 20, 20)));
        resultTitle.setText(title);
        resultTitle.setForeground(titleColor);
        resultBody.setText(body);
        resultBody.setForeground(bodyColor);
        resultCard.revalidate();
        resultCard.repaint();
    }
}
