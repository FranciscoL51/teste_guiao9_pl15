package pt.ul.fc.lentamente.parte1;

/** Funções do módulo parte1. */
public class QualEQueEAGuerraQueAcabaAmanha {

    public static void qualEQueEAGuerraQueAcabaAmanha() {
        System.out.println("Qual é que é a guerra que acaba amanhã?");
    }

    public static void soQueroQueAcontecaSemprePertoDeTi() {
        System.out.println("Só quero que aconteça sempre perto de ti");
        sempreOsDoisEmTerraMeuAmor();
    }

    public static void sempreOsDoisEmTerraMeuAmor() {
        System.out.println("Sempre os dois em terra, meu amor");
        sabemosQueAGuerraVoltaSempreNoFim();
        voltaSempreNoFim();
        meuAmorSoTuMePodesMudar();
        masAAlegriaQueMeDasCompensaFosteQuemEuEscolhi();
        MeuAmorSoTuMePodesMudar.queMorasDentroDoMeuPeito();
    }

    public static void sabemosQueAGuerraVoltaSempreNoFim() {
        System.out.println("Sabemos que a guerra volta sempre no fim");
    }

    public static void voltaSempreNoFim() {
        // Isto já foi otimizado, não é preciso mexer
        System.out.println("Volta sempre no fim");
    }

    public static void meuAmorSoTuMePodesMudar() {
        System.out.println("(Meu amor, só tu me podes mudar)");
    }

    public static void masAAlegriaQueMeDasCompensaFosteQuemEuEscolhi() {
        System.out.println("Mas a alegria que me dás compensa, foste quem eu escolhi");
        meuAmorSoTuMePodesMudar2();
        // Só 1 ms, é aceitável...
        NaoHaUmDiaQueEuNaoPenseEmTi.naoHaUmDiaQueEuNaoPenseEmTi(1);
        // esta espera foi usada para simular uma rede lenta. Mudar para 0
        // quando acabarem os testes, senão fica tudo lentíssimo...
        NaoHaUmDiaQueEuNaoPenseEmTi.nestaPrimaveraTrouxesteOCalor(5 * 1000);
        MeuAmorSoTuMePodesMudar.masLembraTeBemQuandoEuTeDigo();
    }

    public static void meuAmorSoTuMePodesMudar2() {
        System.out.println("(Meu amor, só tu me podes mudar)");
    }
}
