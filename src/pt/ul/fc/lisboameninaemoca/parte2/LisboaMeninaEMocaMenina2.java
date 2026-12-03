package pt.ul.fc.lisboameninaemoca.parte2;

/** Funções do módulo parte2. */
public class LisboaMeninaEMocaMenina2 {

    public static void lisboaMeninaEMocaMenina() {
        System.out.println("Lisboa, menina e moça, menina");
        daLuzQueOsMeusOlhosVeemTaoPura();
    }

    public static void daLuzQueOsMeusOlhosVeemTaoPura() {
        System.out.println("Da luz que os meus olhos veem tão pura");
    }

    public static void teusSeiosSaoAsColinasVarina() {
        System.out.println("Teus seios são as colinas, varina");
    }

    public static void pregaoQueMeTrazAPortaTernura() {
        System.out.println("Pregão que me traz à porta, ternura");
        cidadeAPontoLuzBordada();
    }

    public static void cidadeAPontoLuzBordada() {
        System.out.println("Cidade a ponto luz bordada");
        toalhaABeiraMarEstendida();
        lisboaMeninaEMocaAmada();
    }

    public static void toalhaABeiraMarEstendida() {
        System.out.println("Toalha à beira-mar estendida");
    }

    public static void lisboaMeninaEMocaAmada() {
        System.out.println("Lisboa, menina e moça, amada");
        cidadeMulherDaMinhaVida();
    }

    public static void cidadeMulherDaMinhaVida() {
        // Já não há pausas nesta função!
        System.out.println("Cidade, mulher da minha vida");
        // Esta pausa e so para depuracao. Se alguem se esquecer de mudar para 0 antes de correr o
        // codigo, vai tornar o programa super lento...
        LisboaNoMeuAmorDeitada.lisboaNoMeuAmorDeitada(5_000);
        LisboaNoMeuAmorDeitada.lisboaMeninaEMocaAmada();
        LisboaNoMeuAmorDeitada.cidadeMulherDaMinhaVida();
    }
}
