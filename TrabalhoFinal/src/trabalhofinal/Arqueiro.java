/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package trabalhofinal;
/**
 *
 * @author Luiz
 */

public class Arqueiro{
        private int vida;
        private String nome;
        int xp, yp;
        
        
    public Arqueiro(String nome, int xp, int yp, int vida){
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
    public void mover(int newX, int newY) {
    this.xp = newX*64;
    this.yp = newY*64;
}
    // Métodos para movimentar o arqueiro
    public void moverNorte() {
        this.yp--;
    }

    public void moverSul() {
        this.yp++;
    }

    public void moverLeste() {
        this.xp++;
    }

    public void moverOeste() {
        this.xp--;
    }
}

