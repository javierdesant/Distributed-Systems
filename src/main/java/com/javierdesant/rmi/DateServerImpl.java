package com.javierdesant.rmi;

import java.rmi.Naming;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.Date;

public class DateServerImpl extends UnicastRemoteObject implements DateServer {
    public DateServerImpl() throws RemoteException {
    }

    public static void main(String[] args) {

        try {
            DateServerImpl dateServer = new DateServerImpl();
            Naming.rebind("myObject", dateServer);
            System.out.println("The server is up");

        } catch (Exception e) {
            System.out.println("com.javierdesant.rmi.DateServerImpl: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public Date getDate() throws RemoteException {
        System.out.println("Invocation of getDate()");
        return new Date();
    }
}
