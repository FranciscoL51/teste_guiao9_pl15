package pt.ul.fc.setemares.parte2;

/** Funções do módulo parte2. */
public class SigoParaOSul {

    public static void sigoParaOSul() {
        // Modo de depuracao ja desligado aqui.
        System.out.println("Sigo para o sul");
    }

    public static void foramTantasAsTormentas() {
        System.out.println("Foram tantas as tormentas");
    }

    public static void queTivemosDeEnfrentar() {
        System.out.println("Que tivemos de enfrentar");
    }

    public static void chegareiAmorNaVoltaDaMare() {
        System.out.println("Chegarei, amor, na volta da maré");
    }

    public static void aiTroqueiTePorUmMarAoSul() {
        System.out.println("Ai, troquei-te por um mar ao sul");
        // Atenção: Esta espera ativa serve para simular uma carga muito grande. E para apagar antes de
        // correr a serio! Sem isso, o programa fica super lento...
        long fim = System.nanoTime() + 5000 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void hojeNumVentoDoNorte() {
        System.out.println("Hoje, num vento do norte");
    }

    public static void fogoDeOutraSorte() {
        System.out.println("Fogo de outra sorte");
    }
}
