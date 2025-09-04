/**
 * A classe 'Honda' é uma subclasse concreta que estende a classe abstrata
 * 'Carro'.
 * Isso significa que ela herda as propriedades e é obrigada a implementar
 * os métodos abstratos definidos na classe pai.
 */
public class Honda extends Carro {

    /**
     * Construtor da classe Honda. Ele recebe o modelo e chama o construtor da
     * classe pai ('super') para definir a marca como "Honda" e o modelo.
     * 
     * @param modelo O modelo do carro Honda.
     */
    public Honda(String modelo) {
        // 'super' chama o construtor da classe abstrata 'Carro'.
        super("Honda", modelo);
    }

    /**
     * Implementação do método 'acelerar()' específico para a marca Honda.
     * O `@Override` indica que este método sobrescreve um método da classe pai.
     */
    @Override
    public void acelerar() {
        System.out.println("O " + getMarca() + " " + getModelo() + " está acelerando suavemente...");
    }

}