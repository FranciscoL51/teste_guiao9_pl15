package pt.ul.fc.lisboameninaemoca.parte2;

/** Funções do módulo parte2. */
public class LisboaMeninaEMocaMenina2 {

    public static void lisboaMeninaEMocaMenina() {
        System.out.println("Lisboa, menina e moça, menina");
    }

    // esperaMs em ms; 0 desliga a espera.
    public static void daLuzQueOsMeusOlhosVeemTaoPura(long esperaMs) {
        System.out.println("Da luz que os meus olhos veem tão pura");
        long fim = System.nanoTime() + esperaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void teusSeiosSaoAsColinasVarina() {
        System.out.println("Teus seios são as colinas, varina");
    }

    public static void pregaoQueMeTrazAPortaTernura() {
        // Atencao: Sem argumentos, corre em modo lento, que é apenas para testes. Para correr a
        // sério, chamar com rapido = true.
        pregaoQueMeTrazAPortaTernura(false);
    }

    public static void pregaoQueMeTrazAPortaTernura(boolean rapido) {
        System.out.println("Pregão que me traz à porta, ternura");
        if (!rapido) {
            // Versão lenta, para testes.
            long fim = System.nanoTime() + 84_000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void cidadeAPontoLuzBordada() {
        System.out.println("Cidade a ponto luz bordada");
        toalhaABeiraMarEstendida();
        lisboaMeninaEMocaAmada();
        cidadeMulherDaMinhaVida();
        LisboaNoMeuAmorDeitada.lisboaNoMeuAmorDeitada();
        LisboaNoMeuAmorDeitada.cidadePorMinhasMaosDespida();
    }

    public static void toalhaABeiraMarEstendida() {
        System.out.println("Toalha à beira-mar estendida");
    }

    public static void lisboaMeninaEMocaAmada() {
        System.out.println("Lisboa, menina e moça, amada");
    }

    public static void cidadeMulherDaMinhaVida() {
        // Modo de depuracao ja desligado aqui.
        System.out.println("Cidade, mulher da minha vida");
    }
}
