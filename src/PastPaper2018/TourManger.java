/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package PastPaper2018;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

/**
 *
 * @author Contributor
 */
//4.1
public class TourManger {

    //4.2
    private Stop stops[] = new Stop[100];
    int counter;

    //4.3
    public TourManger(String textFile) {
        try {

            Scanner scFile = new Scanner(new File(textFile));
            while (scFile.hasNext()) {
                String line = scFile.nextLine();
                Scanner scLine = new Scanner(line);
            }

        } catch (FileNotFoundException ex) {
            System.out.println("File not found");
        }
    }

    
    
    
}
