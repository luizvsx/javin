/*Exercício 1: Crie uma classe para representar uma pessoa, com os atributos privados de
nome, data de nascimento e altura. Crie os métodos públicos necessários para sets e gets
e também um método para imprimir todos dados de uma pessoa. Crie um método para
calcular a idade da pessoa.*/
package aulapratica2;

/**
 *
 * @author aluno
 */
public class Pessoa {
    private String nome;
    private Data DataDeNascimento;
    private float altura;
    Pessoa(){
        this.nome = "Fulano";
        this.DataDeNascimento = null;
        this.altura = 170;
    }
    Pessoa(String nome, Data DataDeNascimento, float altura){
    this.nome = nome;
    this.DataDeNascimento = DataDeNascimento;
    this.altura = altura;
}
  
    
    public void imprimir(){
        System.out.println("Nome: " + nome);
        System.out.println("Data de nascimento: " + 
                            this.DataDeNascimento.dia() + "/" +
                            this.DataDeNascimento.mes() + "/" +
                            this.DataDeNascimento.ano());
        System.out.println("Altura: " + altura);
        
    }
    
    public String getNome() {
        return nome;
    }

    /**
     * @param nome the nome to set
     */
    public void setNome(String nome) {
        this.nome = nome;
    }

    /**
     * @return the DataDeNascimento
     */
    public Data getDataDeNascimento() {
        return DataDeNascimento;
    }

    /**
     * @param DataDeNascimento the DataDeNascimento to set
     */
    public void setDataDeNascimento(Data DataDeNascimento) {
        this.DataDeNascimento = DataDeNascimento;
    }

    /**
     * @return the altura
     */
    public float getAltura() {
        return altura;
    }

    /**
     * @param altura the altura to set
     */
    public void setAltura(float altura) {
        this.altura = altura;
    }
    
    
}
