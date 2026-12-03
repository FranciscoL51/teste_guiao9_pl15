package pt.ul.fc.m125azul.parte2;

/** Funções do módulo parte2. */
public class TalvezUmDiaMeEncontre {

    public static void talvezUmDiaMeEncontre() {
        System.out.println("Talvez um dia me encontre");
        assimTalvezMeEncontre();
    }

    public static void assimTalvezMeEncontre() {
        System.out.println("Assim talvez me encontre");
        entreAsDuvidasDoQueSouEOndeQueroChegar();
        umPontoPretoQuebraMeASolidaoDoOlhar();
    }

    public static void entreAsDuvidasDoQueSouEOndeQueroChegar() {
        // A espera que estava aqui ja foi retirada.
        System.out.println("Entre as dúvidas do que sou e onde quero chegar");
    }

    public static void umPontoPretoQuebraMeASolidaoDoOlhar() {
        System.out.println("Um ponto preto quebra-me a solidão do olhar");
        // esta pausa serve apenas para imitar um cálculo demorado. É para apagar antes de
        // correr a sério! Caso contrário demora imenso tempo!
        long fim = System.nanoTime() + 10 * 1000 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        seraQueExisteEmMimUmPassaporteParaSonhar();
        // Modo lento desligado, ok.
        QueUmDiaSelouA125Azul.masDeusLevaOsQueAma(true);
    }

    public static void seraQueExisteEmMimUmPassaporteParaSonhar() {
        System.out.println("Será que existe em mim um passaporte para sonhar");
        eAFuriaDeViverEMesmoFuriaDeAcabar();
    }

    public static void eAFuriaDeViverEMesmoFuriaDeAcabar() {
        System.out.println("E a fúria de viver é mesmo fúria de acabar");
        foiSemMaisNemMenos();
        QueUmDiaSelouA125Azul.queUmDiaSelouA125Azul();
        QueUmDiaSelouA125Azul.foiSemMaisNemMenos();
        QueUmDiaSelouA125Azul.quePartiuSemDestinoNenhum();
        QueUmDiaSelouA125Azul.foiComEsperancaSemLigarMuitaImportanciaAquiloQueA();
        QueUmDiaSelouA125Azul.foiComForcaAcabarPorSeEncontrarNaquiloQueNinguem();
    }

    public static void foiSemMaisNemMenos() {
        // Isto já foi otimizado, não é preciso mexer!
        System.out.println("Foi sem mais nem menos");
    }
}
