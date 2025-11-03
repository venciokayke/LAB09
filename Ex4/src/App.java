import java.time.LocalDate;

public class App {
    public static void main(String[] args){
        UtilitariosDataHora.setDatas(LocalDate.now(), LocalDate.of(2005, 04, 25));
        UtilitariosDataHora.setOperacao(UtilitariosDataHora.Operacao.DIFERENCA);
        UtilitariosDataHora.setOperacao(UtilitariosDataHora.Operacao.FORMATAR);
        UtilitariosDataHora.setDatas(LocalDate.of(2005, 04, 25), null);
        UtilitariosDataHora.setOperacao(UtilitariosDataHora.Operacao.BISSEXTO);
    }
}
