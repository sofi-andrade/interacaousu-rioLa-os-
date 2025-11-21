
import java.util.Scanner;


/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author cacal
 */


public class idade {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        
           
                
            System.out.print("Digite seu nome: ");
                String nome = scanner.nextLine();
                
            System.out.print("Digite sua idade: ");
                int idade = scanner.nextInt();
                int calculo = (idade+10);     
                
         
        System .out.print("Olá "+ nome + "\n" + "Você tem " + idade + " anos \n" + "E daqui a 10 anos você terá: " + calculo + "\n"  );
       
       
      
    }
        
}
