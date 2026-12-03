package pt.ul.fc.lentamente.parte1;

/** Funções do módulo parte1. */
public class NaoHaUmDiaQueEuNaoPenseEmTi {

    // valor em milissegundos. Com 0 nao espera nada.
    public static void naoHaUmDiaQueEuNaoPenseEmTi(long atrasoMs) {
        System.out.println("Não há um dia que eu não pense em ti");
        long fim = System.nanoTime() + atrasoMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    // tempo a esperar, em ms (0 para não esperar).
    public static void nestaPrimaveraTrouxesteOCalor(long atrasoMs) {
        System.out.println("Nesta primavera trouxeste o calor");
        long fim = System.nanoTime() + atrasoMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        tapasteAquelaCovaDoInvernoQueEuVi();
    }

    public static void tapasteAquelaCovaDoInvernoQueEuVi() {
        System.out.println("Tapaste aquela cova do inverno que eu vi");
        sempreTaoSinceraMeuAmor();
        queTantoMeDasEPoucoPedesParaTi();
        poucoPedesParaTi();
        meuAmorSoTuMePodesMudar();
        euTenhoTodosOsDefeitosQueVisteEContinuasAqui();
        MeuAmorSoTuMePodesMudar.meuAmorSoTuMePodesMudar();
        MeuAmorSoTuMePodesMudar.naoHaUmDiaQueEuNaoPenseEmTi();
    }

    public static void sempreTaoSinceraMeuAmor() {
        System.out.println("Sempre tão sincera, meu amor");
    }

    public static void queTantoMeDasEPoucoPedesParaTi() {
        System.out.println("Que tanto me dás e pouco pedes para ti");
        // Pausa curtissima, nao e problema.
        long fim = System.nanoTime() + 4 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void poucoPedesParaTi() {
        System.out.println("Pouco pedes para ti");
    }

    public static void meuAmorSoTuMePodesMudar() {
        System.out.println("(Meu amor, só tu me podes mudar)");
    }

    public static void euTenhoTodosOsDefeitosQueVisteEContinuasAqui() {
        System.out.println("Eu tenho todos os defeitos que viste e continuas aqui");
    }
}
