
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author cacal
 */
public class wh_media {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Informe a quantidade de alunos: ");
         int aluno = scanner.nextInt();
         
         int i =1;
         double soma =0;
         while( i <= aluno){
             System.out.print("Digite a nota do aluno " + i + ":" );
              double nota = scanner.nextDouble();
               soma+=nota;
             i++;
             
         }
         double media = soma/aluno;
         System.out.print("A média aritimética da turma é:" + media + "\n");
         
    }
}
