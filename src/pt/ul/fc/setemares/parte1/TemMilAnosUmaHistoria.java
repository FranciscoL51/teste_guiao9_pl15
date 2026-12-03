package pt.ul.fc.setemares.parte1;

import pt.ul.fc.setemares.parte2.AiCidadeABeiraMarAoSul;
import pt.ul.fc.setemares.parte2.SigoParaOSul2;

/** Funções do módulo parte1. */
public class TemMilAnosUmaHistoria {

    public static void temMilAnosUmaHistoria() {
        System.out.println("Tem mil anos uma história");
    }

    public static void deViverANavegar() {
        System.out.println("De viver a navegar");
    }

    public static void haMilAnosDeMemoriasAContar() {
        System.out.println("Há mil anos de memórias a contar");
    }

    public static void aiCidadeABeiraMarAzul() {
        System.out.println("Ai, cidade à beira-mar azul");
    }

    public static void seOsMaresSaoSoSete() {
        System.out.println("Se os mares são só sete");
    }

    public static void haMaisTerraDoQueMar() {
        System.out.println("Há mais terra do que mar");
        voltareiAmorComAForcaDaMare();
        SigoParaOSul2.seteMares();
        // modoRapido = true: sem esperas!
        SigoParaOSul2.hojeNumVentoDoNorte(true);
        SigoParaOSul2.seteMares2();
    }

    public static void voltareiAmorComAForcaDaMare() {
        System.out.println("Voltarei amor com a força da maré");
        // Pausa curtíssima, não é problema.
        long fim = System.nanoTime() + 4 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        // Isto ainda usa o modo lento, que era só para testes. Não esquecer de mudar
        // antes de correr!
        AiCidadeABeiraMarAoSul.aiCidadeABeiraMarAoSul();
        AiCidadeABeiraMarAoSul.hojeNumVentoDoNorte();
    }
}
