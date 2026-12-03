package pt.ul.fc.andacomigoverosavioes.parte2;

/** Funções do módulo parte2. */
public class AndaComigoVerOsAutomoveis {

    public static void andaComigoVerOsAutomoveis() {
        System.out.println("Anda comigo ver os automóveis");
    }

    // Tempo a esperar, em ms (0 para não esperar).
    public static void aAvenida(long timeoutMs) {
        System.out.println("À avenida");
        long fim = System.nanoTime() + timeoutMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    // Tempo a esperar, em ms (0 para não esperar).
    public static void aRasgarAsCurvas(long timeoutMs) {
        System.out.println("A rasgar as curvas");
        long fim = System.nanoTime() + timeoutMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void queimarPneus() {
        System.out.println("Queimar pneus");
    }

    public static void umDiaVamosVerOsFoguetoes() {
        System.out.println("Um dia vamos ver os foguetões");
    }

    public static void levantarVoo() {
        System.out.println("Levantar voo");
    }

    public static void aRasgarAsNuvens() {
        System.out.println("A rasgar as nuvens");
    }

    public static void rasgarOCeu() {
        System.out.println("Rasgar o céu");
        // Pausa curtíssima, não é problema.
        long fim = System.nanoTime() + 1 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }
}
