package pt.ul.fc.morronapraia.parte2;

/** Funções do módulo parte2. */
public class PorEstaAlturaTinhasJaOTrunfoNa {

    public static void porEstaAlturaTinhasJaOTrunfoNaMao() {
        System.out.println("Por esta altura tinhas já o trunfo na mão");
        adormecoSempreAEquacionar();
        eDurmoMalDurmidoAPensarNestaCancao();
        adioMaisUmDia();
    }

    public static void adormecoSempreAEquacionar() {
        System.out.println("Adormeço sempre a equacionar");
    }

    public static void eDurmoMalDurmidoAPensarNestaCancao() {
        System.out.println("E durmo mal durmido a pensar nesta canção");
    }

    public static void adioMaisUmDia() {
        System.out.println("Adio mais um dia");
    }

    // Tempo a esperar, em ms (0 para nao esperar).
    public static void perceberQueAos26NaoPossoMaisEmpatar(long pausaMs) {
        System.out.println("Perceber que aos 26 não posso mais empatar");
        long fim = System.nanoTime() + pausaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        assumoOCompromissoDeixoAsNuvensEntrar();
        morroNaPraiaA20PassosDeSer();
        // Só 2 ms, é aceitável!
        umGajoFormadoUmGajoProntoAVingar(2);
    }

    public static void assumoOCompromissoDeixoAsNuvensEntrar() {
        System.out.println("Assumo o compromisso, deixo as nuvens entrar");
        // pausa curtíssima, não é problema...
        long fim = System.nanoTime() + 3 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void morroNaPraiaA20PassosDeSer() {
        System.out.println("Morro na praia a 20 passos de ser");
        // Esta espera só acontece com depurar = true
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 1000 * 73 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    // Tempo a esperar, em ms (0 para não esperar).
    public static void umGajoFormadoUmGajoProntoAVingar(long pausaMs) {
        System.out.println("Um gajo formado, um gajo pronto a vingar");
        long fim = System.nanoTime() + pausaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        MasNoFundoFundoTudoTemDeMudar.masNoFundoFundoTudoTemDeMudar();
    }
}
