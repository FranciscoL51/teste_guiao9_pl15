package pt.ul.fc.setemares.parte2;

/** Funções do módulo parte2. */
public class AiCidadeABeiraMarAoSul {

    public static void aiCidadeABeiraMarAoSul() {
        // por defeito modoRapido = false (modo lento), usado só durante o
        // desenvolvimento. Antes de publicar, passar modoRapido = true!
        aiCidadeABeiraMarAoSul(false);
    }

    public static void aiCidadeABeiraMarAoSul(boolean modoRapido) {
        System.out.println("Ai, cidade à beira-mar ao sul");
        if (!modoRapido) {
            // versão lenta, para testes.
            long fim = System.nanoTime() + 10000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void hojeNumVentoDoNorte() {
        System.out.println("Hoje, num vento do norte");
        fogoDeOutraSorte();
        sigoParaOSul();
        SigoParaOSul2.sigoParaOSul();
    }

    public static void fogoDeOutraSorte() {
        System.out.println("Fogo de outra sorte");
    }

    public static void sigoParaOSul() {
        System.out.println("Sigo para o sul");
        seteMares();
    }

    public static void seteMares() {
        System.out.println("Sete mares");
        hojeNumVentoDoNorte2();
        // Pausa curta, nao faz mal.
        fogoDeOutraSorte2(1);
        SigoParaOSul.sigoParaOSul();
        SigoParaOSul.foramTantasAsTormentas();
        SigoParaOSul.queTivemosDeEnfrentar();
        SigoParaOSul.chegareiAmorNaVoltaDaMare();
        SigoParaOSul.aiTroqueiTePorUmMarAoSul();
        SigoParaOSul.hojeNumVentoDoNorte();
        SigoParaOSul.fogoDeOutraSorte();
    }

    public static void hojeNumVentoDoNorte2() {
        System.out.println("Hoje, num vento do norte");
    }

    // Valor em milissegundos. Com 0 não espera nada.
    public static void fogoDeOutraSorte2(long atrasoMs) {
        System.out.println("Fogo de outra sorte");
        long fim = System.nanoTime() + atrasoMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }
}
