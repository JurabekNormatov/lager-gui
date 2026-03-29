package com.lager.gui.view;

import com.lager.gui.model.Produkt;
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

public class ProduktView {

    private ApiService apiService = new ApiService();
    private TableView<Produkt> tabelle = new TableView<>();
    private ObservableList<Produkt> daten = FXCollections.observableArrayList();

    private TextField nameField = new TextField();
    private TextField beschreibungField = new TextField();
    private TextField preisField = new TextField();
    private TextField bestandField = new TextField();
    private TextField mindestbestandField = new TextField();
    private Label statusLabel = new Label("");

    public VBox getView() {

        // ═══ TOPBAR ═══
        HBox topbar = new HBox();
        topbar.setPadding(new Insets(16, 24, 16, 24));
        topbar.setAlignment(Pos.CENTER_LEFT);
        topbar.setStyle(
            "-fx-background-color: white;" +
            "-fx-border-color: #e8edf3;" +
            "-fx-border-width: 0 0 1 0;"
        );

        VBox titelBox = new VBox(3);
        Label titel = new Label("Produktverwaltung");
        titel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 20));
        titel.setTextFill(Color.web("#1a2635"));
        Label subTitel = new Label("Verwalte deine Produkte — hinzufügen, bearbeiten, löschen");
        subTitel.setFont(Font.font("Segoe UI", 12));
        subTitel.setTextFill(Color.web("#8a9ab0"));
        titelBox.getChildren().addAll(titel, subTitel);

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        HBox apiBadgeBox = new HBox(6);
        apiBadgeBox.setAlignment(Pos.CENTER);
        apiBadgeBox.setPadding(new Insets(6, 14, 6, 14));
        apiBadgeBox.setStyle(
            "-fx-background-color: #e8f4ff;" +
            "-fx-border-color: #B5D4F4;" +
            "-fx-border-radius: 20;" +
            "-fx-background-radius: 20;"
        );
        Rectangle greenDot = new Rectangle(8, 8);
        greenDot.setArcWidth(8);
        greenDot.setArcHeight(8);
        greenDot.setFill(Color.web("#1D9E75"));
        Label apiText = new Label("API Connected");
        apiText.setFont(Font.font("Segoe UI", FontWeight.BOLD, 11));
        apiText.setTextFill(Color.web("#185FA5"));
        apiBadgeBox.getChildren().addAll(greenDot, apiText);

        topbar.getChildren().addAll(titelBox, spacer, apiBadgeBox);

        // ═══ STATISTIK KARTEN ═══
        HBox statsRow = new HBox(12);
        statsRow.setPadding(new Insets(16, 16, 8, 16));
        statsRow.setStyle("-fx-background-color: #f0f2f5;");

        Label anzahlLabel = new Label("0");
        Label niedrigLabel = new Label("0");
        Label wertLabel = new Label("€ 0");

        statsRow.getChildren().addAll(
            erstelleStatCard("Produkte gesamt", anzahlLabel, "#1a2635", "#EAF3DE", "#1D9E75"),
            erstelleStatCard("Niedriger Bestand", niedrigLabel, "#1a2635", "#FCEBEB", "#E24B4A"),
            erstelleStatCard("Lagerwert", wertLabel, "#1a2635", "#E6F1FB", "#185FA5")
        );

        // ═══ TABELLE ═══
        TableColumn<Produkt, Long> idCol = new TableColumn<>("ID");
        idCol.setCellValueFactory(d -> new javafx.beans.property.SimpleLongProperty(d.getValue().getId()).asObject());
        idCol.setPrefWidth(50);

        TableColumn<Produkt, String> nameCol = new TableColumn<>("Name");
        nameCol.setCellValueFactory(d -> new javafx.beans.property.SimpleStringProperty(d.getValue().getName()));
        nameCol.setPrefWidth(160);

        TableColumn<Produkt, String> beschCol = new TableColumn<>("Beschreibung");
        beschCol.setCellValueFactory(d -> new javafx.beans.property.SimpleStringProperty(d.getValue().getBeschreibung()));
        beschCol.setPrefWidth(200);

        TableColumn<Produkt, Double> preisCol = new TableColumn<>("Preis (€)");
        preisCol.setCellValueFactory(d -> new javafx.beans.property.SimpleDoubleProperty(d.getValue().getPreis()).asObject());
        preisCol.setPrefWidth(90);

        TableColumn<Produkt, Integer> bestandCol = new TableColumn<>("Bestand");
        bestandCol.setCellValueFactory(d -> new javafx.beans.property.SimpleIntegerProperty(d.getValue().getBestand()).asObject());
        bestandCol.setPrefWidth(80);

        TableColumn<Produkt, String> statusCol = new TableColumn<>("Status");
        statusCol.setCellValueFactory(d -> {
            int bestand = d.getValue().getBestand();
            int mindest = d.getValue().getMindestbestand();
            return new javafx.beans.property.SimpleStringProperty(bestand <= mindest ? "Niedrig" : "OK");
        });
        statusCol.setPrefWidth(80);

        tabelle.getColumns().addAll(idCol, nameCol, beschCol, preisCol, bestandCol, statusCol);
        tabelle.setItems(daten);
        tabelle.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY_ALL_COLUMNS);
        VBox.setVgrow(tabelle, Priority.ALWAYS);

        VBox tableCard = new VBox();
        tableCard.setStyle(
            "-fx-background-color: white;" +
            "-fx-background-radius: 10;" +
            "-fx-border-color: #e8edf3;" +
            "-fx-border-radius: 10;" +
            "-fx-border-width: 1;"
        );

        HBox tableHeader = new HBox();
        tableHeader.setPadding(new Insets(14, 16, 14, 16));
        tableHeader.setAlignment(Pos.CENTER_LEFT);
        tableHeader.setStyle("-fx-border-color: #f0f2f5; -fx-border-width: 0 0 1 0;");

        Label tableTitle = new Label("Produktliste");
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
        nameField.setPromptText("Produktname");
        beschreibungField.setPromptText("Beschreibung");
        preisField.setPromptText("0.00");
        bestandField.setPromptText("0");
        mindestbestandField.setPromptText("0");

        GridPane form = new GridPane();
        form.setHgap(12);
        form.setVgap(10);
        form.setPadding(new Insets(16, 20, 10, 20));
        form.setStyle(
            "-fx-background-color: white;" +
            "-fx-border-color: #e8edf3;" +
            "-fx-border-width: 1 0 0 0;"
        );

        form.add(erstelleFormLabel("Name"), 0, 0);
        form.add(nameField, 1, 0);
        form.add(erstelleFormLabel("Beschreibung"), 2, 0);
        form.add(beschreibungField, 3, 0);
        form.add(erstelleFormLabel("Preis (€)"), 0, 1);
        form.add(preisField, 1, 1);
        form.add(erstelleFormLabel("Bestand"), 2, 1);
        form.add(bestandField, 3, 1);
        form.add(erstelleFormLabel("Mindestbestand"), 0, 2);
        form.add(mindestbestandField, 1, 2);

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
        buttons.setStyle(
            "-fx-background-color: white;" +
            "-fx-border-color: #e8edf3;" +
            "-fx-border-width: 1 0 0 0;"
        );

        // ═══ AKTIONEN ═══
        hinzufuegenBtn.setOnAction(e -> produktHinzufuegen(anzahlLabel, niedrigLabel, wertLabel));
        aktualisierenBtn.setOnAction(e -> produktAktualisieren(anzahlLabel, niedrigLabel, wertLabel));
        loeschenBtn.setOnAction(e -> produktLoeschen(anzahlLabel, niedrigLabel, wertLabel));
        ladeBtn.setOnAction(e -> ladeDaten(anzahlLabel, niedrigLabel, wertLabel));

        tabelle.getSelectionModel().selectedItemProperty().addListener((obs, alt, neu) -> {
            if (neu != null) {
                nameField.setText(neu.getName());
                beschreibungField.setText(neu.getBeschreibung());
                preisField.setText(String.valueOf(neu.getPreis()));
                bestandField.setText(String.valueOf(neu.getBestand()));
                mindestbestandField.setText(String.valueOf(neu.getMindestbestand()));
                statusLabel.setTextFill(Color.web("#378ADD"));
                statusLabel.setText("Ausgewählt: " + neu.getName());
            }
        });

        ladeDaten(anzahlLabel, niedrigLabel, wertLabel);

        VBox layout = new VBox(topbar, statsRow, tableWrapper, form, buttons);
        layout.setStyle("-fx-background-color: #f0f2f5;");
        VBox.setVgrow(tableWrapper, Priority.ALWAYS);
        return layout;
    }

    private HBox erstelleStatCard(String label, Label wertLabel, String wertFarbe, String bgFarbe, String akzentFarbe) {
        VBox card = new VBox(6);
        card.setPadding(new Insets(16, 20, 16, 20));
        card.setStyle(
            "-fx-background-color: white;" +
            "-fx-background-radius: 10;" +
            "-fx-border-color: #e8edf3;" +
            "-fx-border-radius: 10;" +
            "-fx-border-width: 1;"
        );
        HBox.setHgrow(card, Priority.ALWAYS);

        Rectangle balken = new Rectangle(36, 4);
        balken.setArcWidth(4);
        balken.setArcHeight(4);
        balken.setFill(Color.web(akzentFarbe));

        wertLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 28));
        wertLabel.setTextFill(Color.web(wertFarbe));

        Label badge = new Label(label);
        badge.setFont(Font.font("Segoe UI", FontWeight.BOLD, 10));
        badge.setTextFill(Color.web(akzentFarbe));
        badge.setStyle(
            "-fx-background-color: " + bgFarbe + ";" +
            "-fx-background-radius: 20;" +
            "-fx-padding: 3 10;"
        );

        card.getChildren().addAll(balken, wertLabel, badge);
        HBox wrapper = new HBox(card);
        HBox.setHgrow(wrapper, Priority.ALWAYS);
        return wrapper;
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

    private void ladeDaten(Label anzahl, Label niedrig, Label wert) {
        daten.clear();
        daten.addAll(apiService.alleProdukte());
        anzahl.setText(String.valueOf(daten.size()));
        long niedrigCount = daten.stream()
            .filter(p -> p.getBestand() <= p.getMindestbestand()).count();
        niedrig.setText(String.valueOf(niedrigCount));
        double gesamtWert = daten.stream()
            .mapToDouble(p -> p.getPreis() * p.getBestand()).sum();
        wert.setText(String.format("€ %.0f", gesamtWert));
        statusLabel.setTextFill(Color.web("#1D9E75"));
        statusLabel.setText("Daten geladen");
    }

    private void produktHinzufuegen(Label anzahl, Label niedrig, Label wert) {
        if (nameField.getText().isEmpty() || preisField.getText().isEmpty()
                || bestandField.getText().isEmpty()) {
            statusLabel.setTextFill(Color.web("#E24B4A"));
            statusLabel.setText("Pflichtfelder ausfüllen!");
            return;
        }
        try {
            Produkt p = new Produkt();
            p.setName(nameField.getText());
            p.setBeschreibung(beschreibungField.getText());
            p.setPreis(Double.parseDouble(preisField.getText()));
            p.setBestand(Integer.parseInt(bestandField.getText()));
            p.setMindestbestand(mindestbestandField.getText().isEmpty() ? 0
                : Integer.parseInt(mindestbestandField.getText()));
            apiService.produktErstellen(p);
            ladeDaten(anzahl, niedrig, wert);
            felderLeeren();
            statusLabel.setTextFill(Color.web("#1D9E75"));
            statusLabel.setText("Produkt erfolgreich gespeichert!");
        } catch (NumberFormatException e) {
            statusLabel.setTextFill(Color.web("#E24B4A"));
            statusLabel.setText("Preis und Bestand müssen Zahlen sein!");
        }
    }

    private void produktAktualisieren(Label anzahl, Label niedrig, Label wert) {
        Produkt selected = tabelle.getSelectionModel().getSelectedItem();
        if (selected == null) {
            statusLabel.setTextFill(Color.web("#E24B4A"));
            statusLabel.setText("Bitte ein Produkt auswählen!");
            return;
        }
        selected.setName(nameField.getText());
        selected.setBeschreibung(beschreibungField.getText());
        selected.setPreis(Double.parseDouble(preisField.getText()));
        selected.setBestand(Integer.parseInt(bestandField.getText()));
        selected.setMindestbestand(Integer.parseInt(mindestbestandField.getText()));
        apiService.produktAktualisieren(selected.getId(), selected);
        ladeDaten(anzahl, niedrig, wert);
        felderLeeren();
        statusLabel.setTextFill(Color.web("#1D9E75"));
        statusLabel.setText("Produkt aktualisiert!");
    }

    private void produktLoeschen(Label anzahl, Label niedrig, Label wert) {
        Produkt selected = tabelle.getSelectionModel().getSelectedItem();
        if (selected == null) {
            statusLabel.setTextFill(Color.web("#E24B4A"));
            statusLabel.setText("Bitte ein Produkt auswählen!");
            return;
        }
        apiService.produktLoeschen(selected.getId());
        ladeDaten(anzahl, niedrig, wert);
        felderLeeren();
        statusLabel.setTextFill(Color.web("#1D9E75"));
        statusLabel.setText("Produkt gelöscht!");
    }

    private void felderLeeren() {
        nameField.clear();
        beschreibungField.clear();
        preisField.clear();
        bestandField.clear();
        mindestbestandField.clear();
    }
}