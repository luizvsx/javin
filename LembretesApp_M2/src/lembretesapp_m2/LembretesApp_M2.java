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
      Scanner sc = new Scanner(System.in);
      BlocoDeLembretes bloco = new BlocoDeLembretes();
      int opcao;
      int resposta = 1;
        while( resposta == 1){
        System.out.println(" -----  M E N U  -----  " );
        System.out.println(" 1 - Adicionar lembrete: ");
        System.out.println(" 2 - Remover lembrete: ");
        System.out.println(" 3 - Buscar lembrete por substring: ");
        System.out.println(" 4 - Buscar lembrete por mes: ");
        System.out.println(" 5 - Buscar lembrete por dia: ");
        System.out.println(" 6 - Imprimir todos lembretes: ");
        System.out.println(" 7 - Imprimir  lembretes por mes: ");
        System.out.println(" 8 - Imprimir  lembretes por dia: ");
        System.out.println(" Digite o numero da opcao desejada: ");
        opcao = sc.nextInt();
        sc.nextLine();        
            switch(opcao){
                case 1: 
                    System.out.println("digite a descricao do evento: ");
                    String nome = sc.nextLine();
                    Data data = new Data();
                    System.out.println("digite o dia: ");
                    int dia = sc.nextInt();
                    data.setDia(dia);
                    System.out.println("digite o mes: ");
                    int mes = sc.nextInt();
                    data.setMes(mes);
                    System.out.println("digite o ano: ");
                    int ano = sc.nextInt();
                    data.setAno(ano);
                    bloco.inserir(new Lembrete (nome, data));
                    break;
                
                case 2:
                    System.out.println("Digite a posicao a ser removida: ");
                    int posicao = sc.nextInt();
                    bloco.remover(posicao);
                    
                    break;
                case 3:
                    System.out.println("Digite a substring a ser procurada: ");
                    String descri = sc.nextLine();
                    System.out.println(bloco.buscarLemString(descri));
                    break;
                case 4:
                    System.out.println("Digite o mes a ser buscado: ");
                    int mesbuscado = sc.nextInt();
                    System.out.println(bloco.buscaLemMes(mesbuscado));
                    break;
                case 5:
                    System.out.println("Digite o dia a ser buscado: ");
                    int diabuscado = sc.nextInt();
                    System.out.println(bloco.buscarLemDia(diabuscado));
                    break;
                    
                case 6:
                    System.out.println(bloco );
                    System.out.println("\n\n");
                    break;
                    
                case 7:
                    System.out.println("Digite o mes dos eventos desejados :");
                    int mesEscolhido = sc.nextInt();
                    System.out.println(bloco.imprimirLemMes(mesEscolhido));
                    break;
                case 8:
                    System.out.println("Digite o dia dos eventos desejados : ");
                    int diaEscolhido = sc.nextInt();
                    System.out.println(bloco.imprimirLemDia(diaEscolhido));
                    break;
                default:
                    System.out.println("Opcao negada");
                    break; 
                
        }
            System.out.println("Deseja fazer outra operacao? [1]SIM ou [2]NAO");
            resposta = sc.nextInt();
            if(resposta != 1){
                System.out.println("Finalizando...");
            }
    }
   } 
}


