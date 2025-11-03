
public class GerenciadorLog {

    public static enum Nivel {
        INFO, WARN, ERROR
    }

    public static enum Destino {
        CONSOLE, ARQUIVO
    }

    public static Nivel nivelMinimo = Nivel.INFO;
    public static Destino destino = Destino.CONSOLE;

    public static void setNivelMinimo(Nivel nivel) {
        nivelMinimo = nivel;
    }

    public static void setDestino(Destino dest) {
        destino = dest;
    }

    public static void logInfo(String msg) {
        if (nivelMinimo.ordinal() <= Nivel.INFO.ordinal()) {
            escreverLOG("INFO", msg);
        }
    }

    public static void logWarn(String msg) {
        if (nivelMinimo.ordinal() <= Nivel.WARN.ordinal()) {
            escreverLOG("WARN", msg);
        }
    }

    public static void logError(String msg) {
        if (nivelMinimo.ordinal() <= Nivel.ERROR.ordinal()) {
            escreverLOG("ERROR", msg);
        }
    }

    public static void escreverLOG(String nivel, String msg) {
        if (destino == Destino.CONSOLE) {
            System.out.printf("[ %s ] %s%n", nivel, msg);
        } else {
            System.out.println("Foi salvo em um arquivo de texto [TESTE].");
        }
    }

}
