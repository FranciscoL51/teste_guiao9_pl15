package pt.ul.fc.coracaonaotemidade.parte2;

import pt.ul.fc.coracaonaotemidade.parte3.OhHoHoOhHoHo2;

/** Funções do módulo parte2. */
public class VouCantarAteMeCansar2 {

    public static void vouCantarAteMeCansar() {
        System.out.println("Vou cantar ate me cansar");
    }

    public static void todaANoiteTodaANoite() {
        System.out.println("Toda a noite, toda a noite");
        vouBeijarVouDancar();
        vouCantarAteMeCansar2();
        OhHoHoOhHoHo2.ohHoHoOhHoHo();
        // Atraso de teste já retirado (0).
        OhHoHoOhHoHo2.ohHoHoOhHoHo5(0);
    }

    public static void vouBeijarVouDancar() {
        System.out.println("Vou beijar, vou dançar");
    }

    public static void vouCantarAteMeCansar2() {
        System.out.println("Vou cantar ate me cansar");
        todaANoiteTodaANoiteOhOh();
        ohHoHoOhHoHo();
        ohHoHoOhHoHo2();
        // atraso de teste ja retirado (0).
        ohHoHoOhHoHo3(0);
        OhHoHoOhHoHo.ohHoHoOhHoHo();
        OhHoHoOhHoHo.vouBeijarVouDancar();
        OhHoHoOhHoHo.vouCantarAteMeCansar();
        OhHoHoOhHoHo.todaANoiteTodaANoite();
        OhHoHoOhHoHo.vouBeijarVouDancar2();
        OhHoHoOhHoHo.vouCantarAteMeCansar2();
        OhHoHoOhHoHo.todaANoiteTodaANoiteOhAh();
        OhHoHoOhHoHo.ohHoHoOhHoHo2();
    }

    public static void todaANoiteTodaANoiteOhOh() {
        System.out.println("Toda a noite, toda a noite, oh-oh!");
    }

    public static void ohHoHoOhHoHo() {
        System.out.println("Oh-ho-ho! Oh-ho-ho!");
    }

    public static void ohHoHoOhHoHo2() {
        System.out.println("Oh-ho-ho! Oh-ho-ho!");
    }

    // atrasoMs: tempo de espera em milissegundos (0 = sem espera)
    public static void ohHoHoOhHoHo3(long atrasoMs) {
        System.out.println("Oh-ho-ho! Oh-ho-ho!");
        long fim = System.nanoTime() + atrasoMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }
}
