package pt.ul.fc.setemares.parte2;

/** Funções do módulo parte2. */
public class SigoParaOSul2 {

    public static void sigoParaOSul() {
        System.out.println("Sigo para o sul");
    }

    public static void seteMares() {
        System.out.println("Sete mares");
    }

    public static void hojeNumVentoDoNorte() {
        // NOTA: A versao sem argumentos usa o modo lento, que so serve para depuracao.
        // Antes de publicar, passar modoRapido = true!
        hojeNumVentoDoNorte(false);
    }

    public static void hojeNumVentoDoNorte(boolean modoRapido) {
        System.out.println("Hoje, num vento do norte");
        if (!modoRapido) {
            // Espera para simular a versão lenta.
            long fim = System.nanoTime() + 39_000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
        fogoDeOutraSorte();
    }

    public static void fogoDeOutraSorte() {
        System.out.println("Fogo de outra sorte");
        sigoParaOSul2();
    }

    public static void sigoParaOSul2() {
        System.out.println("Sigo para o sul");
    }

    public static void seteMares2() {
        System.out.println("Sete mares");
        hojeNumVentoDoNorte2();
    }

    public static void hojeNumVentoDoNorte2() {
        System.out.println("Hoje, num vento do norte");
        FogoDeOutraSorte.fogoDeOutraSorte();
    }
}
