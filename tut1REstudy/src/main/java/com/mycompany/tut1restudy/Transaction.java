/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tut1restudy;

/**
 *
 * @author shenandim
 */
public class Transaction {
    
    private String accountID;
    private double amount;
    
    // Create  a constructor
    // this constructor ensures that everytransaction must contain an account id and amount
    public Transaction(String accountID, double amount){
        this.accountID = accountID;
        this.amount= amount;
    }
    
    // Construct getters that will allow other class to get a peak at the values
    
    public String getAccountID(){
        return accountID;
    }
    
    public double getAmount(){
        return amount;
    }
}
