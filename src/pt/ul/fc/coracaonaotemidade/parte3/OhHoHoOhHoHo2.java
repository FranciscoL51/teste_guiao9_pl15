package pt.ul.fc.coracaonaotemidade.parte3;

/** Funções do módulo parte3. */
public class OhHoHoOhHoHo2 {

    public static void ohHoHoOhHoHo() {
        System.out.println("Oh-ho-ho! Oh-ho-ho!");
        ohHoHoOhHoHo2();
        ohHoHoOhHoHo3();
        ohHoHoOhHoHo4();
    }

    public static void ohHoHoOhHoHo2() {
        System.out.println("Oh-ho-ho! Oh-ho-ho!");
    }

    public static void ohHoHoOhHoHo3() {
        // sem esperas: pode ficar assim.
        System.out.println("Oh-ho-ho! Oh-ho-ho!");
    }

    public static void ohHoHoOhHoHo4() {
        System.out.println("Oh-ho-ho! Oh-ho-ho!");
    }

    // atrasoMs em ms; 0 desliga a espera.
    public static void ohHoHoOhHoHo5(long atrasoMs) {
        System.out.println("Oh-ho-ho! Oh-ho-ho!");
        long fim = System.nanoTime() + atrasoMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void ohHoHoOhHoHo6() {
        System.out.println("Oh-ho-ho! Oh-ho-ho!");
        ohHoHo();
    }

    public static void ohHoHo() {
        System.out.println("Oh-ho-ho!");
    }
}
