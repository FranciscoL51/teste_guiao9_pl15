package pt.ul.fc.portosentido.parte2;

/** Funções do módulo parte2. */
public class VerTeAssimAbandonado {

    public static void verTeAssimAbandonado() {
        // modo de depuracao ja desligado aqui.
        System.out.println("Ver-te assim abandonado");
    }

    public static void nesseTimbrePardacento() {
        System.out.println("Nesse timbre pardacento");
    }

    public static void nesseTeuJeitoFechado() {
        System.out.println("Nesse teu jeito fechado");
    }

    public static void deQuemMoiUmSentimento() {
        System.out.println("De quem mói um sentimento");
        eESempreAPrimeiraVez();
    }

    public static void eESempreAPrimeiraVez() {
        System.out.println("E é sempre a primeira vez");
        emCadaRegressoACasa();
        reverTeNessaAltivez();
        deMilhafreFeridoNaAsa();
        VerTeAssimAbandonado2.verTeAssimAbandonado();
        VerTeAssimAbandonado2.nesseTimbrePardacento();
        // Já foi posto a 0, ok.
        VerTeAssimAbandonado2.nesseTeuJeitoFechado(0);
    }

    public static void emCadaRegressoACasa() {
        System.out.println("Em cada regresso à casa");
    }

    public static void reverTeNessaAltivez() {
        System.out.println("Rever-te nessa altivez");
        // Esta espera so acontece com depurar = true!
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 27 * 1000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void deMilhafreFeridoNaAsa() {
        System.out.println("De milhafre ferido na asa");
    }
}
