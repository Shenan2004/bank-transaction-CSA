/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tut1restudy;

/**
 *
 * @author shenandim
 */
// Act as an sender class
// Create the data and passes it to the server
public class BankClient {

    public void sendFunds(BankServer server, String accountID, double amount) {

        System.out.println("CLIENT: Sending $" + amount + " to " + accountID);

        // Create a data packet
        Transaction t = new Transaction(accountID, amount);

        // Hand it over to the server
        server.process(t);
    }
}
