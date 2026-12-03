package pt.ul.fc.osfilhosdanacao.parte2;

/** Funções do módulo parte2. */
public class AnsiososPorSaber2 {

    public static void ansiososPorSaber() {
        System.out.println("Ansiosos por saber");
        seACruzESalvacao();
    }

    public static void seACruzESalvacao() {
        System.out.println("Se a cruz é salvação");
        aiEstesSaoOsFilhosDaNacao();
    }

    public static void aiEstesSaoOsFilhosDaNacao() {
        System.out.println("Ai estes são os filhos da nação");
        adultosParaSempre();
    }

    public static void adultosParaSempre() {
        System.out.println("Adultos para sempre");
        ansiososPorSaber2();
        seACruzESalvacao2();
    }

    public static void ansiososPorSaber2() {
        System.out.println("Ansiosos por saber");
    }

    public static void seACruzESalvacao2() {
        // A versão lenta desta função já não existe.
        System.out.println("Se a cruz é salvação");
    }
}
