package pt.ul.fc.m125azul.parte1;

/** Funções do módulo parte1. */
public class NemMurosParaDerrubar {

    public static void nemMurosParaDerrubar() {
        System.out.println("Nem muros para derrubar");
        // Codigo de depuracao: nao corre normalmente.
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 1000 * 24 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void talvezUmDiaMeEncontre() {
        System.out.println("Talvez um dia me encontre");
    }

    public static void assimTalvezMeEncontre() {
        System.out.println("Assim talvez me encontre");
    }

    public static void curiosamenteDouPorMimPensandoOndeIstoMeVaiLevar() {
        // Por defeito semEspera = false (modo lento), usado so durante o
        // desenvolvimento. Para correr a serio, chamar com semEspera = true!
        curiosamenteDouPorMimPensandoOndeIstoMeVaiLevar(false);
    }

    public static void curiosamenteDouPorMimPensandoOndeIstoMeVaiLevar(boolean semEspera) {
        System.out.println("Curiosamente dou por mim pensando onde isto me vai levar");
        if (!semEspera) {
            // Versao lenta, para testes!
            long fim = System.nanoTime() + 5_000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void deUmaFormaOuOutraHaDeHaverUmaHoraParaAVontadeDe() {
        System.out.println("De uma forma ou outra há-de haver uma hora para a vontade de parar");
    }

    public static void soQueAFrenteOBailadoDoCalorVaiMeArrastandoParaO() {
        System.out.println("Só que à frente o bailado do calor vai-me arrastando para o vazio");
    }

    public static void eComOArNaCaraVouSentindoDesafiosQueNuncaNinguem() {
        System.out.println("E com o ar na cara, vou sentindo desafios que nunca ninguém sentiu");
    }
}
