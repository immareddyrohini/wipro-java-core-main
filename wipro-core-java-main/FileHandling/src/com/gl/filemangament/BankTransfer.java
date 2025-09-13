package com.gl.filemangament;


import java.io.Serializable;

public class BankTransfer implements Serializable {

    String fromName;
    String toName;
    String TransferAccount;
    transient String password; // Example of a transient field

    public BankTransfer(String fromName, String toName, String transferAccount, String password) {
        this.fromName = fromName;
        this.toName = toName;
        TransferAccount = transferAccount;
    }

}
