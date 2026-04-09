package com.example.creditcard;

import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.util.ArrayList;

public class CreditCardViewController
{
    @javafx.fxml.FXML
    private ComboBox<String> getwaynameComboBox;
    @javafx.fxml.FXML
    private TextField searchmincreditlimitTextField;
    @javafx.fxml.FXML
    private DatePicker ExpairydateDatePicker;
    @javafx.fxml.FXML
    private TextField creditlimitTextField;
    @javafx.fxml.FXML
    private ComboBox<String> cardtypeComboBox;
    @javafx.fxml.FXML
    private TextField holdernameTextField;
    @javafx.fxml.FXML
    private TextField cardnoTextField;
    @javafx.fxml.FXML
    private ComboBox<String> searchgatewaynameComboBox;
    @javafx.fxml.FXML
    private TableView<CreditCard> creditcardTableView;
    @javafx.fxml.FXML
    private TableColumn<CreditCard,String > getwayNameTableColumn;
    @javafx.fxml.FXML
    private TableColumn<CreditCard,Integer> creditLimitTableColumn;
    @javafx.fxml.FXML
    private TableColumn<CreditCard,String> cardNoTableColumn;
    @javafx.fxml.FXML
    private TableColumn<CreditCard, String > holderNameTableColumn;
    private ArrayList<CreditCard> cardList = new ArrayList<>();
    @javafx.fxml.FXML
    private Label OutputLabel;

    @javafx.fxml.FXML
    public void initialize() {
        cardtypeComboBox.getItems().addAll("silver","gold","platinum","titanium");
        getwaynameComboBox.getItems().addAll("Visa","MasterCard");
        searchgatewaynameComboBox.getItems().addAll("Visa","MasterCard");

        cardNoTableColumn.setCellValueFactory(new PropertyValueFactory<>("cardNo"));
        holderNameTableColumn.setCellValueFactory(new PropertyValueFactory<>("holderName"));
        getwayNameTableColumn.setCellValueFactory(new PropertyValueFactory<>("gatewayName"));
        creditLimitTableColumn.setCellValueFactory(new PropertyValueFactory<>("creditLimit"));

    }

    @javafx.fxml.FXML
    public void showaveragecreditloadtableviewOnClick(ActionEvent actionEvent) {

    }





    @javafx.fxml.FXML
    public void searchandloadOnClick(ActionEvent actionEvent) {
        creditcardTableView.getItems().clear();
        for (CreditCard cc : cardList) {
            if (searchgatewaynameComboBox.getValue().equals(cc.getGatewayName()) &&
                    Integer.parseInt(searchmincreditlimitTextField.getText()) == cc.getCreditLimit()) {
                creditcardTableView.getItems().add(cc);

            }
        }
    }




    @javafx.fxml.FXML
    public void validandaddArrayOnClick(ActionEvent actionEvent) {
        /*
        this.cardNo = cardNo;
        this.holderName = holderName;
        this.gatewayName = gatewayName;
        this.cardType = cardType;
        this.dateOfExpiry = dateOfExpiry;
        this.creditLimit = creditLimit;
        */
        if (cardnoTextField.getLength() != 16) {
            errorAlert("Card No must be exactly 16 digits.");
            return;
        }

        if (
                (getwaynameComboBox.getValue().equals("Visa")
                        && !cardnoTextField.getText().startsWith("4"))
                        ||
                        (getwaynameComboBox.getValue().equals("MasterCard")
                                && !cardnoTextField.getText().startsWith("5"))
        ) {
            errorAlert("Invalid card number for selected gateway.");
            return;
        }

        CreditCard cc = new CreditCard(
                cardnoTextField.getText(),
                holdernameTextField.getText(),
                getwaynameComboBox.getValue(),
                cardtypeComboBox.getValue(),
                ExpairydateDatePicker.getValue(),
                Integer.parseInt(creditlimitTextField.getText()));

        cardList.add(cc);
    }

    public void errorAlert(String s){
        Alert a = new Alert(Alert.AlertType.ERROR);
        a.setContentText(s);
        a.showAndWait();
    }
}