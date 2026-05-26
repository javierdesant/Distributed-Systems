package com.javierdesant.sheet4;

import com.javierdesant.sheet3.Building;
import com.javierdesant.sheet3.Room;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.SocketException;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;

public class ConstructionServer extends UnicastRemoteObject implements IConstructionServer {
    static final int PORT = 6789;
    private static final List<Building> buildings = new LinkedList<>();

    protected ConstructionServer() throws RemoteException {
        super(PORT);
        buildings.add(new Building("Zeus"));
        buildings.add(new Building("Hera"));
    }

    public static void main(String[] args) {
        System.out.println(" > The Server is running");
        try {
            DatagramSocket aSocket = new DatagramSocket(6789);
            byte[] buffer = new byte[1000];
            while (true) {
                DatagramPacket request = new DatagramPacket(buffer, buffer.length);
                aSocket.receive(request);
                System.out.println(" Request: " + new String(request.getData(), 0, request.getLength()));

//                request.getData()[];


                DatagramPacket reply = new DatagramPacket(request.getData(),
                        request.getLength(), request.getAddress(), request.getPort());
                aSocket.send(reply);
            }
        } catch (SocketException e) {
            System.out.println(" Socket: " + e.getMessage());
        } catch (IOException e) {
            System.out.println(" IO: " + e.getMessage());
        }
    }

    @Override
    public Room findRoomByName(String name, int id) {
        System.out.println(" > Find room by name: " + name);
        return buildings.get(id).findRoomByName(name);
    }

    @Override
    public void addRoom(String name, int floor, int size, int id) {
        System.out.println(" > Add room: " + name);
        buildings.get(id).addRoom(name, floor, size);
    }

    @Override
    public Set<Room> getRooms(int id) {
        System.out.println(" > Get rooms");
        return buildings.get(id).getRooms();
    }

    @Override
    public String getName(int id) {
        System.out.println(" > Get name");
        return buildings.get(id).getName();
    }
}
