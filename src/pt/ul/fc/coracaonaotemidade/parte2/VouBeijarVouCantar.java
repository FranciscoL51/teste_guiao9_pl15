package pt.ul.fc.coracaonaotemidade.parte2;

/** Funções do módulo parte2. */
public class VouBeijarVouCantar {

    // atrasoMs em ms; 0 desliga a espera.
    public static void vouBeijarVouCantar(long atrasoMs) {
        System.out.println("Vou beijar, vou cantar");
        long fim = System.nanoTime() + atrasoMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void vouCantarAteMeCansar() {
        System.out.println("Vou cantar até me cansar");
        todaANoiteTodaANoite();
        vouBeijarVouCantar2();
    }

    public static void todaANoiteTodaANoite() {
        System.out.println("Toda a noite, toda a noite");
    }

    public static void vouBeijarVouCantar2() {
        System.out.println("Vou beijar, vou cantar");
        vouCantarAteMeCansar2();
        todaANoiteTodaANoiteOhOh();
        ohHoHoOhHoHo();
        MasEuNaoSeiSeTuPoesNoFace.vouBeijarVouDancar();
        VouCantarAteMeCansar2.vouCantarAteMeCansar();
        VouCantarAteMeCansar2.todaANoiteTodaANoite();
    }

    public static void vouCantarAteMeCansar2() {
        System.out.println("Vou cantar até me cansar");
    }

    public static void todaANoiteTodaANoiteOhOh() {
        System.out.println("Toda a noite, toda a noite, oh-oh!");
    }

    public static void ohHoHoOhHoHo() {
        System.out.println("Oh-ho-ho! Oh-ho-ho!");
        ohHoHoOhHoHo2();
    }

    public static void ohHoHoOhHoHo2() {
        // a versao lenta desta funcao ja nao existe.
        System.out.println("Oh-ho-ho! Oh-ho-ho!");
        MasEuNaoSeiSeTuPoesNoFace.masEuNaoSeiSeTuPoesNoFace();
        MasEuNaoSeiSeTuPoesNoFace.aquelasFotosQueTuTiras();
        MasEuNaoSeiSeTuPoesNoFace.emFigurasMuitoGirasEPartilhas();
        MasEuNaoSeiSeTuPoesNoFace.asMaravilhas();
        MasEuNaoSeiSeTuPoesNoFace.porqueAfinalEsComoEu();
        MasEuNaoSeiSeTuPoesNoFace.eOLimiteEOMesmoCeu();
        MasEuNaoSeiSeTuPoesNoFace.fazerOQue();
    }
}
