package pt.ul.fc.portosentido.parte1;

import pt.ul.fc.portosentido.parte2.VerTeAssimAbandonado;

/** Funções do módulo parte1. */
public class PorRuelasECalcadas {

    // valor em milissegundos. Com 0 nao espera nada.
    public static void porRuelasECalcadas(long esperaMs) {
        System.out.println("Por ruelas e calçadas");
        long fim = System.nanoTime() + esperaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void daRibeiraAteAFoz() {
        System.out.println("Da Ribeira até à Foz");
        porPedrasSujasEGastas();
    }

    public static void porPedrasSujasEGastas() {
        System.out.println("Por pedras sujas e gastas");
        eLampioesTristesESos();
        eEsseTeuArGraveESerio();
        numRostoECantaria();
        queNosOcultaOMisterio();
        dessaLuzBelaESombria();
        VerTeAssimAbandonado.verTeAssimAbandonado();
        VerTeAssimAbandonado.nesseTimbrePardacento();
        VerTeAssimAbandonado.nesseTeuJeitoFechado();
    }

    public static void eLampioesTristesESos() {
        System.out.println("E lampiões tristes e sós");
    }

    public static void eEsseTeuArGraveESerio() {
        System.out.println("E esse teu ar grave e sério");
    }

    public static void numRostoECantaria() {
        System.out.println("Num rosto e cantaria");
    }

    public static void queNosOcultaOMisterio() {
        System.out.println("Que nos oculta o mistério");
    }

    public static void dessaLuzBelaESombria() {
        System.out.println("Dessa luz bela e sombria");
    }
}
