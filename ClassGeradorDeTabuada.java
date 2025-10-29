import java.util.Scanner;

public class ClassGeradorDeTabuada {

    public static void main(String[] args) {
        // Cria um objeto Scanner para ler a entrada do usuário
        Scanner scanner = new Scanner(System.in);
        
        // Solicita ao usuário que insira um número
        System.out.print("Digite um número inteiro para gerar a tabuada: ");
        
        // Variável para armazenar o número digitado
        int numero;
        
        try {
            // Tenta ler o número inteiro
            numero = scanner.nextInt();
            
            // Mensagem inicial da tabuada
            System.out.println("\nTabuada de " + numero + ":");
            
            // Loop for para calcular e exibir a tabuada de 1 a 10
            for (int i = 1; i <= 10; i++) {
                // Calcula o resultado da multiplicação
                int resultado = numero * i;
                
                // Exibe o resultado no formato: Número x Fator = Resultado
                System.out.println(numero + " x " + i + " = " + resultado);
            }
            
        } catch (java.util.InputMismatchException e) {
            // Captura o erro se o usuário digitar algo que não seja um número inteiro
            System.out.println("Erro: Entrada inválida. Por favor, digite um número inteiro.");
        } finally {
            // Fecha o objeto Scanner para liberar recursos
            scanner.close();
        }
    }
}
