package pt.ul.fc.osfilhosdanacao.parte2;

/** Funções do módulo parte2. */
public class AnsiososPorSaber {

    public static void ansiososPorSaber() {
        // Ja nao ha pausas nesta funcao...
        System.out.println("Ansiosos por saber");
    }

    public static void seACruzESalvacao() {
        System.out.println("Se a cruz é salvação");
    }

    public static void aiEstesSaoOsFilhosDaNacao() {
        System.out.println("Ai estes são os filhos da nação");
    }

    public static void adultosParaSempre() {
        System.out.println("Adultos para sempre");
    }

    public static void ansiososPorSaber2() {
        System.out.println("Ansiosos por saber");
    }

    public static void seACruzESalvacao2() {
        System.out.println("Se a cruz é salvação");
    }

    public static void aiEstesSaoOsFilhosDaNacao2() {
        System.out.println("Ai estes são os filhos da nação");
        adultosParaSempre2();
        AnsiososPorSaber2.ansiososPorSaber();
        AnsiososPorSaber2.seACruzESalvacao();
        AnsiososPorSaber2.aiEstesSaoOsFilhosDaNacao();
        AnsiososPorSaber2.adultosParaSempre();
        // já foi posto a 0, ok.
        AnsiososPorSaber2.ansiososPorSaber2(0);
        AnsiososPorSaber2.seACruzESalvacao2();
    }

    public static void adultosParaSempre2() {
        System.out.println("Adultos para sempre");
        // so espera em modo de depuracao (desligado)!
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 39000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }
}
