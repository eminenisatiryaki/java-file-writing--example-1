/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package fileexample;

import java.io.*;
public class FileExample {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws Exception {
        File f=new File("test.txt");
        
        PrintWriter pw=new PrintWriter(f);
        
        for(int i=0;i<100;i++){
            pw.print("sqrt("+i+"=)");
            pw.println(Math.sqrt(i));
            
            
        }
        pw.close();
        
    }
    
}
