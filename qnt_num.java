
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author cacal
 */
public class qnt_num {
    public static void main(String[] args){
    
    Scanner scanner = new Scanner(System.in);
    
    int num;
    int qnt = 0;
    do{
        System.out.print("Digite um numero inteiro(0 para encerrar): ");
             num = scanner.nextInt();
             if (num != 0){
                 qnt++;
             }
            
    }while(num != 0);
        System.out.print("Quantidade de numeros inseridos foi de: " + qnt);
    }
    
    
}
