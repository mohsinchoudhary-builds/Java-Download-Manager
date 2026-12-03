/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package javaapplication25;

/**
 *
 * @author HP
 */
public class Main {
    public static void main(String[] args) {

        Download d1 = new Download("Photo.jpg");
        Download d2 = new Download("Video.mp4");
        Download d3 = new Download("Document.pdf");

        d1.start();
        d2.start();
        d3.start();
    }
    
}
