import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class ClientApp extends Application {

    private Stage primaryStage;
    private Client client;

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) {
        this.primaryStage = stage;
        showConnectionScene();
    }

    private void showConnectionScene() {
        TextField ipField = new TextField("127.0.0.1");
        TextField portField = new TextField("12345");
        Button connectBtn = new Button("Connect");

        VBox root = new VBox(10,
                new Label("Server IP:"), ipField,
                new Label("Port:"), portField,
                connectBtn);
        root.setPadding(new javafx.geometry.Insets(20));

        connectBtn.setOnAction(e -> {
            String ip = ipField.getText();
            int port = Integer.parseInt(portField.getText());
            client = new Client(ip, port, this);
            client.connect();
        });

        primaryStage.setScene(new Scene(root, 300, 200));
        primaryStage.setTitle("Client Connect");
        primaryStage.show();
    }

    public void showChatScene() {
        TextArea messageArea = new TextArea();
        messageArea.setEditable(false);
        TextField inputField = new TextField();
        Button sendBtn = new Button("Send");

        sendBtn.setOnAction(e -> {
            String msg = inputField.getText();
            if (!msg.isEmpty()) {
                client.sendMessage(msg);
                inputField.clear();
            }
        });

        VBox root = new VBox(10, messageArea, new HBox(5, inputField, sendBtn));
        root.setPadding(new javafx.geometry.Insets(20));

        client.setMessageReceiver(message -> {
            javafx.application.Platform.runLater(() -> {
                messageArea.appendText(message + "\n");
            });
        });

        primaryStage.setScene(new Scene(root, 400, 300));
        primaryStage.setTitle("Chat Client");
        primaryStage.show();
    }
}
