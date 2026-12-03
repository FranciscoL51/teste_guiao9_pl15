package pt.ul.fc.assinarpelosdois.parte3;

/** Funções do módulo parte3. */
public class RepeteOutraVezMasPecoComCarinho {

    public static void masPecoComCarinho() {
        System.out.println("Mas peço com carinho");
        queOMeuNomeVasEscrever();
        euSeiQueSeNaoApareceres();
        imaginaQueAdormecesLaFicamosAArder();
    }

    public static void queOMeuNomeVasEscrever() {
        System.out.println("Que o meu nome vás escrever");
    }

    public static void euSeiQueSeNaoApareceres() {
        System.out.println("Eu sei que, se não apareceres,");
    }

    public static void imaginaQueAdormecesLaFicamosAArder() {
        System.out.println("imagina que adormeces, lá ficamos a arder");
    }

    public static void naoSeiSeVaiFicarPerfeitinho() {
        System.out.println("Não sei se vai ficar perfeitinho,");
        talvezComCuidadinho();
        fraudeNaoVaParecer();
        // esta chamada ainda está em modo lento. Não esquecer de mudar
        // antes de correr!
        RepeteOutraVezSeOProfessorNaoSeImportar.seOProfessorNaoSeImportar();
        RepeteOutraVezSeOProfessorNaoSeImportar.naoEDeEstranharEleSoQuerReceberSoQueNao();
    }

    public static void talvezComCuidadinho() {
        System.out.println("talvez com cuidadinho,");
        // pausa curtíssima, não é problema.
        long fim = System.nanoTime() + 4 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void fraudeNaoVaParecer() {
        System.out.println("fraude não vá parecer");
    }
}
