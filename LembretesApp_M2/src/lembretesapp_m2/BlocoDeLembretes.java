/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package luizvitalino;

/**
 *
 * @author Luiz
 */


import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;


public class BlocoDeLembretes {
    private List<Lembrete> lista;
    int tamanho = 0;
    
    
    public BlocoDeLembretes() {
        lista = new ArrayList<>();
    }
    
    public void inserir(Lembrete l) {
        lista.add(l);
        tamanho++;
        
    }
    public int Tamanhodalista(){
        return tamanho;
    }
    
    public Lembrete remover(int posicao) {
        return lista.remove(posicao);
    }
    
    public Lembrete buscar(int posica) {
        return lista.get(posica);
    }
   
    
    public void ordenar() {
        Collections.sort(lista);
    }
    
    public Lembrete imprimirLemMes(int mes){
        for(int i = 0; i < lista.size(); i++){
            if(lista.get(i).getDataDoLembrete().getMes() == mes){
                return lista.get(i);
            }
        }
        return null;
    }
    public Lembrete imprimirLemDia(int dia){
        for(int i = 0; i < lista.size(); i++){
            if(lista.get(i).getDataDoLembrete().getDia() == dia){
                return lista.get(i);
            }
        }
        return null;
    }
    public Lembrete buscarLemString(String descri){
        for(int i = 0; i < lista.size(); i++){
            if(lista.get(i).getDescricao().equalsIgnoreCase(descri)){
                return lista.get(i);
            }
        }
        return null;   
    }
    
    
    public Lembrete buscaLemMes(int mes){
        for(int i = 0; i < lista.size(); i++){
            if(lista.get(i).getDataDoLembrete().getMes() == mes){
                return lista.get(i);
            }
        }
        return null;
    }
        public Lembrete buscarLemDia(int dia){
         for(int i = 0; i < lista.size(); i++){
                if(lista.get(i).getDataDoLembrete().getDia() == dia){
                    return lista.get(i);
                }
            }
            return null;
        }
    
    @Override
    public String toString() {
        return lista.toString();
    
    
}
}
