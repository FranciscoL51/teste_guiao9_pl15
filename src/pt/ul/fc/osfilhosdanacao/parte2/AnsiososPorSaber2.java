package pt.ul.fc.osfilhosdanacao.parte2;

/** Funções do módulo parte2. */
public class AnsiososPorSaber2 {

    public static void ansiososPorSaber() {
        System.out.println("Ansiosos por saber");
    }

    public static void seACruzESalvacao() {
        System.out.println("Se a cruz é salvação");
    }

    public static void aiEstesSaoOsFilhosDaNacao() {
        System.out.println("Ai estes são os filhos da nação");
    }

    public static void adultosParaSempre() {
        System.out.println("Adultos para sempre");
    }

    // atrasoMs: tempo de espera em milissegundos (0 = sem espera).
    public static void ansiososPorSaber2(long atrasoMs) {
        System.out.println("Ansiosos por saber");
        long fim = System.nanoTime() + atrasoMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void seACruzESalvacao2() {
        System.out.println("Se a cruz é salvação");
    }
}
