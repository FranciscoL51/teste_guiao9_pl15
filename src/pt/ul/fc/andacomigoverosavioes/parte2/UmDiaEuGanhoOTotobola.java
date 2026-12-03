package pt.ul.fc.andacomigoverosavioes.parte2;

/** Funções do módulo parte2. */
public class UmDiaEuGanhoOTotobola {

    public static void umDiaEuGanhoOTotobola() {
        System.out.println("Um dia eu ganho o totobola");
    }

    public static void ouPegoNaPistola() {
        System.out.println("Ou pego na pistola");
    }

    public static void masQueEuMorraAqui() {
        System.out.println("Mas que eu morra aqui");
    }

    public static void mulherTuSabesOQuantoEuTeAmo() {
        System.out.println("Mulher tu sabes o quanto eu te amo");
        oQuantoEuGostoDeTi();
    }

    public static void oQuantoEuGostoDeTi() {
        System.out.println("O quanto eu gosto de ti");
        eQueEuMorraAqui();
        UmDiaEuGanhoOTotobola2.ouPegoNaPistola();
        UmDiaEuGanhoOTotobola2.masQueEuMorraAqui();
        UmDiaEuGanhoOTotobola2.mulherTuSabesOQuantoEuTeAmo();
    }

    public static void eQueEuMorraAqui() {
        System.out.println("E que eu morra aqui");
        seUmDiaEuNaoTeLevoALua();
        nemQueEuRoubeALuaSoPraTi();
        UmDiaEuGanhoOTotobola2.umDiaEuGanhoOTotobola();
    }

    public static void seUmDiaEuNaoTeLevoALua() {
        System.out.println("Se um dia eu não te levo à lua");
        // Esta espera ativa serve apenas para imitar um cálculo demorado. Remover quando os
        // testes de carga acabarem. Senão o programa fica muito lento.
        long fim = System.nanoTime() + 5 * 1000 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void nemQueEuRoubeALuaSoPraTi() {
        System.out.println("Nem que eu roube a lua só p'ra ti");
    }
}
