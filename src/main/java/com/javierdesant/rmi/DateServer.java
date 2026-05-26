package com.javierdesant.rmi;

import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.Date;

public interface DateServer extends Remote {
    Date getDate() throws RemoteException;
}
