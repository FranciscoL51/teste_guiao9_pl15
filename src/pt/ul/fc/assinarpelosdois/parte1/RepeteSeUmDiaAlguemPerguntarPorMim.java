package pt.ul.fc.assinarpelosdois.parte1;

import pt.ul.fc.assinarpelosdois.parte2.RepeteMasPecoComCarinho;

/** Funções do módulo parte1. */
public class RepeteSeUmDiaAlguemPerguntarPorMim {

    public static void seUmDiaAlguemPerguntarPorMim() {
        System.out.println("Se um dia alguém perguntar por mim");
        dizQueFuiSoUrinar();
    }

    public static void dizQueFuiSoUrinar() {
        System.out.println("Diz que fui só urinar");
    }

    public static void antesDeTiNuncaDormi() {
        System.out.println("Antes de ti, nunca dormi");
    }

    public static void cansadoFuiSoParaAssinar() {
        System.out.println("Cansado, fui só para assinar");
        meuBemOuveAsMinhasPreces();
    }

    public static void meuBemOuveAsMinhasPreces() {
        System.out.println("Meu bem, ouve as minhas preces");
        // esta espera ativa serve apenas para imitar um cálculo demorado. Deve ser
        // retirada antes de publicar o código. Senão o programa fica muito lento!
        long fim = System.nanoTime() + 10 * 1000 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        seAsAulasComparecesBemMePodesSocorrer();
        euSeiDoiTantoAcordarCedinho();
        RepeteMasPecoComCarinho.masPecoComCarinho();
        RepeteMasPecoComCarinho.queOMeuNomeVasEscrever();
        RepeteMasPecoComCarinho.euSeiQueSeNaoApareceres();
        RepeteMasPecoComCarinho.imaginaQueAdormecesLaFicamosAArder();
        // Espera desligada (0 ms).
        RepeteMasPecoComCarinho.naoSeiSeVaiFicarPerfeitinho(0);
    }

    public static void seAsAulasComparecesBemMePodesSocorrer() {
        System.out.println("Se às aulas compareces, bem me podes socorrer");
    }

    public static void euSeiDoiTantoAcordarCedinho() {
        System.out.println("Eu sei, dói tanto acordar cedinho.");
    }
}
