package com.kamus;

import com.kamus.dictionary.Dictionary;
import com.kamus.gimmick.GimmickHashMap;
import com.kamus.gimmick.GimmickInterface;
import com.kamus.gimmick.HelloGimmick;
import com.kamus.utils.CsvLoader;
import com.kamus.utils.Language;
import com.kamus.utils.State;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

public class MainController {
    @FXML
    private TextField searchField;

    @FXML
    private ComboBox<Language> directionComboBox;

    @FXML
    private TextArea resultArea;

    private final Dictionary dictionary = new Dictionary();
    private final GimmickHashMap gimmickMap = new GimmickHashMap();

    @FXML
    public void initialize() {
        CsvLoader.load("/dataset/data.csv", dictionary);
        gimmickMap.put("halo", new HelloGimmick());
        gimmickMap.put("rbt", new HelloGimmick());

        if (directionComboBox != null) {
            directionComboBox.getItems().addAll(Language.INDONESIAN, Language.ENGLISH);
            directionComboBox.getSelectionModel().selectFirst();
        }
    }

    @FXML
    private void handleSearch() {
        String query = searchField.getText();
        if (query == null || query.isBlank()) {
            resultArea.setText("Masukkan kata yang ingin dicari.");
            return;
        }

        GimmickInterface gimmick = gimmickMap.get(query.trim());
        if (gimmick != null) {
            resultArea.setText(gimmick.trigger());
            return;
        }

        State state = (directionComboBox != null && directionComboBox.getValue() == Language.ENGLISH)
                ? State.ENG_TO_INDO
                : State.INDO_TO_ENG;

        String result = dictionary.lookup(query, state);
        if (result != null) {
            resultArea.setText(result);
        } else {
            resultArea.setText("Kata '" + query.trim() + "' tidak ditemukan di kamus.");
        }
    }
}
