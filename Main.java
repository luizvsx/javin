/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package aulapratica2;
import java.util.Scanner;
/**
 *
 * @author aluno
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      Pessoa a = new Pessoa("luiz", null, 180);
      Data d = new Data(30, 03, 1999);
      
      Pessoa b = new Pessoa();
      b.setDataDeNascimento(d);
      System.out.println("Dados: " );
      a.imprimir();
     
      
      
    }
    
}
