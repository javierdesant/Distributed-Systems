package com.javierdesant.sheet4;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.net.SocketException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class ConstructionClient {
    static final int PORT = 6789;
    static final int BUILDING_AMOUNT = 2;
    private static final Scanner sc = new Scanner(System.in);
    private static final List<BuildingProxy> proxies = new ArrayList<>();

    private static void printHelp() {
        System.out.println("Usage: java ConstructionClient <building number> <method(param1,param2)>...");
    }

    public static void main(String[] args) {
        System.out.println("Starting...\n");
        String input;
        boolean setup;

        do {
            System.out.print("servername ? ");
            String servername = sc.nextLine()
                    .trim()
                    .toLowerCase();
            setup = setupProxy(servername);
        } while (!setup);

        System.out.println("\nReady!\n");

        do {
            System.out.print(" ? ");
            input = sc.nextLine()
                    .trim()
                    .toLowerCase();
            System.out.println();

            String[] parts = input.split(" ");

            switch (input) {
                case "help":
                    printHelp();
                    break;
                case "":
                case "exit":
                    break;
                default:
                    execute(parts);
            }

        } while (!input.equals("exit"));

        sc.close();
    }

    private static boolean setupProxy(String servername) {
        proxies.clear();
        try {
            for (int i = 1; i <= BUILDING_AMOUNT; i++) {
                proxies.add(new BuildingProxy(servername, PORT, i));
            }
        } catch (Exception ex) {
            System.err.println(" " + ex.getMessage());
            return false;
        }
        return true;
    }

    private static void execute(String[] args) {
        if (args.length < 3) {
            System.err.println(" Wrong number of arguments");
            printHelp();
        } else {
            try {
                int buildingNumber = Integer.parseInt(args[0]);
                BuildingProxy proxy;
                if (buildingNumber < 1 || buildingNumber > BUILDING_AMOUNT) {
                    throw new IndexOutOfBoundsException();
                } else {
                    proxy = proxies.get(buildingNumber - 1);
                }
                Method[] methods = Method.parse(Arrays.copyOfRange(args, 1, args.length - 1));

                for (Method method : methods) {
                    try {
                        callMethod(proxy, method);
                    } catch (IllegalArgumentException ex) {
                        System.err.println(" " + ex.getMessage());
                    }
                }
            } catch (NumberFormatException ex) {
                System.err.println(" " + args[0] + " is not a valid number");
                printHelp();
            } catch (IndexOutOfBoundsException ex) {
                System.err.println(" Building number out of range");
                printHelp();
            } catch (SocketException ex) {
                System.err.println(" Socket: " + ex.getMessage());
            } catch (IOException ex) {
                System.err.println(" IO: " + ex.getMessage());
            }
        }
    }

    private static void callMethod(IBuilding building, Method method) throws IOException, IllegalArgumentException {
        Class<?>[] parameterTypes = new Class[method.arguments().size()];
        Arrays.fill(parameterTypes, String.class);

        try {
            building.getClass()
                    .getMethod(method.name(), parameterTypes)
                    .invoke(building, method.arguments());
        } catch (NoSuchMethodException ex) {
            System.err.println(" Method " + method + " not found");
        } catch (InvocationTargetException | IllegalAccessException ex) {
            System.err.println(" Method" + method + " failed: " + ex.getMessage());
        }
    }

}
