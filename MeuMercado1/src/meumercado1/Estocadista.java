/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package meumercado1;

/**
 *
 * @author aluno
 */
public class Estocadista extends Funcionario{
    public Estocadista(double salario){
        super(salario);
    }


public String toString(){
    return "Estocadista -> " + super.toString();
}
}