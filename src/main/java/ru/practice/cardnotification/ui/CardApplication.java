package ru.practice.cardnotification.ui;

import javafx.application.Application;
import javafx.beans.property.SimpleStringProperty;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import ru.practice.cardnotification.card.Card;
import ru.practice.cardnotification.client.Client;
import ru.practice.cardnotification.repository.CardRepository;
import ru.practice.cardnotification.repository.ClientRepository;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import ru.practice.cardnotification.service.NotificationService;
import ru.practice.cardnotification.thread.NotificationThread;

public class CardApplication extends Application {

    private final ClientRepository clientRepository =
            new ClientRepository();

    private final CardRepository cardRepository =
            new CardRepository();

    private Long nextClientId = 1L;
    private Long nextCardId = 1L;
    private TableView<Card> cardsTable;

    @Override
    public void start(Stage stage) {

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("dd.MM.yyyy");

        NotificationService notificationService =
                new NotificationService(cardRepository);

        NotificationThread notificationThread =
                new NotificationThread(
                        notificationService,
                        cardRepository
                );

        notificationThread.setDaemon(true);
        notificationThread.start();

        Label titleLabel =
                new Label("Система уведомлений банковских карт");

        titleLabel.setStyle(
                "-fx-font-size: 22px;" +
                        "-fx-font-weight: bold;"
        );

        Label clientLabel =
                new Label("Создание клиента");

        TextField nameField = new TextField();
        nameField.setPromptText("ФИО клиента");

        TextField birthDateField = new TextField();
        birthDateField.setPromptText(
                "Дата рождения (ДД.ММ.ГГГГ)"
        );

        TextField emailField = new TextField();
        emailField.setPromptText("Email клиента");

        Button createClientButton =
                new Button("Создать клиента");

        Label cardLabel =
                new Label("Создание карты");

        Label deactivateLabel =
                new Label("Аннулирование карты");

        TextField deactivateCardIdField =
                new TextField();

        deactivateCardIdField.setPromptText(
                "ID карты"
        );

        Button deactivateCardButton =
                new Button("Аннулировать карту");

        deactivateCardButton.setStyle(
                "-fx-background-color: #e53935;" +
                        "-fx-text-fill: white;" +
                        "-fx-font-weight: bold;"
        );

        TextField clientIdField =
                new TextField();

        clientIdField.setPromptText(
                "ID клиента"
        );

        TextField cardNumberField =
                new TextField();

        cardNumberField.setPromptText(
                "Номер карты"
        );

        TextField expirationDateField =
                new TextField();

        expirationDateField.setPromptText(
                "Дата окончания (ДД.ММ.ГГГГ)"
        );

        Button createCardButton =
                new Button("Создать карту");

        createCardButton.setStyle(
                "-fx-background-color: #2196F3;" +
                        "-fx-text-fill: white;" +
                        "-fx-font-weight: bold;"
        );

        Label resultLabel = new Label();

        TableView<Client> clientsTable =
                new TableView<>();

        TableColumn<Client, Long> clientIdColumn =
                new TableColumn<>("ID");

        clientIdColumn.setCellValueFactory(
                new PropertyValueFactory<>("id")
        );

        TableColumn<Client, String> clientNameColumn =
                new TableColumn<>("ФИО");

        clientNameColumn.setCellValueFactory(
                new PropertyValueFactory<>("fullName")
        );

        TableColumn<Client, String> clientEmailColumn =
                new TableColumn<>("Email");

        clientEmailColumn.setCellValueFactory(
                new PropertyValueFactory<>("email")
        );

        TableColumn<Client, LocalDate> birthDateColumn =
                new TableColumn<>("Дата рождения");

        birthDateColumn.setCellValueFactory(
                new PropertyValueFactory<>("birthDate")
        );

        clientsTable.getColumns().addAll(
                clientIdColumn,
                clientNameColumn,
                clientEmailColumn,
                birthDateColumn
        );

        cardsTable =
                new TableView<>();

        TableColumn<Card, Long> cardIdColumn =
                new TableColumn<>("ID");

        cardIdColumn.setCellValueFactory(
                new PropertyValueFactory<>("id")
        );

        TableColumn<Card, String> cardNumberColumn =
                new TableColumn<>("Номер карты");

        cardNumberColumn.setCellValueFactory(
                new PropertyValueFactory<>("cardNumber")
        );

        TableColumn<Card, LocalDate> issueDateColumn =
                new TableColumn<>("Дата выдачи");

        issueDateColumn.setCellValueFactory(
                new PropertyValueFactory<>("issueDate")
        );

        TableColumn<Card, LocalDate> expirationDateColumn =
                new TableColumn<>("Срок действия");

        expirationDateColumn.setCellValueFactory(
                new PropertyValueFactory<>("expirationDate")
        );

        TableColumn<Card, String> statusColumn =
                new TableColumn<>("Статус");

        statusColumn.setCellValueFactory(data ->
                new SimpleStringProperty(
                        data.getValue().isActive()
                                ? "Активна"
                                : "Аннулирована"
                )
        );

        TableColumn<Card, String> expiredColumn =
                new TableColumn<>("Просрочена");

        expiredColumn.setCellValueFactory(data ->
                new SimpleStringProperty(
                        data.getValue().isExpired()
                                ? "Да"
                                : "Нет"
                )
        );

        cardsTable.getColumns().addAll(
                cardIdColumn,
                cardNumberColumn,
                issueDateColumn,
                expirationDateColumn,
                statusColumn,
                expiredColumn
        );

        createClientButton.setOnAction(event -> {

            try {

                if (nameField.getText().isBlank()
                        || emailField.getText().isBlank()
                        || birthDateField.getText().isBlank()) {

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
                                birthDateField.getText(),
                                formatter
                        )
                );

                clientRepository.addClient(client);

                refreshClientsTable(clientsTable);

                resultLabel.setText(
                        "Клиент успешно создан"
                );

                nameField.clear();
                emailField.clear();
                birthDateField.clear();

            } catch (Exception e) {

                if (e.getMessage() != null
                        && e.getMessage().startsWith("CLIENT_EXISTS:")) {

                    String clientId =
                            e.getMessage()
                                    .replace("CLIENT_EXISTS:", "");

                    resultLabel.setText(
                            "Клиент уже существует. ID: " + clientId
                    );

                } else {

                    resultLabel.setText(
                            "Неверный формат даты. Используйте ДД.ММ.ГГГГ"
                    );
                }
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
                        LocalDate.parse(
                                expirationDateField.getText(),
                                formatter
                        ),
                        selectedClient
                );

                cardRepository.addCard(card);

                refreshCardsTable(cardsTable);

                resultLabel.setText(
                        "Карта успешно создана"
                );

                clientIdField.clear();
                cardNumberField.clear();
                expirationDateField.clear();

            } catch (Exception e) {

                resultLabel.setText(
                        "Ошибка создания карты"
                );
            }
        });

        deactivateCardButton.setOnAction(event -> {

            try {

                Long cardId =
                        Long.parseLong(
                                deactivateCardIdField.getText()
                        );

                cardRepository.deactivateCard(
                        cardId
                );

                refreshCardsTable(cardsTable);

                resultLabel.setText(
                        "Карта успешно аннулирована"
                );

                deactivateCardIdField.clear();

            } catch (Exception e) {

                resultLabel.setText(
                        "Карта не найдена"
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
                expirationDateField,
                createCardButton,

                new Separator(),

                deactivateLabel,
                deactivateCardIdField,
                deactivateCardButton,

                resultLabel
        );

        VBox rightPanel = new VBox(15);

        rightPanel.setPadding(new Insets(20));

        Label clientsLabel =
                new Label("Клиенты");

        Label cardsLabel =
                new Label("Карты");

        clientsTable.setPrefHeight(250);
        cardsTable.setPrefHeight(250);

        rightPanel.getChildren().addAll(
                clientsLabel,
                clientsTable,
                cardsLabel,
                cardsTable
        );

        HBox content = new HBox(20);

        HBox.setHgrow(
                rightPanel,
                Priority.ALWAYS
        );

        content.getChildren().addAll(
                leftPanel,
                rightPanel
        );

        VBox root = new VBox(20);

        root.setPadding(new Insets(20));

        root.getChildren().addAll(
                titleLabel,
                content
        );

        Scene scene =
                new Scene(root, 1200, 700);

        stage.setTitle(
                "Система уведомлений банковских карт"
        );

        stage.setScene(scene);
        stage.show();
    }

    private void refreshClientsTable(
            TableView<Client> table) {

        table.getItems().setAll(
                clientRepository.getAllClients()
        );
    }

    private void refreshCardsTable(
            TableView<Card> table) {

        table.getItems().setAll(
                cardRepository.getAllCards()
        );
    }

    public static void main(String[] args) {
        launch();
    }
}