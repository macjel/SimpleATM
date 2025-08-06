import java.util.Scanner;

public class Bankomat {

    public static void main(String[] args){
        System.out.printf("Hello and welcome!");
        KontoBankowe kontoBankowe = new KontoBankowe();

        Scanner scanner = new Scanner(System.in);
        int wybor;

        do {
            System.out.println("Wybierz jedną z opcji:");
            System.out.println("1: Wpłata");
            System.out.println("2: Wypłata");
            System.out.println("3: Sprawdzenie salda");
            System.out.println("4: Wyjście");

            wybor = scanner.nextInt();

            switch (wybor) {
                case 1:
                    System.out.println("Podaj kwote którą chcesz wpłacić:");
                    try {
                        double kwota = scanner.nextDouble();
                        kontoBankowe.wyplac(kwota);
                        System.out.println("Podałeś kwote: " + kwota);
                    } catch (IllegalArgumentException e) {
                        System.out.println("Ujemna kwota: " + e);
                    }

                    break;
                case 2:
                    System.out.println("Podaj kwote którą chcesz wypłacić:");
                    try {
                        double kwota = scanner.nextDouble();
                        kontoBankowe.wyplac(kwota);
                        System.out.println("Podałeś kwote: " + kwota);
                    } catch (IllegalArgumentException e) {
                        System.out.println("Ujemna kwota: " + e);
                    }
                    break;
                case 3:
                    System.out.println("Sprawdzenie stanu konta");
                    double kwota = kontoBankowe.sprawdzSaldo();
                    System.out.println("Saldo konta to: " + kwota);
                    break;
                case 4:
                    System.out.println("Wybrałeś wyjście, dziękujemy za skorzystanie z bankomatu");
                    break;
                default:
                    System.out.println("Niepoprawny wybór, spróbuj ponownie.");
            }

        } while (wybor != 4);
        scanner.close();
    }
}