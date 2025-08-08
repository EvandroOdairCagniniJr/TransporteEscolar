//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        double distanciaKm = 5;
        double valorPorKm = 1.50;
        double custoMensal = distanciaKm * 2 * valorPorKm * 20;
        System.out.printf("Valor mensal do transporte: R$ %.2f%n", custoMensal);
    }
}