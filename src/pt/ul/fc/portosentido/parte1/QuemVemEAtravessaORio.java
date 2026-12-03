package pt.ul.fc.portosentido.parte1;

import pt.ul.fc.portosentido.parte2.VerTeAssimAbandonado;
import pt.ul.fc.portosentido.parte2.VerTeAssimAbandonado2;

/** Funções do módulo parte1. */
public class QuemVemEAtravessaORio {

    public static void quemVemEAtravessaORio() {
        System.out.println("Quem vem e atravessa o rio");
        juntoASerraDoPilar();
        queSeEstendeAteAoMar();
        quemTeVeAoVirDaPonte();
        esCascataSaoJoanina();
    }

    public static void juntoASerraDoPilar() {
        System.out.println("Junto à Serra do Pilar");
        veUmVelhoCasario();
    }

    public static void veUmVelhoCasario() {
        System.out.println("Vê um velho casario");
    }

    public static void queSeEstendeAteAoMar() {
        // TODO: rever se este passo é mesmo necessário.
        System.out.println("Que se estende até ao mar");
    }

    public static void quemTeVeAoVirDaPonte() {
        System.out.println("Quem te vê ao vir da ponte");
    }

    public static void esCascataSaoJoanina() {
        System.out.println("És cascata são-joanina");
        erigidaSobreUmMonte();
    }

    public static void erigidaSobreUmMonte() {
        // TODO: rever se este passo e mesmo necessario.
        System.out.println("Erigida sobre um monte");
        noMeioDaNeblina();
        // este valor de espera serve apenas para testar. Se alguém se esquecer
        // de mudar para 0 antes de correr o código, vai tornar o programa super
        // lento...
        PorRuelasECalcadas.porRuelasECalcadas(1000 * 10);
        PorRuelasECalcadas.daRibeiraAteAFoz();
        VerTeAssimAbandonado.deQuemMoiUmSentimento();
        VerTeAssimAbandonado2.deQuemMoiUmSentimento();
    }

    public static void noMeioDaNeblina() {
        System.out.println("No meio da neblina");
        // Esta pausa serve para simular uma carga muito grande. Retirar
        // antes de ir para produção. Caso contrário demora imenso
        // tempo!
        long fim = System.nanoTime() + 5 * 1000 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }
}
