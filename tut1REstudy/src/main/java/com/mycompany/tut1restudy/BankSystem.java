/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tut1restudy;

/**
 *
 * @author shenandim
 */
public class BankSystem {
    public static void main(String[] args){
        BankServer server = new BankServer();
        BankClient client = new BankClient();
        
        // when this works fine
        client.sendFunds(server, "Account-A", 100.0);
        
        System.out.println("\n---Strating Test 2 ---");
        
        // when an invalid amount was entered
        client.sendFunds(server, "Account-B", -50.00);
    }
}
