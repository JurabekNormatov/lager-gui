package com.lager.gui;

import com.lager.gui.view.KategorieView;
import com.lager.gui.view.LieferantView;
import com.lager.gui.view.ProduktView;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class MainApp extends Application {

    private BorderPane mainArea = new BorderPane();
    private VBox sidebarNav;

    @Override
    public void start(Stage stage) {

        // ═══ SIDEBAR ═══
        VBox sidebar = new VBox();
        sidebar.setPrefWidth(200);
        sidebar.setMinWidth(200);
        sidebar.setStyle("-fx-background-color: #1e2d3d;");

        // Logo
        VBox logoBox = new VBox(6);
        logoBox.setPadding(new Insets(20, 16, 16, 16));
        logoBox.setStyle("-fx-border-color: #2a3f55; -fx-border-width: 0 0 1 0;");

        StackPane iconBox = new StackPane();
        Rectangle iconBg = new Rectangle(36, 36);
        iconBg.setArcWidth(8);
        iconBg.setArcHeight(8);
        iconBg.setFill(Color.web("#378ADD"));
        Label iconLbl = new Label("LM");
        iconLbl.setFont(Font.font("Segoe UI", FontWeight.BOLD, 13));
        iconLbl.setTextFill(Color.WHITE);
        iconBox.getChildren().addAll(iconBg, iconLbl);

        Label logoTitle = new Label("Lager Management");
        logoTitle.setFont(Font.font("Segoe UI", FontWeight.BOLD, 13));
        logoTitle.setTextFill(Color.WHITE);

        Label logoSub = new Label("Warehouse Control v1.0");
        logoSub.setFont(Font.font("Segoe UI", 10));
        logoSub.setTextFill(Color.web("#5a7a9a"));

        logoBox.getChildren().addAll(iconBox, logoTitle, logoSub);

        // Navigation
        sidebarNav = new VBox();
        sidebarNav.setPadding(new Insets(12, 0, 0, 0));

        VBox produktNav = erstelleNavItem("Produkte", true);
        VBox kategorieNav = erstelleNavItem("Kategorien", false);
        VBox lieferantNav = erstelleNavItem("Lieferanten", false);

        ProduktView produktView = new ProduktView();
        KategorieView kategorieView = new KategorieView();
        LieferantView lieferantView = new LieferantView();

        produktNav.setOnMouseClicked(e -> {
            mainArea.setCenter(produktView.getView());
            setAktivNav(produktNav);
        });
        kategorieNav.setOnMouseClicked(e -> {
            mainArea.setCenter(kategorieView.getView());
            setAktivNav(kategorieNav);
        });
        lieferantNav.setOnMouseClicked(e -> {
            mainArea.setCenter(lieferantView.getView());
            setAktivNav(lieferantNav);
        });

        sidebarNav.getChildren().addAll(produktNav, kategorieNav, lieferantNav);
        sidebar.getChildren().addAll(logoBox, sidebarNav);

        // ═══ MAIN AREA ═══
        mainArea.setCenter(produktView.getView());
        mainArea.setStyle("-fx-background-color: #f0f2f5;");

        // ═══ ROOT LAYOUT ═══
        HBox root = new HBox(sidebar, mainArea);
        HBox.setHgrow(mainArea, Priority.ALWAYS);

        Scene scene = new Scene(root, 1100, 700);
        System.out.println("CSS URL: " + getClass().getResource("/styles.css"));
        scene.getStylesheets().add(
            getClass().getResource("/styles.css").toExternalForm()
        );

        stage.setTitle("Lager Management System");
        stage.setScene(scene);
        stage.setMinWidth(900);
        stage.setMinHeight(600);
        stage.show();
    }

    private VBox erstelleNavItem(String text, boolean aktiv) {
        VBox item = new VBox();
        item.setPadding(new Insets(11, 16, 11, 16));
        item.setCursor(javafx.scene.Cursor.HAND);

        HBox row = new HBox(10);
        row.setAlignment(Pos.CENTER_LEFT);

        Rectangle dot = new Rectangle(7, 7);
        dot.setArcWidth(7);
        dot.setArcHeight(7);

        Label lbl = new Label(text);
        lbl.setFont(Font.font("Segoe UI", FontWeight.BOLD, 12));

        row.getChildren().addAll(dot, lbl);
        item.getChildren().add(row);

        if (aktiv) {
            item.setStyle("-fx-background-color: #253647; -fx-border-color: #378ADD; -fx-border-width: 0 0 0 3;");
            dot.setFill(Color.web("#378ADD"));
            lbl.setTextFill(Color.WHITE);
        } else {
            item.setStyle("-fx-background-color: transparent; -fx-border-color: transparent; -fx-border-width: 0 0 0 3;");
            dot.setFill(Color.web("#3a5a7a"));
            lbl.setTextFill(Color.web("#5a7a9a"));
        }

        item.setOnMouseEntered(e -> {
            if (!item.getStyle().contains("#253647")) {
                item.setStyle("-fx-background-color: #1a2835; -fx-border-color: transparent; -fx-border-width: 0 0 0 3;");
            }
        });
        item.setOnMouseExited(e -> {
            if (!item.getStyle().contains("#253647")) {
                item.setStyle("-fx-background-color: transparent; -fx-border-color: transparent; -fx-border-width: 0 0 0 3;");
                lbl.setTextFill(Color.web("#5a7a9a"));
            }
        });

        return item;
    }

    private void setAktivNav(VBox aktiv) {
        for (javafx.scene.Node node : sidebarNav.getChildren()) {
            VBox item = (VBox) node;
            HBox row = (HBox) item.getChildren().get(0);
            Rectangle dot = (Rectangle) row.getChildren().get(0);
            Label lbl = (Label) row.getChildren().get(1);
            if (item == aktiv) {
                item.setStyle("-fx-background-color: #253647; -fx-border-color: #378ADD; -fx-border-width: 0 0 0 3;");
                dot.setFill(Color.web("#378ADD"));
                lbl.setTextFill(Color.WHITE);
            } else {
                item.setStyle("-fx-background-color: transparent; -fx-border-color: transparent; -fx-border-width: 0 0 0 3;");
                dot.setFill(Color.web("#3a5a7a"));
                lbl.setTextFill(Color.web("#5a7a9a"));
            }
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}