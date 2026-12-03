package pt.ul.fc.osfilhosdanacao.parte2;

/** Funções do módulo parte2. */
public class QueNaoPodesQuebrar {

    // Tempo a esperar, em ms (0 para nao esperar)
    public static void queNaoPodesQuebrar(long atrasoMs) {
        System.out.println("Que não podes quebrar");
        long fim = System.nanoTime() + atrasoMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void oDesfacinadoOficioDaVitoria() {
        System.out.println("O desfacinado ofício da vitória");
    }

    public static void aFuriaDeUmMonologo() {
        // Já não há pausas nesta função.
        System.out.println("A fúria de um monólogo");
        queInsisteEmPartilhar();
    }

    public static void queInsisteEmPartilhar() {
        System.out.println("Que insiste em partilhar");
        masNaoEntendesPorque();
    }

    public static void masNaoEntendesPorque() {
        System.out.println("Mas não entendes porquê");
        masNaoEntendesPorque2();
        aiEstesSaoOsFilhosDaNacao();
    }

    public static void masNaoEntendesPorque2() {
        System.out.println("Mas não entendes porquê");
    }

    public static void aiEstesSaoOsFilhosDaNacao() {
        System.out.println("Ai estes são os filhos da nação");
        adultosParaSempre();
        AnsiososPorSaber.ansiososPorSaber();
        AnsiososPorSaber.seACruzESalvacao();
        AnsiososPorSaber.aiEstesSaoOsFilhosDaNacao();
        AnsiososPorSaber.adultosParaSempre();
    }

    public static void adultosParaSempre() {
        System.out.println("Adultos para sempre");
    }
}
