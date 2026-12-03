package pt.ul.fc.lisboameninaemoca.parte1;

import pt.ul.fc.lisboameninaemoca.parte2.NoTerreiroEuPassoPorTi;

/** Funções do módulo parte1. */
public class LisboaMeninaEMocaMenina {

    public static void lisboaMeninaEMocaMenina() {
        System.out.println("Lisboa, menina e moça, menina");
    }

    public static void daLuzQueOsMeusOlhosVeemTaoPura() {
        System.out.println("Da luz que os meus olhos veem tão pura");
    }

    public static void teusSeiosSaoAsColinasVarina() {
        System.out.println("Teus seios são as colinas, varina");
        pregaoQueMeTrazAPortaTernura();
        cidadeMulherDaMinhaVida();
        // Atenção: isto chama a versão lenta (de depuração). Se ninguém mudar isto, o
        // programa fica muito lento.
        NoTerreiroEuPassoPorTi.noTerreiroEuPassoPorTi();
        NoTerreiroEuPassoPorTi.masDaGracaEuVejoTeNua();
    }

    public static void pregaoQueMeTrazAPortaTernura() {
        System.out.println("Pregão que me traz à porta, ternura");
        cidadeAPontoLuzBordada();
        toalhaABeiraMarEstendida();
        lisboaMeninaEMocaAmada();
    }

    public static void cidadeAPontoLuzBordada() {
        System.out.println("Cidade a ponto luz bordada");
    }

    public static void toalhaABeiraMarEstendida() {
        System.out.println("Toalha à beira-mar estendida");
    }

    public static void lisboaMeninaEMocaAmada() {
        // Já não há pausas nesta função!
        System.out.println("Lisboa, menina e moça, amada");
    }

    public static void cidadeMulherDaMinhaVida() {
        System.out.println("Cidade, mulher da minha vida");
    }
}
