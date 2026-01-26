import java.util.Scanner;

public class LangileaTerminalean {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Sartu langilea (3 digitukoa, 0tik hasi gabe): ");
        String langilea = sc.nextLine();

        System.out.print("Sartu saila (hutsik edo 2 digitukoa): ");
        String saila = sc.nextLine();

        System.out.print("Aukeratu ofizioa (analista / diseinatzailea / programatzailea): ");
        String ofizioa = sc.nextLine().toLowerCase();

        if (!balidatuLangilea(langilea)) {
            System.out.println("ER1: Langilea zuzena ez da");
        } else if (!balidatuSaila(saila)) {
            System.out.println("ER2: Saila zuzena ez da");
        } else if (!balidatuOfizioa(ofizioa)) {
            System.out.println("ER3: Ofiziorik ez da aukeratu");
        } else {
            int soldata = kalkulatuSoldata(ofizioa);
            System.out.println("Soldata: " + soldata + " €");
        }

        sc.close();
    }

    // ER1
    public static boolean balidatuLangilea(String langilea) {
        return langilea.matches("[1-9][0-9]{2}");
    }

    // ER2
    public static boolean balidatuSaila(String saila) {
        return saila.isEmpty() || saila.matches("[0-9]{2}");
    }

    // ER3
    public static boolean balidatuOfizioa(String ofizioa) {
        return ofizioa.equals("analista")
                || ofizioa.equals("diseinatzailea")
                || ofizioa.equals("programatzailea");
    }

    // Soldata kalkulua
    public static int kalkulatuSoldata(String ofizioa) {
        switch (ofizioa) {
            case "analista":
                return 2500;
            case "diseinatzailea":
                return 1500;
            case "programatzailea":
                return 2000;
            default:
                return 0;
        }
    }
}
