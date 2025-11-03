
public class CalculadoraImpostos {

    public static final double ICMS = .19;
    public static final double ISS = .035;

    public static void calcularICMS(double valorBase) {

        double valorImposto = valorBase * ICMS;
        double valorTotal = valorBase + valorImposto;
        System.out.printf("ICMS: imposto de R$%.2f, valor líquido R$%.2f%n", valorImposto, valorTotal);

    }

    public static void calcularISS(double valorBase) {

        double valorImposto = valorBase * ISS;
        double valorTotal = valorBase + valorImposto;

        System.out.printf("ISS: imposto de R$%.2f, valor líquido R$%.2f%n", valorImposto, valorTotal);
    }

    public static void calcularIRRF(double valorBase) {
        double aliquotaIRRF = 0;
        double valorImposto;
        double valorTotal;

        if (valorBase <= 2428.80) {
            System.out.println("Valor insento ao Imposto de Renda Retido na Fonte.");
        } else if (valorBase <= 2826.65) {
            aliquotaIRRF = .075; 
        }else if (valorBase <= 3751.05) {
            aliquotaIRRF = .15; 
        }else if (valorBase <= 4664.68) {
            aliquotaIRRF = .225; 
        }else {
            aliquotaIRRF = .275;
        }

        valorImposto = valorBase * aliquotaIRRF;
        valorTotal = valorBase - valorImposto;
        System.out.printf("IRRF: imposto de R$%.2f, valor líquido R$%.2f%n", valorImposto, valorTotal);
    }
}
