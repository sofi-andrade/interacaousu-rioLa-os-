
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author cacal
 */
public class maiornum {
    public static void main(String[] args){
        Scanner scanner= new Scanner(System.in);
        
        int i =1;
        int maior= 0;
        int segmaior= 0;
        
        while(i<=10){
            System.out.print( i + "-digite um numero inteiro:");
            int num = scanner.nextInt();
                
                if( num > maior){
                  segmaior = maior;
                   maior = num;
                
                   } else if (num > segmaior){
                segmaior= num;
                }
                     i++;
                            
        }
        System.out.print("O maior número digitado é:" + maior +"\n");
        
        System.out.print("O segundo mairo número digitado é:" + segmaior);
        
        }

}
