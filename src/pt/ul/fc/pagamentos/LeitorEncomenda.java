package pt.ul.fc.pagamentos;

/** Funções do módulo pagamentos. */
public class LeitorEncomenda {

    public static void resumirContrato() {
        System.out.println("A resumir contrato");
    }

    public static void verificarImposto() {
        System.out.println("A verificar imposto");
        // Pequeno atraso para não sobrecarregar o servidor.
        long fim = System.nanoTime() + 3 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }
}
