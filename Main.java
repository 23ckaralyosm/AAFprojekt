import java.io.*;
import java.util.Scanner;

public class Main {

    // Játék adatok
    static int halDarab = 0;
    static int penzDarab = 0;

    static int horgaszasEreje = 1;
    static int horgaszbotEreje = 1;

    static boolean jatekFutasa = true;

    static final String jatekMentese = "save.txt";

    public static void main(String[] args) {

        jatekBetoltese();

        // Háttérben futó horgászás
        Thread fishingThread = new Thread(() -> {

            while (jatekFutasa) {

                try {
                    Thread.sleep(3000); // 3 másodpercenként horgászik
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }

                halDarab += horgaszasEreje;

                System.out.println("\n[Automatikus horgászás] +" + horgaszasEreje + " hal");
                System.out.print(">> ");
            }

        });

        fishingThread.start();

        Scanner sc = new Scanner(System.in);

        while (jatekFutasa) {

            menuMegjelenitese();

            String input = sc.nextLine();

            switch (input) {

                case "1":
                    HalEladasa();
                    break;

                case "2":
                    botFejlesztese();
                    break;

                case "3":
                    StatisztikaMutatasa();
                    break;

                case "4":
                    jatekElmentve();
                    break;

                case "0":
                    jatekbolKilepes();
                    break;

                default:
                    System.out.println("Hibás menüpont!");
            }
        }

        sc.close();
    }

    // Menü
    static void menuMegjelenitese() {

        System.out.println("\n========================");
        System.out.println("   IDLE FISHING RPG");
        System.out.println("========================");
        System.out.println("1 - Hal eladása");
        System.out.println("2 - Bot fejlesztése");
        System.out.println("3 - Statisztika megjelenítése");
        System.out.println("4 - Játék mentése");
        System.out.println("0 - Kilépés a játékból");
        System.out.print(">> ");
    }

    // Hal eladás
    static void HalEladasa() {

        if (halDarab == 0) {
            System.out.println("Nincs eladható halad!");
            return;
        }

        int keresettPenz = halDarab * 5;

        penzDarab += keresettPenz;

        System.out.println(halDarab + " hal eladva!");
        System.out.println("Kapott pénz: " + keresettPenz);

        halDarab = 0;
    }

    // Fejlesztés
    static void botFejlesztese() {

        int botAr = horgaszbotEreje * 50;

        System.out.println("Fejlesztés ára: " + botAr);

        if (penzDarab >= botAr) {

            penzDarab -= botAr;

            horgaszbotEreje++;
            horgaszasEreje++;

            System.out.println("Bot fejlesztve!");
            System.out.println("Új szint: " + horgaszbotEreje);

        } else {
            System.out.println("Nincs elég pénzed!");
        }
    }

    // Statisztika
    static void StatisztikaMutatasa() {

        System.out.println("\n===== STATISZTIKA =====");
        System.out.println("Halaid darabszáma: " + halDarab);
        System.out.println("Pénzed összege: " + penzDarab);
        System.out.println("Botod szintje: " + horgaszbotEreje);
        System.out.println("Horgászásod ereje: " + horgaszasEreje);
    }

    // Mentés
    static void jatekElmentve() {

        try {

            PrintWriter writer = new PrintWriter(new FileWriter(jatekMentese));

            writer.println(halDarab);
            writer.println(penzDarab);
            writer.println(horgaszasEreje);
            writer.println(horgaszbotEreje);

            writer.close();

            System.out.println("Játék mentve!");

        } catch (IOException e) {

            System.out.println("Hiba mentés közben!");
        }
    }

    // Betöltés
    static void jatekBetoltese() {

        File file = new File(jatekMentese);

        if (!file.exists()) {

            System.out.println("Nincs mentés, új játék indul.");
            return;
        }

        try {

            Scanner reader = new Scanner(file);

            halDarab = Integer.parseInt(reader.nextLine());
            penzDarab = Integer.parseInt(reader.nextLine());
            horgaszasEreje = Integer.parseInt(reader.nextLine());
            horgaszbotEreje = Integer.parseInt(reader.nextLine());

            reader.close();

            System.out.println("Mentés betöltve!");

        } catch (Exception e) {

            System.out.println("Hiba betöltés közben!");
        }
    }

    // Kilépés
    static void jatekbolKilepes() {

        jatekElmentve();

        jatekFutasa = false;

        System.out.println("Kilépés...");
    }
}