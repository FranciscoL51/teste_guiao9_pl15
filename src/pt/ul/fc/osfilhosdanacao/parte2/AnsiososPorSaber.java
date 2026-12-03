package pt.ul.fc.osfilhosdanacao.parte2;

/** Funções do módulo parte2. */
public class AnsiososPorSaber {

    public static void ansiososPorSaber() {
        System.out.println("Ansiosos por saber");
        seACruzESalvacao();
        aiEstesSaoOsFilhosDaNacao();
    }

    public static void seACruzESalvacao() {
        System.out.println("Se a cruz é salvação");
    }

    public static void aiEstesSaoOsFilhosDaNacao() {
        System.out.println("Ai estes são os filhos da nação");
        // esta espera so acontece com depurar = true.
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 53000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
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
    }

    public static void adultosParaSempre2() {
        System.out.println("Adultos para sempre");
        // Espera de poucos milissegundos, aceitável...
        long fim = System.nanoTime() + 3 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }
}
