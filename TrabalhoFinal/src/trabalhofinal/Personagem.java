/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package trabalhofinal;

import java.util.LinkedList;

/**
 *
 * @author Luiz
 */
public abstract class Personagem {
    
    private final String nome;
    public int xp;
    public int yp;
    private boolean visible;
    
    public Personagem(String nome, int xp, int yp){
        this.nome = nome;
        this.xp = xp;
        this.yp = yp;
    }
    
    public String getNome(){
        return this.nome;
    }
 /*   public void move(int xp, int yp){
       ps.stream().filter(p -> (p.xp ==xp && p.yp == yp)).forEachOrdered(p -> {
            p.kill();
        });
         this.xp=xp;
         this.yp=yp;
         
    }
    public void kill(){
        ps.remove(this);
    }*/
    public int getX(){
        return this.xp;
    }
    public int getY(){
        return this.yp;
    }
}
