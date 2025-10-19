import java.util.Scanner;
public class SimuladorTributario {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);

        System.out.println("valor do faturamento: ");
        double valor = ler.nextDouble();

        double imp9 = imposto(valor);
        double imp15 = imposto2(valor);
        double imp20 = imposto3(valor);
        double difA = imp15 - imp9;
        double difB = imp20 - imp15;
        System.out.printf("\nvalor do faturamento: %.2f \n" , valor );
        System.out.println("\nProposta A (9% -> 15%)");
        System.out.printf("\nImposto com a alíquota de 9: %.2f", imp9);
        System.out.printf("\nImposto com a alíquota de 15: %.2f", imp15);
        System.out.printf("\nAumento e imposto: %.2f", difA);

        System.out.println("\n\nProposta B (15% -> 20%)");
        System.out.printf("\nImposto com a alíquota de 15: %.2f", imp15);
        System.out.printf("\nImposto com a alíquota de 20: %.2f", imp20);
        System.out.printf("\nAumento e imposto: %.2f\n\n", difB);

        statusDialogo(true);
        statusDialogo(false);




    }

    public static double imposto(double valor) {
        return valor * 9 / 100;

    }

    public static double imposto2(double valor) {
        return valor * 15 / 100;

    }
    public static double imposto3(double valor) {
        return valor * 20 / 100; }
    static void statusDialogo (boolean acessoAoGoverno) {
           if (acessoAoGoverno) {
        System.out.println("STATUS: Diálogo aberto. Há espaço para negociação.");
    } else {
        System.out.println("STATUS: Fintechs reclamam de falta de acesso ao governo. Risco de derrota política.");
    }
}
}