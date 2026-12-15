package controller;

import javafx.event.ActionEvent;
import javafx.scene.control.TextField;
import model.Customer;

public class CustomerController {

    public TextField txtuserID;
    public TextField txtusername;
    public TextField txtsalary;
    public TextField txtemail;
    public TextField txtaddress;
    public TextField txtpostalCode;

    public void btnSubmitOnAction(ActionEvent actionEvent) {
        int id = Integer.parseInt(txtuserID.getText());
        String userName = txtusername.getText();
        double salary = Double.parseDouble(txtsalary.getText());
        String email = txtemail.getText();
        String address = txtaddress.getText();
        String postalCode = txtpostalCode.getText();

        Customer customer = new Customer(id, userName, salary, email, address, postalCode);
        System.out.println("Customer Object Created : "+customer);
    }
}
