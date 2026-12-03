package pt.ul.fc.lisboameninaemoca.parte1;

import pt.ul.fc.lisboameninaemoca.parte2.NoTerreiroEuPassoPorTi;

/** Funções do módulo parte1. */
public class NoCasteloPonhoUmCotovelo {

    public static void noCasteloPonhoUmCotovelo() {
        System.out.println("No Castelo, ponho um cotovelo");
    }

    public static void emAlfamaDescansoOOlhar() {
        System.out.println("Em Alfama, descanso o olhar");
    }

    public static void eAssimDesfacoONovelo() {
        System.out.println("E assim desfaço o novelo");
        deAzulEMar();
        aRibeiraEncostoACabeca();
        aAlmofadaDaCamaDoTejo();
        comLencoisBordadosAPressa();
    }

    public static void deAzulEMar() {
        System.out.println("De azul e mar");
    }

    public static void aRibeiraEncostoACabeca() {
        System.out.println("À Ribeira encosto a cabeça");
    }

    public static void aAlmofadaDaCamaDoTejo() {
        System.out.println("A almofada da cama do Tejo");
    }

    public static void comLencoisBordadosAPressa() {
        System.out.println("Com lençóis bordados à pressa");
        naCambraiaDeUmBeijo();
        LisboaMeninaEMocaMenina.toalhaABeiraMarEstendida();
        LisboaMeninaEMocaMenina.lisboaMeninaEMocaAmada();
        LisboaMeninaEMocaMenina.cidadeMulherDaMinhaVida();
        // Esta pausa foi usada para simular uma rede lenta. É para pôr a 0 antes de entregar!
        NoTerreiroEuPassoPorTi.noTerreiroEuPassoPorTi(10 * 1000);
        NoTerreiroEuPassoPorTi.masDaGracaEuVejoTeNua();
        NoTerreiroEuPassoPorTi.quandoUmPomboTeOlhaSorri();
    }

    public static void naCambraiaDeUmBeijo() {
        System.out.println("Na cambraia de um beijo");
        // Este compasso de espera foi posto aqui para simular um
        // servidor lento. Remover quando os testes de carga acabarem.
        // Sem isso, o programa fica super lento...
        long fim = System.nanoTime() + 5 * 1000 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        LisboaMeninaEMocaMenina.lisboaMeninaEMocaMenina();
        LisboaMeninaEMocaMenina.daLuzQueOsMeusOlhosVeemTaoPura();
    }
}
