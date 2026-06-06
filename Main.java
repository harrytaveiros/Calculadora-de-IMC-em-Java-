import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Digite seu peso em Kg: ");
        double peso = sc.nextDouble();
        
        System.out.println("Digite sua altura em metros: ");
        double altura = sc.nextDouble();
        
        double resultado = peso / (altura * altura);
        
        if (resultado <= 18.5) {
            System.out.println("Seu resultado é: Abaixo do peso");
        } else if (resultado <= 24.9) {
            System.out.println("Seu resultado é: Peso normal");
        } else if (resultado <= 29.9) {
            System.out.println("Seu resultado é: Sobrepeso");
        } else {
            System.out.println("Seu resultado é: Obesidade");
        }
        
        sc.close(); 
    }
}