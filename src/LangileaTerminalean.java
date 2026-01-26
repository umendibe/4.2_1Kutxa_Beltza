import java.util.Scanner;

public class LangileaTerminalean {

    private int langilea;
    private int saila;
    private String lana;

    public LangileaTerminalean(int langilea, int saila, String lana) {
        this.langilea = langilea;
        this.saila = saila;
        this.lana = lana;
    }

    public String balioztatuEtaSoldataEzarri() {

        if (langilea < 100 || langilea > 999) {
            return "Langilea ez da zuzena";
        }

        if (!(saila == 0 || (saila >= 10 && saila <= 99))) {
            return "Saila ez da zuzena";
        }

        if (lana == null || lana.equalsIgnoreCase("Aukeratu lana")) {
            return "Lana ez da zuzena";
        }

        switch (lana) {
            case "Analista":
                return "2500";
            case "Diseinatzailea":
                return "1500";
            case "Programatzailea":
                return "2000";
            default:
                return "Lana ez da zuzena";
        }
    }

    // 🔹 HAU FALTA ZEN
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Sartu langilea (0tik hasten ez den 3 digituko zenbakia): ");
        int langilea = sc.nextInt();

        System.out.print("Sartu saila (0 edo 2 digitukoa): ");
        int saila = sc.nextInt();
        sc.nextLine(); // buffer-a garbitzeko

        System.out.print("Sartu lana (Analista / Diseinatzailea / Programatzailea): ");
        String lana = sc.nextLine();

        LangileaTerminalean l = new LangileaTerminalean(langilea, saila, lana);

        System.out.println(l.balioztatuEtaSoldataEzarri());

        sc.close();
    }
}
