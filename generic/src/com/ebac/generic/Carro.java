/**
 * A classe abstrata 'Carro' serve como um modelo genérico para todos os tipos
 * de carros.
 * O uso de 'abstract' impede que ela seja instanciada diretamente,
 * forçando as subclasses a definirem suas próprias características.
 */
public abstract class Carro {

    // Atributos privados para encapsular os dados do carro.
    private String marca;
    private String modelo;

    /**
     * Construtor da classe Carro. Ele é chamado pelo 'super' nas subclasses
     * para inicializar a marca e o modelo.
     * 
     * @param marca  A marca do carro (ex: "Honda").
     * @param modelo O modelo do carro (ex: "Civic").
     */
    public Carro(String marca, String modelo) {
        this.marca = marca;
        this.modelo = modelo;
    }

    /**
     * Este é um método abstrato. Ele não tem corpo de implementação aqui.
     * Cada subclasse (como Honda ou Fiat) é obrigada a fornecer sua própria
     * implementação para o método 'acelerar()', o que demonstra o polimorfismo.
     */
    public abstract void acelerar();

    // Métodos 'get' para acessar os atributos privados.
    public String getMarca() {
        return marca;
    }

    public String getModelo() {
        return modelo;
    }

}