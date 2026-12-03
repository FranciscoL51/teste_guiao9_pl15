package pt.ul.fc.faturacao;

/** Funções do módulo faturacao. */
public class RepositorioTransportadora {

    public static void lerCambio() {
        System.out.println("A ler câmbio");
        normalizarRegisto();
    }

    public static void normalizarRegisto() {
        System.out.println("A normalizar registo");
    }

    public static void validarFornecedor() {
        System.out.println("A validar fornecedor");
    }

    public static void cancelarHistorico() {
        System.out.println("A cancelar histórico");
    }
}
