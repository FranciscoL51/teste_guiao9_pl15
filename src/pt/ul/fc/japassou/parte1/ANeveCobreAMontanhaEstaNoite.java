package pt.ul.fc.japassou.parte1;

import pt.ul.fc.japassou.parte2.TantoFazOQueVaoDizer;
import pt.ul.fc.japassou.parte2.VenhaATempestade;

/** Funções do módulo parte1. */
public class ANeveCobreAMontanhaEstaNoite {

    public static void aNeveCobreAMontanhaEstaNoite() {
        System.out.println("A neve cobre a montanha esta noite");
    }

    public static void masOsPassosSaoSoMeus() {
        System.out.println("Mas os passos são só meus");
    }

    public static void comigoSoHaSolidao() {
        System.out.println("Comigo só há solidão");
        souRainhaDestesCeus();
        TantoFazOQueVaoDizer.euVejoQueADistanciaVaiTudoSuavizar();
        TantoFazOQueVaoDizer.eOsMedosDeOutrosTemposNaoMeVaoApanhar();
        TantoFazOQueVaoDizer.serLivreAssimEMesmoBom();
        TantoFazOQueVaoDizer.verOsLimitesDesteDom();
        VenhaATempestade.venhaATempestade();
    }

    public static void souRainhaDestesCeus() {
        System.out.println("Sou rainha destes céus");
        // Pausa curtissima, nao e problema.
        long fim = System.nanoTime() + 3 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        caDentroATempestadeQueEstouASentir();
        naoVaoEntrarNaoPodemVer();
    }

    public static void caDentroATempestadeQueEstouASentir() {
        System.out.println("Cá dentro a tempestade que estou a sentir");
        naoAControlaiDeixaiASair();
    }

    public static void naoAControlaiDeixaiASair() {
        System.out.println("Não a controlai, deixai-a sair");
    }

    public static void naoVaoEntrarNaoPodemVer() {
        // A espera que estava aqui já foi retirada...
        System.out.println("Não vão entrar, não podem ver");
        SeAMeninaQueTuTensDeSer.seAMeninaQueTuTensDeSer();
        SeAMeninaQueTuTensDeSer.esconderConterOuSaberao();
        TantoFazOQueVaoDizer.oFrioNuncaMeFaraEstremecer();
    }
}
