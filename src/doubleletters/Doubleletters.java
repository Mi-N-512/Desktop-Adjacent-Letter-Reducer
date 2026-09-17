/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package doubleletters;
import javax.swing.*;
/**
 *
 * @author Contributor
 */
public class Doubleletters {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
         String word = JOptionPane.showInputDialog ("Enter the first word");
         word = word + " ";
         String temp = " ";
         for (int i = 0 ; i < word.length()-1; i++)
         {
            if (word.charAt(i) != word.charAt(i+1))
               temp = temp + word.charAt(i);
         }
         System.out.println (temp);
      
      }
    }
    

