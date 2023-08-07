/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package luizvitalino;
import java.util.Scanner;
/**
 *
 * @author Luiz
 */
public class LuizVitalino {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
      BlocoDeLembretes bloco = new BlocoDeLembretes();
      Scanner sc = new Scanner(System.in);
      int opcao = 0;
        do{
        System.out.println(" -----Menu----- \n: " );
        System.out.println(" 1 - adicionar lembrete: \n");
        System.out.println(" 2 - remover lembrete: \n");
        System.out.println(" 3 - buscar lembrete por substring: \n");
        System.out.println(" 4 - buscar lembrete por mes: \n");
        System.out.println(" 5 - buscar lembrete por dia: \n");
        System.out.println(" 6 - imprimir todos lembretes: \n");
        System.out.println(" 7 - imprimir  lembretes por mes: \n");
        System.out.println(" 8 - imprimir  lembretes por dia: \n");
        System.out.println(" 9 -Sair \n");
        System.out.println(" -- Digite o numero da opcao desejada: -- \n");
        opcao = sc.nextInt();
        sc.nextLine();        
        }while(opcao < 1 && opcao > 9);
            switch(opcao){
                case 1: 
                    System.out.println("digite a descricao do evento: ");
                    String nome = sc.nextLine();
                    System.out.println("digite o dia, mes e ano ");
                    Data data = new Data(sc.nextInt(),sc.nextInt(), sc.nextInt());
                    bloco.inserir(new Lembrete(nome, data));
                    break;
                case 2:
                    System.out.println("Digite a posicao a ser removida: ");
                    int posicao = sc.nextInt();
                    bloco.remover(posicao);
                    break;
               /* case 3:
                    BuscarLemString();
                    break;
                case 4:
                    BuscarLemMes();
                    break;
                case 5:
                    BuscarLemDia();
                    break;*/
                case 6:
                    System.out.println(bloco );
                    break;
                    /*
                case 7:
                    ImprimirLemMes();
                    break;
                case 8:
                    ImprimirLemDia();
                    break;
                case 9:
                    Sair();
                    break;*/
                default:
                    break;      
        }  
        }
}


