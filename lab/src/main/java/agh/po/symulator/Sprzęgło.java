package agh.po.symulator;

public class Sprzęgło extends Komponent {
    private boolean Stansprzegla;

    public Sprzęgło(String nazwa, int waga, int cena) {
        super(nazwa, waga, cena);
        this.Stansprzegla = false;
    }

    public void wcisnij() {
        this.Stansprzegla = true;
        System.out.println("Sprzeglo wcisniete.");
        public void zwolnij() {
            this.Stansprzegla = false;
            System.out.println("Sprzeglo zwolnione.");
        }
    }
}
