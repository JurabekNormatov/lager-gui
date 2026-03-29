package com.lager.gui.view;

import com.lager.gui.model.Kategorie;
import com.lager.gui.service.ApiService;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

public class KategorieView {

    private ApiService apiService = new ApiService();
    private TableView<Kategorie> tabelle = new TableView<>();
    private ObservableList<Kategorie> daten = FXCollections.observableArrayList();

    private TextField nameField = new TextField();
    private TextField beschreibungField = new TextField();
    private Label statusLabel = new Label("");

    public VBox getView() {

        // ═══ TOPBAR ═══
        HBox topbar = new HBox();
        topbar.setPadding(new Insets(16, 24, 16, 24));
        topbar.setAlignment(Pos.CENTER_LEFT);
        topbar.setStyle("-fx-background-color: white; -fx-border-color: #e8edf3; -fx-border-width: 0 0 1 0;");

        VBox titelBox = new VBox(3);
        Label titel = new Label("Kategorieverwaltung");
        titel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 20));
        titel.setTextFill(Color.web("#1a2635"));
        Label subTitel = new Label("Verwalte deine Kategorien — hinzufügen, bearbeiten, löschen");
        subTitel.setFont(Font.font("Segoe UI", 12));
        subTitel.setTextFill(Color.web("#8a9ab0"));
        titelBox.getChildren().addAll(titel, subTitel);

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        HBox apiBadgeBox = new HBox(6);
        apiBadgeBox.setAlignment(Pos.CENTER);
        apiBadgeBox.setPadding(new Insets(6, 14, 6, 14));
        apiBadgeBox.setStyle("-fx-background-color: #e8f4ff; -fx-border-color: #B5D4F4; -fx-border-radius: 20; -fx-background-radius: 20;");
        Rectangle greenDot = new Rectangle(8, 8);
        greenDot.setArcWidth(8);
        greenDot.setArcHeight(8);
        greenDot.setFill(Color.web("#1D9E75"));
        Label apiText = new Label("API Connected");
        apiText.setFont(Font.font("Segoe UI", FontWeight.BOLD, 11));
        apiText.setTextFill(Color.web("#185FA5"));
        apiBadgeBox.getChildren().addAll(greenDot, apiText);
        topbar.getChildren().addAll(titelBox, spacer, apiBadgeBox);

        // ═══ STAT KARTE ═══
        HBox statsRow = new HBox(12);
        statsRow.setPadding(new Insets(16, 16, 8, 16));
        statsRow.setStyle("-fx-background-color: #f0f2f5;");

        Label anzahlLabel = new Label("0");
        VBox card = new VBox(6);
        card.setPadding(new Insets(16, 20, 16, 20));
        card.setStyle("-fx-background-color: white; -fx-background-radius: 10; -fx-border-color: #e8edf3; -fx-border-radius: 10; -fx-border-width: 1;");
        HBox.setHgrow(card, Priority.ALWAYS);

        Rectangle balken = new Rectangle(36, 4);
        balken.setArcWidth(4);
        balken.setArcHeight(4);
        balken.setFill(Color.web("#1D9E75"));

        anzahlLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 28));
        anzahlLabel.setTextFill(Color.web("#1a2635"));

        Label badge = new Label("Kategorien gesamt");
        badge.setFont(Font.font("Segoe UI", FontWeight.BOLD, 10));
        badge.setTextFill(Color.web("#1D9E75"));
        badge.setStyle("-fx-background-color: #EAF3DE; -fx-background-radius: 20; -fx-padding: 3 10;");

        card.getChildren().addAll(balken, anzahlLabel, badge);
        statsRow.getChildren().add(card);

        // ═══ TABELLE ═══
        TableColumn<Kategorie, Long> idCol = new TableColumn<>("ID");
        idCol.setCellValueFactory(d -> new javafx.beans.property.SimpleLongProperty(d.getValue().getId()).asObject());
        idCol.setPrefWidth(60);

        TableColumn<Kategorie, String> nameCol = new TableColumn<>("Name");
        nameCol.setCellValueFactory(d -> new javafx.beans.property.SimpleStringProperty(d.getValue().getName()));
        nameCol.setPrefWidth(250);

        TableColumn<Kategorie, String> beschCol = new TableColumn<>("Beschreibung");
        beschCol.setCellValueFactory(d -> new javafx.beans.property.SimpleStringProperty(d.getValue().getBeschreibung()));
        beschCol.setPrefWidth(400);

        tabelle.getColumns().addAll(idCol, nameCol, beschCol);
        tabelle.setItems(daten);
        tabelle.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY_ALL_COLUMNS);
        VBox.setVgrow(tabelle, Priority.ALWAYS);

        VBox tableCard = new VBox();
        tableCard.setStyle("-fx-background-color: white; -fx-background-radius: 10; -fx-border-color: #e8edf3; -fx-border-radius: 10; -fx-border-width: 1;");

        HBox tableHeader = new HBox();
        tableHeader.setPadding(new Insets(14, 16, 14, 16));
        tableHeader.setAlignment(Pos.CENTER_LEFT);
        tableHeader.setStyle("-fx-border-color: #f0f2f5; -fx-border-width: 0 0 1 0;");
        Label tableTitle = new Label("Kategorieliste");
        tableTitle.setFont(Font.font("Segoe UI", FontWeight.BOLD, 14));
        tableTitle.setTextFill(Color.web("#1a2635"));
        tableHeader.getChildren().add(tableTitle);
        tableCard.getChildren().addAll(tableHeader, tabelle);

        VBox tableWrapper = new VBox(tableCard);
        tableWrapper.setPadding(new Insets(8, 16, 8, 16));
        tableWrapper.setStyle("-fx-background-color: #f0f2f5;");
        VBox.setVgrow(tableWrapper, Priority.ALWAYS);
        VBox.setVgrow(tableCard, Priority.ALWAYS);

        // ═══ FORMULAR ═══
        nameField.setPromptText("Kategoriename");
        beschreibungField.setPromptText("Beschreibung der Kategorie");

        GridPane form = new GridPane();
        form.setHgap(12);
        form.setVgap(10);
        form.setPadding(new Insets(16, 20, 10, 20));
        form.setStyle("-fx-background-color: white; -fx-border-color: #e8edf3; -fx-border-width: 1 0 0 0;");

        form.add(erstelleFormLabel("Name"), 0, 0);
        form.add(nameField, 1, 0);
        form.add(erstelleFormLabel("Beschreibung"), 2, 0);
        form.add(beschreibungField, 3, 0);

        // ═══ BUTTONS ═══
        Button hinzufuegenBtn = erstelleButton("+ Speichern", "#378ADD", "white");
        Button aktualisierenBtn = erstelleButton("Aktualisieren", "#EAF3DE", "#3B6D11");
        Button loeschenBtn = erstelleButton("Löschen", "#FCEBEB", "#A32D2D");
        Button ladeBtn = erstelleButton("Neu laden", "#f0f2f5", "#5a7a9a");

        statusLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 11));
        statusLabel.setTextFill(Color.web("#1D9E75"));

        HBox buttons = new HBox(10, hinzufuegenBtn, aktualisierenBtn, loeschenBtn, ladeBtn, statusLabel);
        buttons.setPadding(new Insets(12, 20, 16, 20));
        buttons.setAlignment(Pos.CENTER_LEFT);
        buttons.setStyle("-fx-background-color: white; -fx-border-color: #e8edf3; -fx-border-width: 1 0 0 0;");

        hinzufuegenBtn.setOnAction(e -> kategorieHinzufuegen(anzahlLabel));
        aktualisierenBtn.setOnAction(e -> kategorieAktualisieren(anzahlLabel));
        loeschenBtn.setOnAction(e -> kategorieLoeschen(anzahlLabel));
        ladeBtn.setOnAction(e -> ladeDaten(anzahlLabel));

        tabelle.getSelectionModel().selectedItemProperty().addListener((obs, alt, neu) -> {
            if (neu != null) {
                nameField.setText(neu.getName());
                beschreibungField.setText(neu.getBeschreibung());
                statusLabel.setTextFill(Color.web("#378ADD"));
                statusLabel.setText("Ausgewählt: " + neu.getName());
            }
        });

        ladeDaten(anzahlLabel);

        VBox layout = new VBox(topbar, statsRow, tableWrapper, form, buttons);
        layout.setStyle("-fx-background-color: #f0f2f5;");
        VBox.setVgrow(tableWrapper, Priority.ALWAYS);
        return layout;
    }

    private Label erstelleFormLabel(String text) {
        Label l = new Label(text);
        l.setTextFill(Color.web("#5a7a9a"));
        l.setFont(Font.font("Segoe UI", FontWeight.BOLD, 12));
        return l;
    }

    private Button erstelleButton(String text, String bg, String fg) {
        Button btn = new Button(text);
        btn.setStyle(
            "-fx-background-color: " + bg + ";" +
            "-fx-text-fill: " + fg + ";" +
            "-fx-background-radius: 7;" +
            "-fx-padding: 9 18;" +
            "-fx-font-weight: bold;" +
            "-fx-font-size: 12px;" +
            "-fx-cursor: hand;"
        );
        btn.setOnMouseEntered(e -> btn.setOpacity(0.85));
        btn.setOnMouseExited(e -> btn.setOpacity(1.0));
        return btn;
    }

    private void ladeDaten(Label anzahl) {
        daten.clear();
        daten.addAll(apiService.alleKategorien());
        anzahl.setText(String.valueOf(daten.size()));
        statusLabel.setTextFill(Color.web("#1D9E75"));
        statusLabel.setText("Daten geladen");
    }

    private void kategorieHinzufuegen(Label anzahl) {
        if (nameField.getText().isEmpty()) {
            statusLabel.setTextFill(Color.web("#E24B4A"));
            statusLabel.setText("Name ist Pflichtfeld!");
            return;
        }
        Kategorie k = new Kategorie();
        k.setName(nameField.getText());
        k.setBeschreibung(beschreibungField.getText());
        apiService.kategorieErstellen(k);
        ladeDaten(anzahl);
        felderLeeren();
        statusLabel.setTextFill(Color.web("#1D9E75"));
        statusLabel.setText("Kategorie erfolgreich gespeichert!");
    }

    private void kategorieAktualisieren(Label anzahl) {
        Kategorie selected = tabelle.getSelectionModel().getSelectedItem();
        if (selected == null) {
            statusLabel.setTextFill(Color.web("#E24B4A"));
            statusLabel.setText("Bitte eine Kategorie auswählen!");
            return;
        }
        selected.setName(nameField.getText());
        selected.setBeschreibung(beschreibungField.getText());
        
        apiService.kategorieAktualisieren(selected.getId(), selected);
        ladeDaten(anzahl);
        felderLeeren();
        statusLabel.setTextFill(Color.web("#1D9E75"));
        statusLabel.setText("Kategorie aktualisiert!");
    }

    private void kategorieLoeschen(Label anzahl) {
        Kategorie selected = tabelle.getSelectionModel().getSelectedItem();
        if (selected == null) {
            statusLabel.setTextFill(Color.web("#E24B4A"));
            statusLabel.setText("Bitte eine Kategorie auswählen!");
            return;
        }
        apiService.kategorieLoeschen(selected.getId());
        ladeDaten(anzahl);
        felderLeeren();
        statusLabel.setTextFill(Color.web("#1D9E75"));
        statusLabel.setText("Kategorie gelöscht!");
    }

    private void felderLeeren() {
        nameField.clear();
        beschreibungField.clear();
    }
}