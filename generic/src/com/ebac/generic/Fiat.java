/**
 * A classe 'Fiat' é outra subclasse concreta que estende 'Carro'.
 * Assim como 'Honda', ela herda as características e deve implementar
 * o método 'acelerar()'.
 */
public class Fiat extends Carro {

    /**
     * Construtor da classe Fiat. Define a marca como "Fiat" ao chamar o
     * construtor da classe pai.
     * 
     * @param modelo O modelo do carro Fiat.
     */
    public Fiat(String modelo) {
        // 'super' chama o construtor da classe abstrata 'Carro'.
        super("Fiat", modelo);
    }

    /**
     * Implementação do método 'acelerar()' para a marca Fiat.
     * Note que o comportamento é diferente do método da classe Honda.
     */
    @Override
    public void acelerar() {
        System.out.println("O " + getMarca() + " " + getModelo() + " está acelerando com mais potência!");
    }
}