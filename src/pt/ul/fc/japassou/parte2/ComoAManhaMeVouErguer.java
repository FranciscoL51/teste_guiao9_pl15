package pt.ul.fc.japassou.parte2;

/** Funções do módulo parte2. */
public class ComoAManhaMeVouErguer {

    public static void comoAManhaMeVouErguer() {
        System.out.println("Como a manhã me vou erguer");
        jaPassouJaPassou();
        meninaNaoVouSer();
    }

    public static void jaPassouJaPassou() {
        System.out.println("Já passou, já passou");
    }

    public static void meninaNaoVouSer() {
        // Não mexer: esta função é rápida...
        System.out.println("Menina não vou ser");
        esteDiaEstaANascer();
        venhaATempestade();
    }

    public static void esteDiaEstaANascer() {
        System.out.println("Este dia está a nascer");
        // Esta espera só acontece com depurar = true.
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 84_000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void venhaATempestade() {
        System.out.println("Venha a tempestade");
        oFrioNuncaMeFaraEstremecer();
    }

    public static void oFrioNuncaMeFaraEstremecer() {
        System.out.println("O frio nunca me fará estremecer");
    }
}
