/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tut1restudy;

/**
 *
 * @author shenandim
 */

import java.util.logging.Logger;
import java.util.logging.Level;

public class BankServer {
    
    // setup a logger, sercuring the class using logger
    private static final Logger LOGGER = Logger.getLogger(BankServer.class.getName());
    
    public void process(Transaction t) {
        //Log something that we recive like as an information
        LOGGER.info("Server: Receiving request for "+ t.getAccountID());
        
        try {
            // check if the amount is valid
            if (t.getAmount() < 0){ // if not throw an error
                throw new InvalidTransactionException("Cannot deposite nevative amount: "+ t.getAmount());
            }
            // if it didn't get to the if block that means the amount entered was valid
            System.out.println("PROCESSING: Successfully deposited $" + t.getAccountID());
            
        }catch (InvalidTransactionException e){
            // catch if an error throws in
            // Log it as server
            LOGGER.log(Level.SEVERE, "Transaction Failed!", e);  // we use LOGGER.log(..., e) for ensure that- 
                                                                 // -we get an error strack trace saved in logs
        }
    }
}
