package com.example.coingame;

import javafx.application.Platform;
import javafx.concurrent.Task;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Region;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import java.io.File;
import java.util.Scanner;

public class GUIController {


    @FXML
    private GridPane gridPane;
    public static int[][] DPT=new int[100][100];
    static int coinsNum=0;
    public static Coin[] coinsArr = new Coin[100];
    @FXML
    private Button fileUpload;
    @FXML
    private Button manual;
    @FXML
    private TextField numOfCoins;
    @FXML
    private TextField coinValue;
    @FXML
    private HBox coins;
    @FXML
    private Button bestResult;
    @FXML
    private Button showDPTable;
    @FXML
    private Label resultLabel;
    @FXML
    private Label resLabel;
    @FXML
    private Label resultt;

    @FXML
    private Button back;

    @FXML
    private ProgressBar progressBar = new ProgressBar(0);
    public void backToMain(ActionEvent e){
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("GUI.fxml"));
            Parent root = loader.load();

            // Get the current stage (window)
            Stage stage = (Stage) ((javafx.scene.Node) e.getSource()).getScene().getWindow();

            // Set the new scene
            stage.setScene(new Scene(root));
            stage.show();
        }catch (Exception ex){
            ex.printStackTrace();
        }
    }
    public void backToManual(ActionEvent e){
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("GUI.fxml"));
            Parent root = loader.load();

            // Get the current stage (window)
            Stage stage = (Stage) ((javafx.scene.Node) e.getSource()).getScene().getWindow();

            // Set the new scene
            stage.setScene(new Scene(root));
            stage.show();
        }catch (Exception ex){
            ex.printStackTrace();
        }
    }
    public void backEnterMouse(MouseEvent e){
        System.out.println("Feras");
        back.setStyle("-fx-font-family: impact; -fx-border-color: yellow; -fx-font-size:24px;-fx-background-color: black; -fx-text-fill: yellow");
    }
    public void backExitMouse(MouseEvent e){
        back.setStyle("-fx-font-family: impact; -fx-border-color: black; -fx-font-size:24px;-fx-background-color: yellow; -fx-color: black; -fx-text-fill:#000000");
    }
    public void manual(ActionEvent e){
        coinsArr = new Coin[100];
        coinsNum = 0;
        for(int i=0;i<100;++i){
            for(int j=0;j<100;++j){
                DPT[i][j] = -1;
            }
        }
        try {
            System.out.println("manual");
            FXMLLoader loader = new FXMLLoader(getClass().getResource("manual.fxml"));
            Parent root = loader.load();

            // Get the current stage (window)
            Stage stage = (Stage) ((javafx.scene.Node) e.getSource()).getScene().getWindow();

            // Set the new scene
            stage.setScene(new Scene(root));
            stage.show();
        } catch(Exception ex) {
            ex.printStackTrace();
        }
    }

    public void showDPTable(ActionEvent e){
        try {
            System.out.println("manual");
            FXMLLoader loader = new FXMLLoader(getClass().getResource("DP.fxml"));
            Parent root = loader.load();

            // Get the current stage (window)
            Stage stage = (Stage) ((javafx.scene.Node) e.getSource()).getScene().getWindow();

            // Set the new scene
            stage.setScene(new Scene(root));
            stage.show();
        } catch(Exception ex) {
            ex.printStackTrace();
        }
    }
    public void manualEnterMouse(MouseEvent e){
        System.out.println("Feras");
        manual.setStyle("-fx-font-family: impact; -fx-border-color: yellow; -fx-font-size:24px;-fx-background-color: black; -fx-text-fill: yellow");
    }
    public void manualExitMouse(MouseEvent e){
        manual.setStyle("-fx-font-family: impact; -fx-border-color: black; -fx-font-size:24px;-fx-background-color: yellow; -fx-color: black; -fx-text-fill:#000000");
    }

    public void fileUpload(ActionEvent e){
        for(int i=0;i<100;++i){
            for(int j=0;j<100;++j){
                DPT[i][j] = -1;
            }
        }
        FileChooser fc = new FileChooser();
        FileChooser.ExtensionFilter txtFilter = new FileChooser.ExtensionFilter("Text Files (*.txt)", "*.txt");
        fc.getExtensionFilters().add(txtFilter);

        File selectedFile = fc.showOpenDialog((Stage) ((javafx.scene.Node) e.getSource()).getScene().getWindow());
        coinsArr = new Coin[100];
        coinsNum = 0;
        for(int i=0;i<100;++i){
            coinsArr[i] = new Coin(0);
        }
        try {
            Scanner s = new Scanner(selectedFile);
            int i = 0;
            String values = s.nextLine();
            System.out.println(values);
            String[] array = values.split(",");
            for (int j = 0; j < array.length; ++j) {
                array[j] = array[j].trim();
                coinsArr[j].setValue(Integer.parseInt(array[j]));
                System.out.print(coinsArr[j].getValue() + "-");
                ++coinsNum;
                System.out.println(coinsNum);
            }
            if (coinsNum % 2 != 0) {
                showAlert("Invalid Input", "The coins quantity in the file is not even.");
            } else {
                System.out.println(coinsArr[coinsNum - 1].getValue());
                System.out.println("manual");
                FXMLLoader loader = new FXMLLoader(getClass().getResource("fileUpload.fxml"));
                Parent root = loader.load();

                // Get the current stage (window)
                Stage stage = (Stage) ((javafx.scene.Node) e.getSource()).getScene().getWindow();

                // Set the new scene
                stage.setScene(new Scene(root));
                stage.show();
            }
        }catch(Exception ex){
            ex.printStackTrace();
        }
    }

    public void fileEnterMouse(MouseEvent e){
        fileUpload.setStyle("-fx-font-family: impact; -fx-border-color: yellow; -fx-font-size:24px;-fx-background-color: black; -fx-text-fill: yellow");

    }
    public void fileExitMouse(MouseEvent e){
        fileUpload.setStyle("-fx-font-family: impact; -fx-border-color: black; -fx-font-size:24px;-fx-background-color: yellow; -fx-color: black; -fx-text-fill:#000000");
    }

    public void addToCoins(ActionEvent e) {
        // Create a new label using the text from coinValue
        String input = coinValue.getText();
        if (input.matches("-?\\d+")&&Integer.parseInt(input)>0) {  // Regular expression to check for integer input
            System.out.println("Valid integer: " + input);  // Proceed if valid integer

        Label num = new Label(coinValue.getText());
        coinsArr[coinsNum] = new Coin(Integer.parseInt(coinValue.getText()));
        ++coinsNum;
        System.out.println(coinsNum);
        num.setStyle("-fx-font-size: 35px; -fx-background-color: gray; -fx-text-fill: yellow;");

        coinValue.setText("");

        // Set a fixed width for the HBox (example: 400px)
        coins.setPrefWidth(550);  // Set your desired fixed width
        coins.setSpacing(10);  // Adjust the space between the labels as needed

                // Add the label to the HBox
                coins.getChildren().add(num);

        } else {
            coinValue.setText("");
        // Handle the invalid input (e.g., show an alert)
        showAlert("Invalid Input", "Please enter a valid non-zero integer.");
    }
    }

    public void getResult(ActionEvent e){
        if(coinsNum%2==0 && coinsNum>0){
            int r = DP.find_best_result(0,coinsNum-1,coinsArr,DPT);
            resultLabel.setVisible(true);
            resLabel.setVisible(true);
            resLabel.setText(String.valueOf(r));
            showDPTable.setDisable(false);
        } else{
            showAlert("Invalid coin number","Coins number should be a non-zero even");
        }
    }

    public void resultEnterMouse(MouseEvent e){
        System.out.println("Feras");
        bestResult.setStyle("-fx-font-family: impact; -fx-border-color: yellow; -fx-font-size:24px;-fx-background-color: black; -fx-text-fill: yellow");
    }
    public void resultExitMouse(MouseEvent e){
        bestResult.setStyle("-fx-font-family: impact; -fx-border-color: black; -fx-font-size:24px;-fx-background-color: yellow; -fx-color: black; -fx-text-fill:#000000");
    }
    public void DPEnterMouse(MouseEvent e){
        System.out.println("Feras");
        showDPTable.setStyle("-fx-font-family: impact; -fx-border-color: yellow; -fx-font-size:24px;-fx-background-color: black; -fx-text-fill: yellow");
    }
    public void DPExitMouse(MouseEvent e){
        showDPTable.setStyle("-fx-font-family: impact; -fx-border-color: black; -fx-font-size:24px;-fx-background-color: yellow; -fx-color: black; -fx-text-fill:#000000");
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    public void initialize() {
        if (resultt != null) {
            System.out.println("feras" + coinsNum);
            System.out.println("FERAS" + coinsArr[2].getValue());
            int r = DP.find_best_result(0, coinsNum - 1, coinsArr, DPT);
            System.out.println(r);
            resultt.setText(String.valueOf(r));
        }

        if (gridPane != null) {
            int n = coinsNum;

            for (int i = 0; i <= n; ++i) {
                for (int j = 0; j <= n; ++j) {
                    Label cell = new Label();
                    if (i == 0 && j > 0) {
                        cell = new Label(String.valueOf(coinsArr[j - 1].getValue())); // First row
                    } else if (j == 0 && i > 0) {
                        cell = new Label(String.valueOf(coinsArr[i - 1].getValue())); // First column
                    } else if (i == 0 && j == 0) {
                        cell = new Label(""); // Top-left corner blank
                    }

                    // Style the cell
                    cell.setStyle("-fx-text-fill: black; -fx-font-size: 24px; -fx-padding: 10;");
                    cell.setAlignment(Pos.CENTER); // Center the text in the cell

                    // Add the label to the grid
                    gridPane.add(cell, j, i);
                }
            }

            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    Label cell;
                    if (i == j) {
                        cell = new Label(String.valueOf(coinsArr[i].getValue()));
                    } else if (DPT[i][j] == -1) {
                        cell = new Label("-");
                    } else {
                        cell = new Label(String.valueOf(DPT[i][j]));
                        System.out.print("DPT[" + i + "][" + j + "]: " + DPT[i][j] + "  ");
                    }

                    cell.prefWidthProperty().bind(gridPane.prefWidthProperty().divide(n));
                    cell.prefHeightProperty().bind(gridPane.prefHeightProperty().divide(n));
                    cell.setMinSize(90, 90);
                    cell.setStyle("-fx-text-fill: black; -fx-font-size: 24px; -fx-padding: 10;");
                    cell.setAlignment(Pos.CENTER);

                    // Add the label to the grid
                    gridPane.add(cell, j + 1, i + 1);
                }
            }
        }
    }



}
