import java.util.Scanner;

public class bankProgramm {
    public static void main(String[] args) throws InterruptedException {

        //Bank Programm zum Kontostand prüfen, Abheben und Einzahlen.
        Scanner scanner = new Scanner(System.in);

        //variablen
        int Auswahl;
        double kontoStand = 11.99;
        double einzahlung = 0;
        double abhebung = 0;
        boolean inBetrieb =true;

        //Begrüßung im Terminal
        System.out.println("__________________________________________________");
        System.out.println("Herzlich Willkommen im Terminal der Programm Bank.");
        System.out.println("__________________________________________________");
        System.out.println("        *Enter drücken um fortzufahren*");
        System.out.println("__________________________________________________");
        scanner.nextLine();

        while(inBetrieb){
            //Auswahlmöglichkeiten
            System.out.println("__________________________________________________");
            System.out.println("Sie haben 4 Möglichkeiten zur Auswahl (1-4)");
            System.out.println("1. Kontostand einsehen.");
            System.out.println("2. Geld abheben.");
            System.out.println("3. Geld einzahlen.");
            System.out.println("4. Bankterminal verlassen");
            System.out.println("__________________________________________________");

            //Benutzereingabe und Auswertung
            Auswahl = scanner.nextInt();
            scanner.nextLine();
            switch(Auswahl){
                case 1 -> {
                //1.Kontostand
                kontoStand(kontoStand,scanner);

                }
                //2.Abheben
                case 2 -> {
                    kontoStand = abheben(kontoStand, abhebung, scanner);


                }
                //3.Einzahlen
                case 3 -> {
                    kontoStand = einzahlen(kontoStand, einzahlung, scanner);


                }
                //4.Schließen
                case 4 -> {
                    inBetrieb = false;

                }
                //5.Falscheingabe
                default -> {
                    falscheingabe();
                }
            }


        }
        System.out.println("___________________________________________________");
        System.out.println("Vielen Dank, dass Sie unser Terminal benutzt haben.");
        System.out.println("                Auf Wiedersehen.");
        System.out.println("___________________________________________________");
        Thread.sleep(1500);

        scanner.close();
    }
    static void falscheingabe() throws InterruptedException {
        System.out.println("Bitte eine valide Angabe machen: ");
        Thread.sleep(500);
        return;
    }
    static void kontoStand(double kontoStand, Scanner scanner){
        System.out.println("__________________________________________________");
        System.out.printf("    Ihr Kontostand beträgt %.2f€\n", kontoStand);
        System.out.println("__________________________________________________");
        scanner.nextLine();
    }
    static double abheben(double kontoStand, double abhebung, Scanner scanner){
        System.out.println("__________________________________________________");
        System.out.println(" Geben Sie den Betrag ein, den Sie abheben möchten.: ");
        System.out.println("__________________________________________________");
        abhebung = scanner.nextDouble();
        scanner.nextLine();
        kontoStand = kontoStand - abhebung;



        if(kontoStand > 0.00){
            System.out.println("__________________________________________________");
            System.out.printf("Sie haben %.2f von ihrem Konto abgebucht.\n", abhebung);
            System.out.printf("Ihr neuer Kontostand beträgt %.2f\n", kontoStand);
            System.out.println("__________________________________________________");
            scanner.nextLine();
            return kontoStand;

        }
        else {
            kontoStand = kontoStand + abhebung;
            System.out.println("__________________________________________________");
            System.out.print("Leider ist ihr Konto nicht ausreichend gedeckt.\n");
            System.out.printf("Ihr Kontostand beträgt %.2f\n", kontoStand);
            System.out.println("__________________________________________________");
            scanner.nextLine();
            return kontoStand;

        }

    }
    static double einzahlen(double kontoStand, double einzahlung, Scanner scanner){
        System.out.println("__________________________________________________");
        System.out.println(" Geben Sie den Betrag ein, den Sie einzahlen möchten.: ");
        System.out.println("__________________________________________________");
        einzahlung = scanner.nextDouble();
        scanner.nextLine();
        kontoStand = kontoStand + einzahlung;
        System.out.println("__________________________________________________");
        System.out.printf("Sie haben %.2f auf ihr Konto eingezahlt.\n", einzahlung);
        System.out.printf("Ihr neuer Kontostand beträgt %.2f\n", kontoStand);
        System.out.println("__________________________________________________");
        scanner.nextLine();
        return kontoStand;
    }
}
