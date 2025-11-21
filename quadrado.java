
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author cacal
 */
public class quadrado {
    public static void main(String[] args ){
        Scanner scanner= new Scanner(System.in);
        
        System.out.print("Digite um numero inteiro:");
            int num = scanner.nextInt();
        
        for (int i= 1; i <= num; i++){
            int quadrado = i * i;
            
            System.out.print(i + "² = "+ quadrado + "\n");
        }
    }
    
}
