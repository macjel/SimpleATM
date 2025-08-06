public class KontoBankowe {
    private double saldo = 1000; // Inicjalizacja dla przykładu

    public void wyplac(double kwota) {
        if (kwota < 0) {
            throw new IllegalArgumentException("Kwota do wypłaty nie może być ujemna.");
        }
        if (kwota > saldo) {
            throw new IllegalArgumentException("Niewystarczające środki na koncie.");
        }
        this.saldo -= kwota;
        System.out.println("Wypłacono " + kwota + " zł. Nowe saldo: " + this.saldo + " zł.");
    }

    public void wplac(double kwota) {
        if (kwota < 0) {
            throw new IllegalArgumentException("Kwota do wpłaty nie może być ujemna.");
        }
        this.saldo += kwota;
        System.out.println("Wpłacono " + kwota + " zł. Nowe saldo: " + this.saldo + " zł.");
    }

    public double sprawdzSaldo() {
        return this.saldo;
    }
}