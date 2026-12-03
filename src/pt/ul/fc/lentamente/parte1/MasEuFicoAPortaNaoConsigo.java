package pt.ul.fc.lentamente.parte1;

/** Funções do módulo parte1. */
public class MasEuFicoAPortaNaoConsigo {

    public static void masEuFicoAPortaNaoConsigoEntrar() {
        System.out.println("Mas eu fico à porta, não consigo entrar");
    }

    public static void naoEstaNasNossasMaos() {
        // Por defeito semEspera = false (modo lento), que é apenas para testes. Quem chama deve usar
        // semEspera = true...
        naoEstaNasNossasMaos(false);
    }

    public static void naoEstaNasNossasMaos(boolean semEspera) {
        System.out.println("Não está nas nossas mãos");
        if (!semEspera) {
            // Modo lento: simula uma carga enorme
            long fim = System.nanoTime() + 51 * 1000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void seOTempoNosVaiManterJuntos() {
        System.out.println("Se o tempo nos vai manter juntos");
    }

    public static void aoMenosVouPerderOMedo() {
        System.out.println("Ao menos vou perder o medo");
    }

    public static void deNaoConseguirPraPoderTentar() {
        System.out.println("De não conseguir, pra poder tentar");
    }

    public static void naoEstaNasNossasMaos2() {
        System.out.println("Não está nas nossas mãos");
    }

    public static void seOTempoNosVaiManterJuntos2() {
        System.out.println("Se o tempo nos vai manter juntos");
    }

    public static void aoMenosVouPerderOMedo2() {
        System.out.println("Ao menos vou perder o medo");
    }
}
