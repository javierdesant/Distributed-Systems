package com.javierdesant.rmi;

import java.rmi.Naming;
import java.util.Date;

public class DateClient {
    public static void main(String[] args) throws Exception {
        if (args.length != 1)
            throw new IllegalArgumentException("Syntax: com.javierdesant.rmi.DateClient <hostname>");

        try {
            DateServer dateServer = (DateServer) Naming.lookup
                    ("rmi://" + args[0] + "/myObject");
            Date when = dateServer.getDate();
            System.out.println("Date: " + when);

        } catch (Exception e) {
            System.out.println("com.javierdesant.rmi.DateClient: " + e.getMessage());
            e.printStackTrace();
        }

    }
}
