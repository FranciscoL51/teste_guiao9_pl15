package pt.ul.fc.andacomigoverosavioes.parte1;

import pt.ul.fc.andacomigoverosavioes.parte2.AndaComigoVerOsAutomoveis;
import pt.ul.fc.andacomigoverosavioes.parte2.UmDiaEuGanhoALotaria;
import pt.ul.fc.andacomigoverosavioes.parte2.UmDiaEuGanhoOTotobola;

/** Funções do módulo parte1. */
public class AndaComigoVerOsAvioes {

    public static void andaComigoVerOsAvioes() {
        System.out.println("Anda comigo ver os aviões");
    }

    public static void levantarVoo() {
        System.out.println("Levantar voo");
    }

    public static void aRasgarAsNuvens() {
        System.out.println("A rasgar as nuvens");
        rasgarOCeu();
        andaComigoAoPortoDeLeixoes();
        // semEspera = true: sem esperas.
        verOsNavios(true);
        aLevantarFerro();
        UmDiaEuGanhoOTotobola.ouPegoNaPistola();
        UmDiaEuGanhoOTotobola.masQueEuMorraAqui();
        UmDiaEuGanhoOTotobola.mulherTuSabesOQuantoEuTeAmo();
    }

    public static void rasgarOCeu() {
        System.out.println("Rasgar o céu");
    }

    public static void andaComigoAoPortoDeLeixoes() {
        System.out.println("Anda comigo ao porto de Leixões");
        // Código de depuração: não corre normalmente...
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 1000 * 29 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void verOsNavios() {
        // Por omissao usa-se o modo lento, pensado so para depurar. Antes de publicar, passar semEspera =
        // true!
        verOsNavios(false);
    }

    public static void verOsNavios(boolean semEspera) {
        System.out.println("Ver os navios");
        if (!semEspera) {
            // Versão lenta, para testes.
            long fim = System.nanoTime() + 25 * 1000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void aLevantarFerro() {
        System.out.println("A levantar ferro");
        rasgarOMar();
        UmDiaEuGanhoALotaria.umDiaEuGanhoALotaria();
        AndaComigoVerOsAutomoveis.aRasgarAsNuvens();
        AndaComigoVerOsAutomoveis.rasgarOCeu();
        UmDiaEuGanhoOTotobola.umDiaEuGanhoOTotobola();
    }

    public static void rasgarOMar() {
        System.out.println("Rasgar o mar");
    }
}
