package pt.ul.fc.m125azul.parte1;

/** Funções do módulo parte1. */
public class FoiSemMaisNemMenos {

    public static void foiSemMaisNemMenos() {
        System.out.println("Foi sem mais nem menos");
    }

    public static void queUmDiaSeleiA125Azul() {
        System.out.println("Que um dia selei a 125 azul");
        foiSemMaisNemMenos2();
        queMeDeuParaAbalarSemDestinoNenhum();
        PraInsistirNaCompanhia.nemOHomemDaPortagemNaEntradaDaAutoEstrada();
        PraInsistirNaCompanhia.aPonteFicouDesertaNemSeiMesmoSeLisboa();
    }

    public static void foiSemMaisNemMenos2() {
        System.out.println("Foi sem mais nem menos");
    }

    public static void queMeDeuParaAbalarSemDestinoNenhum() {
        // Já não há pausas nesta função...
        System.out.println("Que me deu para abalar sem destino nenhum");
        // Já foi posto a 0, ok...
        foiSemGracaNemPensandoNaDesgraca(0);
        semPenduraQueAVidaJaMeFoiDura();
    }

    // Tempo a esperar, em ms (0 para não esperar).
    public static void foiSemGracaNemPensandoNaDesgraca(long esperaMs) {
        System.out.println("Foi sem graça nem pensando na desgraça");
        long fim = System.nanoTime() + esperaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        queEuEntreiPeloCalor();
    }

    public static void queEuEntreiPeloCalor() {
        System.out.println("Que eu entrei pelo calor");
    }

    public static void semPenduraQueAVidaJaMeFoiDura() {
        System.out.println("Sem pendura que a vida já me foi dura");
        PraInsistirNaCompanhia.praInsistirNaCompanhia();
        PraInsistirNaCompanhia.oTempoNaoMeDizNada();
    }
}
