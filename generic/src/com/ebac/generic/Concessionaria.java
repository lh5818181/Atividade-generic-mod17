import java.util.ArrayList;
import java.util.List;

/**
 * A classe 'Concessionaria' é a classe principal que demonstra o uso de
 * **Generics**.
 * Ela utiliza uma lista genérica que pode armazenar qualquer objeto do tipo
 * 'Carro'
 * ou suas subclasses, garantindo a segurança de tipos em tempo de compilação.
 */
public class Concessionaria {

    public static void main(String[] args) {

        // Cria uma lista genérica do tipo 'List<Carro>'.
        // Isso permite que a lista armazene objetos de 'Carro', 'Honda', 'Fiat', etc.
        List<Carro> estoqueDeCarros = new ArrayList<>();

        // Criação de instâncias de diferentes tipos de carros.
        Carro civic = new Honda("Civic");
        Carro palio = new Fiat("Palio");
        Carro fit = new Honda("Fit");

        // Adicionando os objetos à lista. A lista aceita todos eles porque
        // eles são do tipo 'Carro' (ou subclasses de 'Carro').
        estoqueDeCarros.add(civic);
        estoqueDeCarros.add(palio);
        estoqueDeCarros.add(fit);

        System.out.println("--- Lista de Carros em Estoque ---");

        // Loop 'for-each' para iterar sobre a lista de carros.
        // O polimorfismo acontece aqui: o método 'acelerar()' chamará a
        // implementação correta para cada objeto, seja ele Honda ou Fiat.
        for (Carro carro : estoqueDeCarros) {
            System.out.println("Marca: " + carro.getMarca() + ", Modelo: " + carro.getModelo());
            carro.acelerar();
            System.out.println("--------------------");
        }
    }
}