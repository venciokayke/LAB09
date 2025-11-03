
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

public class UtilitariosDataHora {

    public static enum Operacao {
        DIFERENCA, FORMATAR, BISSEXTO
    }

    public static Operacao operacaoSelecionada;
    public static LocalDate data1;
    public static LocalDate data2;

    public static void setDatas(LocalDate dataInicio, LocalDate dataFim) {
        data1 = dataInicio;
        data2 = dataFim;
    }

    public static void setOperacao(Operacao operacao) {
        operacaoSelecionada = operacao;

        switch (operacaoSelecionada) {
            case DIFERENCA:
                diferencaDatas();
                break;
            case FORMATAR:
                formatarData();
                break;
            case BISSEXTO:
                checarBissexto();
                break;
        }
    }

    public static void diferencaDatas() {
        if (data1 == null || (operacaoSelecionada == Operacao.DIFERENCA && data2 == null)) {
            System.out.println("Datas não definidas");
            return;
        }

        if (operacaoSelecionada == Operacao.DIFERENCA) {
            long dias = Math.abs(ChronoUnit.DAYS.between(data1, data2));

            System.out.printf("A diferenca entre as datas %s e %s, é de %d dias.%n", data1, data2, dias);
        }
    }

    public static void formatarData() {
        if (data1 == null || (operacaoSelecionada == Operacao.DIFERENCA && data2 == null)) {
            System.out.println("Datas não definidas");
            return;
        }

        if (operacaoSelecionada == Operacao.FORMATAR) {
            DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
            String stringData1 = data1.format(formato);
            System.out.println(stringData1);
        }
    }

    public static void checarBissexto() {
        if (data1 == null || (operacaoSelecionada == Operacao.DIFERENCA && data2 == null)) {
            System.out.println("Datas não definidas");
            return;
        }

        if (operacaoSelecionada == Operacao.BISSEXTO) {
            boolean verificar = data1.isLeapYear();
            System.out.println("O ano " + data1.getYear() + " é bissexto? " + verificar);
        }
    }

}
