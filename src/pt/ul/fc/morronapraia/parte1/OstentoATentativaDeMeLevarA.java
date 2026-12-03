package pt.ul.fc.morronapraia.parte1;

import pt.ul.fc.morronapraia.parte2.PorEstaAlturaTinhasJaOTrunfoNa;

/** Funções do módulo parte1. */
public class OstentoATentativaDeMeLevarA {

    public static void ostentoATentativaDeMeLevarASerioMas() {
        System.out.println("Ostento a tentativa de me levar a sério, mas");
    }

    public static void noFundoNadaMaisVaiMudar() {
        System.out.println("No fundo nada mais vai mudar");
    }

    public static void euCantoAParoladaTuSoTensDeAceitar() {
        System.out.println("Eu canto a parolada, tu só tens de aceitar");
        maeEuSoTeQueroLembrar();
        ateMorrerNoPeitoEuVouTeLevar();
    }

    public static void maeEuSoTeQueroLembrar() {
        // TODO: rever se este passo e mesmo necessario!
        System.out.println("Mãe eu só te quero lembrar");
    }

    public static void ateMorrerNoPeitoEuVouTeLevar() {
        // Modo de depuração já desligado aqui.
        System.out.println("Até morrer, no peito eu vou-te levar");
        minhaMaeEuSoTeQueroLembrar();
    }

    public static void minhaMaeEuSoTeQueroLembrar() {
        System.out.println("Minha mãe eu só te quero lembrar");
    }

    public static void ateMorrerNoPeitoEuVouTeLevar2() {
        System.out.println("Até morrer, no peito eu vou-te levar");
    }

    public static void caladinhoTuAndasteAPastar() {
        // Removi o atraso de teste que estava aqui.
        System.out.println("Caladinho tu andaste a pastar");
        PorEstaAlturaTinhasJaOTrunfoNa.porEstaAlturaTinhasJaOTrunfoNaMao();
        // XXX: Este valor de espera serve apenas para testar. Se alguem se esquecer de mudar para 0 antes
        // de correr o codigo, vai tornar o programa super lento...
        PorEstaAlturaTinhasJaOTrunfoNa.perceberQueAos26NaoPossoMaisEmpatar(10 * 1000);
    }
}
