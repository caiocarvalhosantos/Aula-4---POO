/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.aula02;

/**
 *
 * @author Aluno
 */
public class NossaThread implements Runnable{
    private String nome;
    
    public NossaThread (String nome) {
        this.nome = nome;
    }
    
    @Override
    public void run() {
        for(int i = 0; i < 5; i++) {
        System.out.println("Thread " + nome + " executando: "+ i);
        try {
            Thread.sleep(500);
        }
        catch(InterruptedException e) {
            System.out.println("O erro foi: " + e);
        }
        }
    }
}