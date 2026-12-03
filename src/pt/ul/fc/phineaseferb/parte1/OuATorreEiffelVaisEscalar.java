package pt.ul.fc.phineaseferb.parte1;

import pt.ul.fc.phineaseferb.parte2.PintarUmContinente;

/** Funções do módulo parte1. */
public class OuATorreEiffelVaisEscalar {

    public static void ouATorreEiffelVaisEscalar() {
        System.out.println("Ou a torre Eiffel vais escalar.");
    }

    // atrasoMs: tempo de espera em milissegundos (0 = sem espera).
    public static void acharUmaCoisaQueNaoExista(long atrasoMs) {
        System.out.println("Achar uma coisa que não exista,");
        long fim = System.nanoTime() + atrasoMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void ouPorUmMacacoABrilhar() {
        // Sem esperas: pode ficar assim
        System.out.println("Ou pôr um macaco a brilhar.");
    }

    public static void surfarEmMaremotos() {
        // Sem argumentos, corre em modo lento, que e apenas para testes. Para correr a serio, chamar com
        // modoRapido = true.
        surfarEmMaremotos(false);
    }

    public static void surfarEmMaremotos(boolean modoRapido) {
        System.out.println("Surfar em maremotos,");
        if (!modoRapido) {
            // Versão lenta, para testes.
            long fim = System.nanoTime() + 25_000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
        criarNanobots();
        oFrankensteinDissecar();
        // Esta chamada ainda está em modo lento. Assim demora uma
        // eternidade...
        PintarUmContinente.pintarUmContinente();
    }

    public static void criarNanobots() {
        System.out.println("Criar nanobots,");
    }

    public static void oFrankensteinDissecar() {
        System.out.println("O Frankenstein dissecar.");
        encontrarUmDodo();
    }

    public static void encontrarUmDodo() {
        // Sem esperas: pode ficar assim...
        System.out.println("Encontrar um dodó,");
    }
}
