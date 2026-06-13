package ru.practice.cardnotification.ui;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import ru.practice.cardnotification.client.Client;
import ru.practice.cardnotification.repository.ClientRepository;

public class CardApplication extends Application {

    private final ClientRepository clientRepository =
            new ClientRepository();

    private Long nextClientId = 1L;

    @Override
    public void start(Stage stage) {

        Label nameLabel = new Label("Имя:");
        TextField nameField = new TextField();

        Label emailLabel = new Label("Email:");
        TextField emailField = new TextField();

        Button createButton = new Button("Создать клиента");

        Label resultLabel = new Label();

        Label clientsLabel =
                new Label("Созданные клиенты:");

        TextArea clientsArea = new TextArea();
        clientsArea.setEditable(false);

        createButton.setOnAction(event -> {

            try {

                if (nameField.getText().isBlank()
                        || emailField.getText().isBlank()) {

                    resultLabel.setText(
                            "Заполните все поля"
                    );

                    return;
                }

                Client client = new Client(
                        nextClientId++,
                        nameField.getText(),
                        emailField.getText()
                );

                clientRepository.addClient(client);

                resultLabel.setText(
                        "Клиент успешно создан"
                );

                StringBuilder builder =
                        new StringBuilder();

                for (Client currentClient :
                        clientRepository.getAllClients()) {

                    builder.append(
                                    currentClient.getId()
                            )
                            .append(" | ")
                            .append(
                                    currentClient.getFullName()
                            )
                            .append(" | ")
                            .append(
                                    currentClient.getEmail()
                            )
                            .append("\n");
                }

                clientsArea.setText(
                        builder.toString()
                );

                nameField.clear();
                emailField.clear();

            } catch (Exception e) {

                resultLabel.setText(
                        e.getMessage()
                );
            }
        });

        VBox root = new VBox(10);
        root.getChildren().addAll(
                nameLabel,
                nameField,
                emailLabel,
                emailField,
                createButton,
                resultLabel,
                clientsLabel,
                clientsArea
        );

        Scene scene = new Scene(root, 500, 450);

        stage.setTitle("Card Notification System");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}