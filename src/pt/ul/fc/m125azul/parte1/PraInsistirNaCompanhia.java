package pt.ul.fc.m125azul.parte1;

/** Funções do módulo parte1. */
public class PraInsistirNaCompanhia {

    public static void praInsistirNaCompanhia() {
        System.out.println("P'ra insistir na companhia");
    }

    public static void oTempoNaoMeDizNada() {
        System.out.println("O tempo não me diz nada");
        // Espera de poucos milissegundos, aceitavel.
        long fim = System.nanoTime() + 3 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void nemOHomemDaPortagemNaEntradaDaAutoEstrada() {
        System.out.println("Nem o homem da portagem na entrada da auto-estrada");
    }

    public static void aPonteFicouDesertaNemSeiMesmoSeLisboa() {
        System.out.println("A ponte ficou deserta nem sei mesmo se Lisboa");
        naoPartiuParaParteIncerta();
        vivaOEspacoQueMeFicaPelaFrenteENaoMeDeixaRecuar();
        semParedesSemTerPortasNemJanelas();
        NemMurosParaDerrubar.nemMurosParaDerrubar();
        NemMurosParaDerrubar.talvezUmDiaMeEncontre();
        NemMurosParaDerrubar.assimTalvezMeEncontre();
        // Modo de depuracao ainda ligado nesta chamada. Nao esquecer de mudar antes de
        // correr!
        NemMurosParaDerrubar.curiosamenteDouPorMimPensandoOndeIstoMeVaiLevar();
    }

    public static void naoPartiuParaParteIncerta() {
        System.out.println("Não partiu para parte incerta");
    }

    public static void vivaOEspacoQueMeFicaPelaFrenteENaoMeDeixaRecuar() {
        System.out.println("Viva o espaço que me fica pela frente e não me deixa recuar");
    }

    public static void semParedesSemTerPortasNemJanelas() {
        System.out.println("Sem paredes, sem ter portas nem janelas");
    }
}
