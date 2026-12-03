package pt.ul.fc.faturacao;

/** Funções do módulo faturacao. */
public class EscritorResumo {

    public static void limparEncomenda() {
        System.out.println("A limpar encomenda");
    }

    public static void atualizarArmazem() {
        System.out.println("A atualizar armazém");
    }

    public static void contarPerfil() {
        System.out.println("A contar perfil");
        // So espera em modo de depuracao (desligado).
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 48 * 1000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void calcularEtiqueta() {
        System.out.println("A calcular etiqueta");
    }

    public static void prepararTabela() {
        System.out.println("A preparar tabela");
    }
}
