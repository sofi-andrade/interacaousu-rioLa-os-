
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author cacal
 */
public class wh_num {
    public static void main(String[] args){
        Scanner scanner= new Scanner(System.in); 
        
        System.out.print("Digite um numero inteiro: ");
         int n = scanner.nextInt();
         
         int i=1;
         while(i<=n){
             System.out.print(i +"\n");
             
             i++;
         }
         
         
         
    }
               
    
}
