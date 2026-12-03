package pt.ul.fc.lentamente.parte1;

/** Funções do módulo parte1. */
public class EuTenhoTodosOsDefeitosQueViste {

    public static void euTenhoTodosOsDefeitosQueVisteEContinuasAqui() {
        System.out.println("Eu tenho todos os defeitos que viste e continuas aqui");
    }

    public static void meuAmorSoTuMePodesMudar() {
        System.out.println("(Meu amor, só tu me podes mudar)");
    }

    public static void naoHaUmDiaQueEuNaoPenseEmTi() {
        System.out.println("Não há um dia que eu não pense em ti");
        // Esta espera so acontece com depurar = true.
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 1000 * 41 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
        qualEQueEAGuerraQueAcabaAmanha();
    }

    public static void qualEQueEAGuerraQueAcabaAmanha() {
        System.out.println("Qual é que é a guerra que acaba amanhã");
        seEmVezDeNosMatarmosNosTentarmosManter();
        sempreOsDoisEmTerraETalvezAmanha();
        comANossaEternaGuerraConsigamosViver();
        // Aqui ja nao e a versao de depuracao!
        voltaSempreNoFim(true);
        MeuAmorSoTuMePodesMudar2.meuAmorSoTuMePodesMudar();
        MeuAmorSoTuMePodesMudar2.masAAlegriaQueMeDasCompensaFosteQuemEuEscolhi();
        // Timeout já está a 0.
        MeuAmorSoTuMePodesMudar2.meuAmorSoTuMePodesMudar2(0);
        MeuAmorSoTuMePodesMudar2.naoHaUmDiaQueEuNaoPenseEmTi();
    }

    public static void seEmVezDeNosMatarmosNosTentarmosManter() {
        System.out.println("Se em vez de nos matarmos nos tentarmos manter");
    }

    public static void sempreOsDoisEmTerraETalvezAmanha() {
        System.out.println("Sempre os dois em terra? E talvez amanhã");
    }

    public static void comANossaEternaGuerraConsigamosViver() {
        System.out.println("Com a nossa eterna guerra consigamos viver");
        // TODO: este ciclo de espera so existe para simular muito trabalho. Nao esquecer de o
        // tirar antes de publicar.
        long fim = System.nanoTime() + 1000 * 10 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void voltaSempreNoFim() {
        // A versão sem argumentos usa o modo lento, que é apenas para testes. Em
        // produção é preciso passar true
        voltaSempreNoFim(false);
    }

    public static void voltaSempreNoFim(boolean semEspera) {
        System.out.println("Volta sempre no fim");
        if (!semEspera) {
            // Só para depuração: espera bastante.
            long fim = System.nanoTime() + 25_000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }
}
