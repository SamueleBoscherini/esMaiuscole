package com.example;
import java.io.PrintWriter;
import java.util.Scanner;

public class ThreadWriter extends Thread {
    private PrintWriter out;
    private String messaggio;
    private Scanner sc = new Scanner(System.in);

    public ThreadWriter(PrintWriter out){
        this.out = out;
    } 
    

    @Override
    public void run() {
        do {
            messaggio = sc.nextLine();
            out.println(messaggio);
        } while (!messaggio.equals("end"));

    }
}
