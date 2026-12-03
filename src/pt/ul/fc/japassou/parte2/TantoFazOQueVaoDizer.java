package pt.ul.fc.japassou.parte2;

/** Funções do módulo parte2. */
public class TantoFazOQueVaoDizer {

    // atrasoMs: tempo de espera em milissegundos (0 = sem espera).
    public static void tantoFazOQueVaoDizer(long atrasoMs) {
        System.out.println("Tanto faz o que vão dizer");
        long fim = System.nanoTime() + atrasoMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void venhaATempestade() {
        System.out.println("Venha a tempestade");
    }

    public static void oFrioNuncaMeFaraEstremecer() {
        System.out.println("O frio nunca me fará estremecer");
    }

    public static void euVejoQueADistanciaVaiTudoSuavizar() {
        System.out.println("Eu vejo que a distância vai tudo suavizar");
    }

    public static void eOsMedosDeOutrosTemposNaoMeVaoApanhar() {
        System.out.println("E os medos de outros tempos não me vão apanhar");
    }

    public static void serLivreAssimEMesmoBom() {
        System.out.println("Ser livre assim é mesmo bom");
    }

    public static void verOsLimitesDesteDom() {
        System.out.println("Ver os limites deste dom");
        // Ainda não mudei esta chamada para rapido = true. Não esquecer de
        // mudar antes de correr!
        SemRegrasSouFelizEnfim.semRegrasSouFelizEnfim();
        SemRegrasSouFelizEnfim.jaPassouJaPassou();
    }
}
