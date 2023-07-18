/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package meumercado1;
import java.util.Scanner;

public class MeuMercado1 {

    
    public static void main(String[] args) {
 
        Funcionario supervisor = new Supervisor(1400, 1234);
        Funcionario caixa = new Caixa(1200);
        Funcionario e1 = new Estocadista(1100);
        
        System.out.println("autentica supervisor");
        if(((Supervisor ) supervisor).autenticar(1234)){
            System.out.println("autenticado");
        }else{
            System.out.println("senha incorreta");
        }
        
        System.out.println(supervisor);
        System.out.println(caixa);
        System.out.println(e1);
    }
    
}
