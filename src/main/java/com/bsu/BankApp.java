package com.bsu;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class BankApp extends Application {

    private BankAccount account =
            new BankAccount("123456789", "Mark Bunyi", 1500);

    @Override
    public void start(Stage stage) {

        Label info = new Label(account.displayAccountInfo());

        Label status = new Label();

        TextField depositField = new TextField();
        depositField.setPromptText("Deposit Amount");

        Button depositButton = new Button("Deposit");

        TextField withdrawField = new TextField();
        withdrawField.setPromptText("Withdraw Amount");

        Button withdrawButton = new Button("Withdraw");

        depositButton.setOnAction(e -> {

            try {

                double amount = Double.parseDouble(depositField.getText());

                if(account.deposit(amount)){

                    status.setText("Deposit Successful!");

                }else{

                    status.setText("Invalid Deposit Amount!");
                }

                info.setText(account.displayAccountInfo());

                depositField.clear();

            }catch(Exception ex){

                status.setText("Numbers Only!");
            }

        });

        withdrawButton.setOnAction(e -> {

            try{

                double amount = Double.parseDouble(withdrawField.getText());

                if(account.withdraw(amount)){

                    status.setText("Withdrawal Successful!");

                }else{

                    status.setText("Insufficient Balance!");

                }

                info.setText(account.displayAccountInfo());

                withdrawField.clear();

            }catch(Exception ex){

                status.setText("Numbers Only!");
            }

        });

        VBox root = new VBox(15);

        root.setPadding(new Insets(20));

        root.setAlignment(Pos.CENTER);

        root.getChildren().addAll(

                info,

                depositField,
                depositButton,

                withdrawField,
                withdrawButton,

                status

        );

        Scene scene = new Scene(root,420,380);

        scene.getStylesheets().add(getClass().getResource("/style.css").toExternalForm());

        stage.setScene(scene);

        stage.setTitle("Java Event-Driven Programming");

        stage.show();

    }

    public static void main(String[] args) {

        launch(args);

    }
}