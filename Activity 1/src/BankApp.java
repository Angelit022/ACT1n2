import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class BankApp extends Application {

    private BankAccount account =
            new BankAccount("123456789", "Mark Bunyi", 1500.0);

    @Override
    public void start(Stage stage) {

        Label infoLabel = new Label(account.displayAccountInfo());

        TextField depositField = new TextField();
        depositField.setPromptText("Enter deposit amount");

        Button depositButton = new Button("Deposit");

        TextField withdrawField = new TextField();
        withdrawField.setPromptText("Enter withdrawal amount");

        Button withdrawButton = new Button("Withdraw");

        depositButton.setOnAction(e -> {
            try {
                double amount = Double.parseDouble(depositField.getText());
                account.deposit(amount);
                infoLabel.setText(account.displayAccountInfo());
                depositField.clear();
            } catch (Exception ex) {
                infoLabel.setText("Invalid deposit amount.");
            }
        });

        withdrawButton.setOnAction(e -> {
            try {
                double amount = Double.parseDouble(withdrawField.getText());
                account.withdraw(amount);
                infoLabel.setText(account.displayAccountInfo());
                withdrawField.clear();
            } catch (Exception ex) {
                infoLabel.setText("Invalid withdrawal amount.");
            }
        });

        VBox root = new VBox(15);

        root.setAlignment(Pos.CENTER);

        root.getChildren().addAll(
                infoLabel,
                depositField,
                depositButton,
                withdrawField,
                withdrawButton
        );

        Scene scene = new Scene(root, 400, 350);

        scene.getStylesheets().add(
                getClass().getResource("style.css").toExternalForm()
        );

        stage.setTitle("Bank Account Manager");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}