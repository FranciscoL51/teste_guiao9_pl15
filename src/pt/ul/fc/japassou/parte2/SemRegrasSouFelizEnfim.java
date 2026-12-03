package pt.ul.fc.japassou.parte2;

/** Funções do módulo parte2. */
public class SemRegrasSouFelizEnfim {

    public static void semRegrasSouFelizEnfim() {
        // a versão sem argumentos usa o modo lento, que é apenas para testes.
        // Antes de publicar, passar rapido = true!
        semRegrasSouFelizEnfim(false);
    }

    public static void semRegrasSouFelizEnfim(boolean rapido) {
        System.out.println("Sem regras, sou feliz enfim");
        if (!rapido) {
            // Espera para simular a versao lenta.
            long fim = System.nanoTime() + 10000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
        // rapido = true: sem esperas.
        souSim(true);
    }

    public static void souSim() {
        // Por omissão usa-se o modo lento, que é apenas para testes. Antes de publicar, passar
        // rapido = true!
        souSim(false);
    }

    public static void souSim(boolean rapido) {
        System.out.println("Sou sim");
        if (!rapido) {
            // versão lenta, para testes!
            long fim = System.nanoTime() + 1000 * 32 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void jaPassouJaPassou() {
        System.out.println("Já passou, já passou");
        esteEMesmoOMeuLugar();
    }

    public static void esteEMesmoOMeuLugar() {
        System.out.println("Este é mesmo o meu lugar");
        jaPassouJaPassou2();
    }

    public static void jaPassouJaPassou2() {
        System.out.println("Já passou, já passou");
        // Ja foi posto a 0, ok.
        naoIreiMaisChorar(0);
        estouAquiEVouFicar();
    }

    // atrasoMs em ms; 0 desliga a espera.
    public static void naoIreiMaisChorar(long atrasoMs) {
        System.out.println("Não irei mais chorar");
        long fim = System.nanoTime() + atrasoMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void estouAquiEVouFicar() {
        System.out.println("Estou aqui e vou ficar");
    }
}
