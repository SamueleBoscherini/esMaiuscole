package com.example;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;


public class Main {
    public synchronized static void main(String[] args)  throws IOException{

        System.out.println("Sto aspettando un client");
        ServerSocket ss = new ServerSocket(3000);
        
        Socket sc = ss.accept();
        ClientThread t1 = new ClientThread(sc);
        System.out.println("primo client connesso");
        
        t1.start();
        
        ss.close();

    }
}
