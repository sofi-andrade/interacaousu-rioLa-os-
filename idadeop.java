
import javax.swing.JOptionPane;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author cacal
 */
public class idadeop {
    public static void main(String[] args){
        
        String nome = JOptionPane.showInputDialog("Digite seu nome");
        int idade = Integer.parseInt(JOptionPane.showInputDialog("Digite sua idade:"));
        
           int calculo= idade+10;
        
        JOptionPane.showMessageDialog(null ,"Óla "+ nome + "! Você tem "+ idade + " anos \n" + " E daqui 10 anos você terá " + calculo );
      
    }
    
}
