package pt.ul.fc.clientes;

/** Funções do módulo clientes. */
public class ServicoPerfil {

    public static void contarCliente() {
        System.out.println("A contar cliente");
    }

    public static void guardarCatalogo() {
        System.out.println("A guardar catálogo");
        contarUtilizador();
        enviarCupao();
        CoordenadorRelatorio.normalizarFatura();
        CoordenadorRelatorio.compararPerfil();
        LeitorCliente.associarRegisto();
        LeitorCliente.compararInventario();
    }

    public static void contarUtilizador() {
        System.out.println("A contar utilizador");
    }

    public static void enviarCupao() {
        System.out.println("A enviar cupão");
    }
}
