
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author cacal
 */
public class tabuada {
    public static void main(String[] args ){
         Scanner scanner = new Scanner(System.in);
         
         System.out.print("Digite um número:");
           int num = scanner.nextInt();
           
        for (int i = 1; i <=10; i++ ){
            int resu = num * i;
                System.out.print( num + "x" + i + "=" + resu + "\n");
        }
             
    }
    
}
