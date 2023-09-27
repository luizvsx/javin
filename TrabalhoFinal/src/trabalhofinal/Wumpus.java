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
public class Wumpus{
    private int vida;
    private String nome;
    int xp, yp;
    public Wumpus(String nome, int xp, int yp, int vida){
        this.nome = nome;
        this.xp = xp;
        this.yp =yp;
        this.vida = vida;
    }
    public int getVida(){
        return this.vida;
    }

    public int getX(){
        return this.xp;
    }
   
    public int getY(){
        return this.yp;
    }
}
