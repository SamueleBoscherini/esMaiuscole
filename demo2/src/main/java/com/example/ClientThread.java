package com.example;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class ClientThread  extends Thread {
    Socket ss;
    String messaggio;
    BufferedReader in;
    PrintWriter out;
    public ClientThread(Socket ss ){
        this.ss = ss;
        messaggio = "";
    }

    public void sendMassage(String c){
        out.println(c);  
    }
    
    @Override
    public void run(){
    
        try{        
            in = new BufferedReader(new InputStreamReader(ss.getInputStream()));
            out = new PrintWriter(ss.getOutputStream(), true);
            do {
                messaggio = in.readLine();
                messaggio = messaggio.toUpperCase();
                sendMassage(messaggio);
            } while (!messaggio.equals("end"));

        } catch (IOException e) {
                e.printStackTrace();
        }
        System.out.println("connessione terminata");
   }
}
