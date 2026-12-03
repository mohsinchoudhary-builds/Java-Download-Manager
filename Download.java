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
class Download extends Thread {

    String fileName;

    Download(String fileName) {
        this.fileName = fileName;
    }

    public void run() {

        for (int i = 1; i <= 5; i++) {

            System.out.println(
                fileName + " Downloading: " + (i * 20) + "%"
            );

            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                System.out.println("Download interrupted");
                return;
            }
        }

        System.out.println(fileName + " Download Complete!");
    }
}
