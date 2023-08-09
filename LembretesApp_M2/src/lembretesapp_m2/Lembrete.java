/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package luizvitalino;

/**
 *
 * @author Luiz
 */

public class Lembrete implements Comparable<Lembrete> {
    private String descricao;
    private Data dataDoLembrete;
    private int dia;
    
    public Lembrete(String descricao, Data dataDoLembrete) {
        this.descricao = descricao;
        this.dataDoLembrete = dataDoLembrete;
    }
    public String getDescricao(){
        return descricao;
    }
    @Override
    public String toString() {
        return getDataDoLembrete() + " - " + getDescricao() ;
    }

    @Override
    public int compareTo(Lembrete l) {
        //return this.descricao.compareTo(l.descricao);
        return this.getDescricao().compareTo(l.getDescricao());
        
    }

    /**
     * @param descricao the descricao to set
     */
    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    /**
     * @return the dataDoLembrete
     */
    public Data getDataDoLembrete() {
        return dataDoLembrete;
    }

    /**
     * @param dataDoLembrete the dataDoLembrete to set
     */
    public void setDataDoLembrete(Data dataDoLembrete) {
        this.dataDoLembrete = dataDoLembrete;
    }

    /**
     * @return the dia
     */
    public int getDia() {
        return dia;
    }

    /**
     * @param dia the dia to set
     */
    public void setDia(int dia) {
        this.dia = dia;
    }
    
    
}

    

