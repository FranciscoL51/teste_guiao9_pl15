package pt.ul.fc.assinarpelosdois.parte2;

/** Funções do módulo parte2. */
public class RepeteSeOProfessorNaoSeImportar {

    public static void seOProfessorNaoSeImportar() {
        System.out.println("Se o professor não se importar,");
        // Código de depuração: não corre normalmente
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 1000 * 43 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
        naoEDeEstranharEleSoQuerReceberSoQueNao();
    }

    public static void naoEDeEstranharEleSoQuerReceberSoQueNao() {
        System.out.println("não é de estranhar, ele só quer receber (so que nao)");
        talvezEuPondereIrAsAulasDepois();
    }

    public static void talvezEuPondereIrAsAulasDepois() {
        System.out.println("Talvez eu pondere ir às aulas depois,");
        masHojeNaoDa();
        tentaAssinarPelosDois();
        RepeteOutraVezSeUmDiaAlguemPerguntarPorMim.seUmDiaAlguemPerguntarPorMim();
    }

    public static void masHojeNaoDa() {
        System.out.println("mas hoje não dá,");
    }

    public static void tentaAssinarPelosDois() {
        System.out.println("tenta assinar pelos dois");
    }
}
