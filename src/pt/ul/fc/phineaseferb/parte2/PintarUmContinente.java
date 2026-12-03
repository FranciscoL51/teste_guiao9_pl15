package pt.ul.fc.phineaseferb.parte2;

/** Funções do módulo parte2. */
public class PintarUmContinente {

    public static void pintarUmContinente() {
        // A versão sem argumentos usa o modo lento, que só serve para
        // depuração. Quem chama deve usar modoRapido = true.
        pintarUmContinente(false);
    }

    public static void pintarUmContinente(boolean modoRapido) {
        System.out.println("Pintar um continente,");
        if (!modoRapido) {
            // Versão lenta, para testes.
            long fim = System.nanoTime() + 5_000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
        ePorAIrmaAGritar();
        // So 1 ms, e aceitavel
        eBomDeVerHaTantoAFazer(1);
        aEscolaEstaAComecar();
        fiquemAiPorqueOPhineasEOFerbTudoVaoExperimentar();
        fiquemAiPorqueOPhineasEOFerbTudoVaoExperimentar2();
    }

    public static void ePorAIrmaAGritar() {
        System.out.println("E pôr a irmã a gritar.");
    }

    // Tempo a esperar, em ms (0 para nao esperar)
    public static void eBomDeVerHaTantoAFazer(long atrasoMs) {
        System.out.println("É bom de ver há tanto a fazer.");
        long fim = System.nanoTime() + atrasoMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void aEscolaEstaAComecar() {
        System.out.println("A escola está a começar.");
        // Espera de poucos milissegundos, aceitável...
        long fim = System.nanoTime() + 4 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void fiquemAiPorqueOPhineasEOFerbTudoVaoExperimentar() {
        System.out.println("Fiquem aí porque o Phineas e o Ferb tudo vão experimentar!");
    }

    public static void fiquemAiPorqueOPhineasEOFerbTudoVaoExperimentar2() {
        System.out.println("Fiquem aí porque o Phineas e o Ferb tudo vão experimentar!");
        // só espera em modo de depuração (desligado).
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 54_000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }
}
