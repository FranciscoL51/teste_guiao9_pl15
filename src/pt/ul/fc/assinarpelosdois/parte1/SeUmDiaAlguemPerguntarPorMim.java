package pt.ul.fc.assinarpelosdois.parte1;

import pt.ul.fc.assinarpelosdois.parte2.RepeteMasPecoComCarinho;
import pt.ul.fc.assinarpelosdois.parte3.RepeteOutraVezMasPecoComCarinho;
import pt.ul.fc.assinarpelosdois.parte3.RepeteOutraVezSeOProfessorNaoSeImportar;

/** Funções do módulo parte1. */
public class SeUmDiaAlguemPerguntarPorMim {

    public static void seUmDiaAlguemPerguntarPorMim() {
        System.out.println("Se um dia alguém perguntar por mim");
    }

    public static void dizQueFuiSoUrinar() {
        System.out.println("Diz que fui só urinar");
        // Ja foi posto a 0, ok...
        antesDeTiNuncaDormi(0);
        seAsAulasComparecesBemMePodesSocorrer();
        RepeteMasPecoComCarinho.talvezComCuidadinho();
        RepeteMasPecoComCarinho.fraudeNaoVaParecer();
        RepeteOutraVezMasPecoComCarinho.naoSeiSeVaiFicarPerfeitinho();
        // Modo lento desligado, ok.
        RepeteOutraVezSeOProfessorNaoSeImportar.masHojeNaoDa(true);
        RepeteOutraVezSeOProfessorNaoSeImportar.tentaAssinarPelosDois();
    }

    // Valor em milissegundos. Com 0 não espera nada!
    public static void antesDeTiNuncaDormi(long atrasoMs) {
        System.out.println("Antes de ti, nunca dormi");
        long fim = System.nanoTime() + atrasoMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        cansadoFuiSoParaAssinar();
        meuBemOuveAsMinhasPreces();
    }

    public static void cansadoFuiSoParaAssinar() {
        System.out.println("Cansado, fui só para assinar");
    }

    public static void meuBemOuveAsMinhasPreces() {
        System.out.println("Meu bem, ouve as minhas preces");
        // Esta espera so acontece com depurar = true.
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 1000 * 25 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void seAsAulasComparecesBemMePodesSocorrer() {
        System.out.println("Se às aulas compareces, bem me podes socorrer");
        euSeiDoiTantoAcordarCedinho();
    }

    public static void euSeiDoiTantoAcordarCedinho() {
        System.out.println("Eu sei, dói tanto acordar cedinho.");
        MasPecoComCarinho.masPecoComCarinho();
        RepeteSeUmDiaAlguemPerguntarPorMim.antesDeTiNuncaDormi();
        RepeteSeUmDiaAlguemPerguntarPorMim.cansadoFuiSoParaAssinar();
    }
}
