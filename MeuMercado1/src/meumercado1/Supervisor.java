/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package meumercado1;
    
/**
 *
 * @author aluno
 */
public class Supervisor extends Funcionario implements Autenticavel{
    private int senha;
    public Supervisor(double salario, int senha){
        super(salario);
        this.senha = senha;
        
}
    
public boolean autenticar(int senha){
    if(this.senha == senha){
        return true;} 
    return false;   
    
}
    @Override
    public String toString() {
        return "Supervisor : " + super.toString();
               
    }

}
