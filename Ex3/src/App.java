
public class App {

    public static void main(String[] args) {

        GerenciadorLog.setNivelMinimo(GerenciadorLog.Nivel.INFO);
        GerenciadorLog.setDestino(GerenciadorLog.Destino.CONSOLE);

        GerenciadorLog.logInfo("Aplicação iniciada.");
        GerenciadorLog.logWarn("Memória está chegando ao limite.");
        GerenciadorLog.logError("Falha na conexão com o banco de dados.");

        GerenciadorLog.setDestino(GerenciadorLog.Destino.ARQUIVO);
        GerenciadorLog.logInfo("Esta mensagem será gravada no arquivo.");
    }
}
