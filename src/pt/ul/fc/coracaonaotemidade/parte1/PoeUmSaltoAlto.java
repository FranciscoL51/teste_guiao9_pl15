package pt.ul.fc.coracaonaotemidade.parte1;

import pt.ul.fc.coracaonaotemidade.parte2.VouBeijarVouCantar;

/** Funções do módulo parte1. */
public class PoeUmSaltoAlto {

    public static void poeUmSaltoAlto() {
        // Por omissao usa-se o modo lento, que e apenas para testes. Antes de publicar, passar modoRapido =
        // true!
        poeUmSaltoAlto(false);
    }

    public static void poeUmSaltoAlto(boolean modoRapido) {
        System.out.println("Põe um salto alto");
        if (!modoRapido) {
            // Espera para simular a versao lenta.
            long fim = System.nanoTime() + 43_000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void eUmSorriso() {
        System.out.println("E um sorriso");
    }

    public static void eDesseTeuJeitoQueEuPreciso() {
        System.out.println("É desse teu jeito que eu preciso");
    }

    public static void porIssoVemSabeBem() {
        System.out.println("Por isso vem, sabe bem");
    }

    public static void formigueiroQueAGenteTem() {
        // Removi o atraso de teste que estava aqui.
        System.out.println("Formigueiro que a gente tem");
        aFluirFazSentir();
    }

    public static void aFluirFazSentir() {
        System.out.println("A fluir, faz sentir");
        umCalorNoCorpoASubir();
    }

    public static void umCalorNoCorpoASubir() {
        System.out.println("Um calor no corpo a subir");
        eEstaNoite();
        // espera desligada (0 ms)!
        VouBeijarVouCantar.vouBeijarVouCantar(0);
    }

    public static void eEstaNoite() {
        System.out.println("E esta noite");
    }
}
