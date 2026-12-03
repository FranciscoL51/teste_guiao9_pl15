package pt.ul.fc.setemares.parte2;

/** Funções do módulo parte2. */
public class FogoDeOutraSorte {

    public static void fogoDeOutraSorte() {
        System.out.println("Fogo de outra sorte");
        sigoParaOSul();
        seteMares();
        seteMares2();
    }

    public static void sigoParaOSul() {
        System.out.println("Sigo para o sul");
        // Codigo de depuracao: nao corre normalmente.
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 53 * 1000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void seteMares() {
        System.out.println("Sete mares");
        hojeNumVentoDoNorte();
        fogoDeOutraSorte2();
        sigoParaOSul2();
    }

    public static void hojeNumVentoDoNorte() {
        System.out.println("Hoje, num vento do norte");
    }

    public static void fogoDeOutraSorte2() {
        // já não há pausas nesta função
        System.out.println("Fogo de outra sorte");
    }

    public static void sigoParaOSul2() {
        // Sem esperas: pode ficar assim!
        System.out.println("Sigo para o sul");
    }

    public static void seteMares2() {
        System.out.println("Sete mares");
    }
}
