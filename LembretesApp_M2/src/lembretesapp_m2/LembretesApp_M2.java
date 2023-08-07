/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package lembretesapp_m2;

/**
 *
 * @author felipe
 */
public class LembretesApp_M2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        BlocoDeLembretes bloco = new BlocoDeLembretes();
        
        Lembrete l1 = new  Lembrete("Prova de POO", 15);
        bloco.inserir(l1);
        bloco.inserir(new Lembrete("Trabalho de POO", 30));
        bloco.inserir(new Lembrete("Aula de Coleções", 20));
        
        bloco.ordenar();
        
        //Lembrete excluido = bloco.remover(0);
        //System.out.println("Removido: " + excluido);

        Lembrete l = bloco.buscar(0);
        System.out.println("Lembrete: " + l);
                
        System.out.println(bloco);
        int opcao = 0;
        Scanner sc = new Scannner(System.in);
        do{
        private int menu(){
        System.out.println("\n -----Menu----- \n: " );
        System.out.println("\n 1 - adicionar lembrete: \n");
        System.out.println("\n 2 - remover lembrete: \n");
        System.out.println("\n 3 - buscar lembrete por substring: \n");
        System.out.println("\n 4 - buscar lembrete por mes: \n");
        System.out.println("\n 5 - buscar lembrete por dia: \n");
        System.out.println("\n 6 - imprimir todos lembretes: \n");
        System.out.println("\n 7 - imprimir  lembretes por mes: \n");
        System.out.println("\n 8 - imprimir  lembretes por dia: \n");
        System.out.println("\n 9 -Sair \n");
        System.out.println("\n -- Digite o numero da opcao desejada: -- \n");
        opcao = sc.nextInt();
        sc.nextLine();
        }while(opcao < 1 && opcao > 9);
            return opcao;
            switch(opcao){
                case 1:
                    AdicionarLembrete();
                    break;
                case 2:
                    RemoverLembrete();
                    break;
                case 3:
                    BuscarLemString();
                    break;
                case 4:
                    BuscarLemMes();
                    break;
                case 5:
                    BuscarLemDia();
                    break;
                case 6:
                    ImprimirLem();
                    break;
                case 7;
                    ImprimirLemMes();
                    break;
                case 8:
                    ImprimirLemDia();
                    break;
                case 9:
                    Sair();
                    break;
                default:
                    return 0;
                    
                    
            
        }
    }
    
}
