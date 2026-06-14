package ru.practice.cardnotification.ui;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;

import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import ru.practice.cardnotification.card.Card;
import ru.practice.cardnotification.client.Client;
import ru.practice.cardnotification.repository.CardRepository;
import ru.practice.cardnotification.repository.ClientRepository;

import java.time.LocalDate;

public class CardApplication extends Application {

    private final ClientRepository clientRepository =
            new ClientRepository();

    private final CardRepository cardRepository =
            new CardRepository();

    private Long nextClientId = 1L;
    private Long nextCardId = 1L;

    @Override
    public void start(Stage stage) {

        Label titleLabel =
                new Label("Card Notification System");

        titleLabel.setStyle(
                "-fx-font-size: 22px;" +
                        "-fx-font-weight: bold;"
        );

        Label clientLabel =
                new Label("Создание клиента");

        TextField nameField = new TextField();
        nameField.setPromptText("Имя клиента");

        TextField birthDateField = new TextField();
        birthDateField.setPromptText("Дата рождения (ГГГГ-ММ-ДД)");

        TextField emailField = new TextField();
        emailField.setPromptText("Email клиента");

        Button createClientButton =
                new Button("Создать клиента");

        createClientButton.setStyle(
                "-fx-background-color: #4CAF50;" +
                        "-fx-text-fill: white;" +
                        "-fx-font-weight: bold;"
        );

        Label cardLabel =
                new Label("Создание карты");

        TextField clientIdField =
                new TextField();
        clientIdField.setPromptText("ID клиента");

        TextField cardNumberField =
                new TextField();
        cardNumberField.setPromptText("Номер карты");

        Button createCardButton =
                new Button("Создать карту");

        createCardButton.setStyle(
                "-fx-background-color: #2196F3;" +
                        "-fx-text-fill: white;" +
                        "-fx-font-weight: bold;"
        );

        Label resultLabel = new Label();

        TextArea clientsArea = new TextArea();
        clientsArea.setEditable(false);

        TextArea cardsArea = new TextArea();
        cardsArea.setEditable(false);

        createClientButton.setOnAction(event -> {

            try {

                if (nameField.getText().isBlank()
                        || emailField.getText().isBlank()) {

                    resultLabel.setText(
                            "Заполните все поля клиента"
                    );

                    return;
                }

                Client client = new Client(
                        nextClientId++,
                        nameField.getText(),
                        emailField.getText(),
                        LocalDate.parse(
                                birthDateField.getText()
                        )
                );

                clientRepository.addClient(client);

                updateClientsArea(clientsArea);

                resultLabel.setText(
                        "Клиент успешно создан"
                );

                nameField.clear();
                emailField.clear();

            } catch (Exception e) {

                resultLabel.setText(
                        e.getMessage()
                );
            }
        });

        createCardButton.setOnAction(event -> {

            try {

                Long clientId =
                        Long.parseLong(
                                clientIdField.getText()
                        );

                Client selectedClient = null;

                for (Client client :
                        clientRepository.getAllClients()) {

                    if (client.getId().equals(clientId)) {

                        selectedClient = client;
                        break;
                    }
                }

                if (selectedClient == null) {

                    resultLabel.setText(
                            "Клиент не найден"
                    );

                    return;
                }

                Card card = new Card(
                        nextCardId++,
                        cardNumberField.getText(),
                        LocalDate.now(),
                        LocalDate.now().plusYears(3),
                        selectedClient
                );

                cardRepository.addCard(card);

                updateCardsArea(cardsArea);

                resultLabel.setText(
                        "Карта успешно создана"
                );

                clientIdField.clear();
                cardNumberField.clear();

            } catch (Exception e) {

                resultLabel.setText(
                        "Ошибка создания карты"
                );
            }
        });

        VBox leftPanel = new VBox(15);

        leftPanel.setPadding(new Insets(20));

        leftPanel.getChildren().addAll(
                clientLabel,
                nameField,
                birthDateField,
                emailField,
                createClientButton,

                new Separator(),

                cardLabel,
                clientIdField,
                cardNumberField,
                createCardButton,

                resultLabel
        );

        leftPanel.setStyle(
                "-fx-background-color: white;" +
                        "-fx-background-radius: 15;" +
                        "-fx-border-radius: 15;" +
                        "-fx-border-color: lightgray;"
        );

        VBox rightPanel = new VBox(10);

        rightPanel.setPadding(new Insets(20));

        Label clientsLabel =
                new Label("Клиенты");

        clientsLabel.setStyle(
                "-fx-font-size: 16px;" +
                        "-fx-font-weight: bold;"
        );

        Label cardsLabel =
                new Label("Карты");

        cardsLabel.setStyle(
                "-fx-font-size: 16px;" +
                        "-fx-font-weight: bold;"
        );

        clientsArea.setPrefHeight(250);
        cardsArea.setPrefHeight(250);

        rightPanel.getChildren().addAll(
                clientsLabel,
                clientsArea,
                cardsLabel,
                cardsArea
        );

        HBox content = new HBox(20);

        HBox.setHgrow(rightPanel, Priority.ALWAYS);

        content.getChildren().addAll(
                leftPanel,
                rightPanel
        );

        VBox root = new VBox(20);

        root.setPadding(new Insets(20));

        root.setStyle(
                "-fx-background-color: #f4f6f9;"
        );

        root.getChildren().addAll(
                titleLabel,
                content
        );

        Scene scene =
                new Scene(root, 1000, 650);

        stage.setTitle(
                "Card Notification System"
        );

        stage.setScene(scene);
        stage.show();
    }

    private void updateClientsArea(
            TextArea clientsArea) {

        StringBuilder builder =
                new StringBuilder();

        for (Client client :
                clientRepository.getAllClients()) {

            builder.append(client.getId())
                    .append(" | ")
                    .append(client.getFullName())
                    .append(" | ")
                    .append(client.getEmail())
                    .append("\n");
        }

        clientsArea.setText(
                builder.toString()
        );
    }

    private void updateCardsArea(
            TextArea cardsArea) {

        StringBuilder builder =
                new StringBuilder();

        for (Card card :
                cardRepository.getAllCards()) {

            builder.append(card.getId())
                    .append(" | ")
                    .append(card.getCardNumber())
                    .append(" | ")
                    .append(card.getClient()
                            .getFullName())
                    .append("\n");
        }

        cardsArea.setText(
                builder.toString()
        );
    }

    public static void main(String[] args) {
        launch();
    }
}