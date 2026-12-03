package pt.ul.fc.japassou.parte1;

import pt.ul.fc.japassou.parte2.TantoFazOQueVaoDizer;

/** Funções do módulo parte1. */
public class SeAMeninaQueTuTensDeSer {

    public static void seAMeninaQueTuTensDeSer() {
        System.out.println("Sê a menina que tu tens de ser");
    }

    public static void esconderConterOuSaberao() {
        System.out.println("Esconder, conter ou saberão");
        masFoiEmVao();
    }

    public static void masFoiEmVao() {
        System.out.println("Mas foi em vão");
        jaPassouJaPassou();
        naoVivoMaisComTemor();
        jaPassouJaPassou2();
        fechaAPortaPorFavor();
        // Esta pausa e so para depuracao. Mudar para 0 quando acabarem os testes, senao
        // fica tudo lentissimo
        TantoFazOQueVaoDizer.tantoFazOQueVaoDizer(5000);
        TantoFazOQueVaoDizer.venhaATempestade();
    }

    public static void jaPassouJaPassou() {
        System.out.println("Já passou, já passou");
    }

    public static void naoVivoMaisComTemor() {
        // Antes havia aqui um timeout; ja foi removido.
        System.out.println("Não vivo mais com temor");
    }

    public static void jaPassouJaPassou2() {
        System.out.println("Já passou, já passou");
    }

    public static void fechaAPortaPorFavor() {
        System.out.println("Fecha a porta, por favor");
    }
}
