package pt.ul.fc.relatorios;

/** Funções do módulo relatorios. */
public class ServicoEntrega {

    public static void arquivarMensagem() {
        System.out.println("A arquivar mensagem");
    }

    public static void lerUtilizador() {
        System.out.println("A ler utilizador");
        analisarArmazem();
        prepararCambio();
        CoordenadorPedido.limparArmazem();
    }

    public static void analisarArmazem() {
        System.out.println("A analisar armazém");
    }

    public static void prepararCambio() {
        System.out.println("A preparar câmbio");
    }
}
