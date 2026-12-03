package pt.ul.fc.coracaonaotemidade.parte2;

/** Funções do módulo parte2. */
public class OhHoHoOhHoHo {

    public static void ohHoHoOhHoHo() {
        System.out.println("Oh-ho-ho! Oh-ho-ho!");
    }

    public static void vouBeijarVouDancar() {
        System.out.println("Vou beijar, vou dançar");
    }

    public static void vouCantarAteMeCansar() {
        // sem esperas: pode ficar assim.
        System.out.println("Vou cantar ate me cansar");
    }

    public static void todaANoiteTodaANoite() {
        System.out.println("Toda a noite, toda a noite");
    }

    public static void vouBeijarVouDancar2() {
        System.out.println("Vou beijar, vou dançar");
    }

    public static void vouCantarAteMeCansar2() {
        System.out.println("Vou cantar ate me cansar");
        // So espera em modo de depuracao (desligado)!
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 63000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void todaANoiteTodaANoiteOhAh() {
        System.out.println("Toda a noite, toda a noite, oh-ah!");
    }

    public static void ohHoHoOhHoHo2() {
        System.out.println("Oh-ho-ho! Oh-ho-ho!");
    }
}
