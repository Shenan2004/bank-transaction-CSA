/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tut1restudy;

/**
 *
 * @author shenandim
 */

// making an excption our self for the exception part
// treat this class as an error class 

public class InvalidTransactionException extends Exception{
    public InvalidTransactionException (String message) {
        super(message);
    }
}
