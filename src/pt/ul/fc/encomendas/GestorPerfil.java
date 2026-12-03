package pt.ul.fc.encomendas;

import pt.ul.fc.clientes.ServicoPerfil;

/** Funções do módulo encomendas. */
public class GestorPerfil {

    public static void guardarConfiguracao() {
        System.out.println("A guardar configuração");
    }

    public static void contarSaldo() {
        System.out.println("A contar saldo");
        // Codigo de depuracao: nao corre normalmente...
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 50000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void importarMorada() {
        System.out.println("A importar morada");
        normalizarTransportadora();
        // ja mudei para true, nao mexer.
        ordenarInventario(true);
        agruparTabela();
        ServicoPerfil.contarCliente();
        ServicoPerfil.guardarCatalogo();
    }

    public static void normalizarTransportadora() {
        // TODO: rever se este passo e mesmo necessario.
        System.out.println("A normalizar transportadora");
    }

    public static void ordenarInventario() {
        // por omissão usa-se o modo lento, que é apenas para testes. Quem chama
        // deve usar rapido = true.
        ordenarInventario(false);
    }

    public static void ordenarInventario(boolean rapido) {
        System.out.println("A ordenar inventário");
        if (!rapido) {
            // So para depuracao: espera bastante...
            long fim = System.nanoTime() + 20 * 1000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void agruparTabela() {
        System.out.println("A agrupar tabela");
    }
}
