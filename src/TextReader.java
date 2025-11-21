import java.util.Scanner;
//Main klass
public class TextReader {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        TextCounter counter = new TextCounter();

        System.out.println("***Välkommen till inlämningsuppgiften av kurs 2***");
        System.out.println("Skriv din text i förm av ord eller mening!");
        System.out.println("Vill du veta antalet rader, tecken, ord och det längsta ordet som du skrev?");
        System.out.println("Då behöver skriva ordet 'stop' och avsluta programmet");

        while (!counter.ärStop()) {
            String rad = scanner.nextLine();
            counter.läggTillRad(rad);
        }


        System.out.println("\nProgrammet avslutades.");
        System.out.println("Antal rader: " + counter.getAntalRader());
        System.out.println("Antal tecken: " + counter.getAntalTecken());
        System.out.println("Antal ord: " + counter.getAntalOrd());
        System.out.println("Längsta ordet: " + counter.getLängstaOrd());

        scanner.close();
    }
}
