/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.aulathreads;

/**
 *
 * @author Aluno
 */
public class AulaThreads {

    
    public static void main (String[] args) {
        Thread thread01 = new Thread (new NossaThread("Thread A"));
        Thread thread02 = new Thread (new NossaThread("Thread B"));
        Thread thread03 = new Thread (new NossaThread("Thread C"));
    }
}