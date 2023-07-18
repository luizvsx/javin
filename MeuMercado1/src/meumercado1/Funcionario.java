/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package meumercado1;

/**
 *
 * @author aluno
 */
public abstract class Funcionario {
    private double salario;
    
    public Funcionario(double salario){
        this.salario = salario;
    }

@Override
    public String toString() {
        return "Salario : " + salario + "\n";
               
    }

}