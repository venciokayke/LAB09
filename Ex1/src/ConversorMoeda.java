
public class ConversorMoeda {

    private static double taxaDolar;
    private static double taxaEuro;
    private static double taxaLibra;

    public static double getTaxaDolar() {
        return taxaDolar;
    }

    public static void setTaxaDolar(double taxaDolar) {
        ConversorMoeda.taxaDolar = taxaDolar;
    }

    public static double getTaxaEuro() {
        return taxaEuro;
    }

    public static void setTaxaEuro(double taxaEuro) {
        ConversorMoeda.taxaEuro = taxaEuro;
    }

    public static double getTaxaLibra() {
        return taxaLibra;
    }

    public static void setTaxaLibra(double taxaLibra) {
        ConversorMoeda.taxaLibra = taxaLibra;
    }

    public static void atualizarTaxas(double dolar, double euro, double libra) {
        taxaDolar = dolar;
        taxaEuro = euro;
        taxaLibra = libra;
    }

    public static void realParaDolar(double valorReal) {
        double valorConvertido = valorReal / taxaDolar;
        System.out.printf("O valor em real: R$%.2f, convertido em dólar, na cotação atual de R$%.2f, é igual a $%.2f dólares.%n",
                valorReal, taxaDolar, valorConvertido);
    }

    public static void realParaEuro(double valorReal) {
        double valorConvertido = valorReal / taxaEuro;
        System.out.printf("O valor em real: R$%.2f, convertido em euro, na cotação atual de R$%.2f, é igual a €%.2f euros.%n",
                valorReal, taxaEuro, valorConvertido);
    }

    public static void realParaLibra(double valorReal) {
        double valorConvertido = valorReal / taxaLibra;
        System.out.printf("O valor em real: R$%.2f, convertido em libra, na cotação atual de R$%.2f, é igual a £%.2f libras.%n",
                valorReal, taxaLibra, valorConvertido);
    }
}
