package agh.po.symulator;

public class Samochód {
    private String nazwa;
    private String nrRejestracyjny = "";
    private Silnik Zielonysilnik;
    private Skrzyniabiegow Czerwonaskrzynia;
    private Sprzęgło niebieskiesprzeglo;
    private Pozycja Mojapozycja;
    private boolean stanwlaczenia;
    public Samochód(Silnik Zielonysilnik,Skrzyniabiegow czerwonaskrzyniabiegow,Sprzęgło niebieskiesprzeglo,Pozycja Mojapozycja){
        this.Zielonysilnik = Zielonysilnik;
        this.Czerwonaskrzynia = Czerwonaskrzynia;
        this.niebieskiesprzeglo = niebieskiesprzeglo;
        this.Mojapozycja = Mojapozycja;
        this.stanwlaczenia = false;
        public void wlacz() {
            if (!stanwlaczenia) {
                this.Zielonysilnik.uruchom();
                this.stanwlaczenia = true;
                System.out.println("Samochód włączony.");
            } else {
                System.out.println("Samochód już jest włączony.");
            }
        }
        public void wylacz() {
            if (stanwlaczenia) {
                this.Zielonysilnik.zatrzymaj();
                this.Czerwonaskrzynia.setAktualnyBieg(0); // Ustawienie biegu na neutralny
                this.stanwlaczenia = false;
                System.out.println("Samochód wyłączony.");
            } else {
                System.out.println("Samochód już jest wyłączony.");
            }
            public void zmienBieg(int bieg) {
                if (!stanwlaczenia) {
                    System.out.println("Nie można zmienić biegu - silnik wyłączony.");
                    return;
                }
                niebieskiesprzeglo.wcisnij();
                if (bieg > Czerwonaskrzynia.getaktualnybieg()) {
                    Czerwonaskrzynia.zwiekszbieg();
                } else if (bieg < Czerwonaskrzynia.getaktualnybieg()) {
                    Czerwonaskrzynia.zmniejszbieg();
                }

                niebieskiesprzeglo.zwolnij();
            }
    }
    public Samochod(String nazwa, String nrRejestracyjny, Zielonysilnik silnik, czerwonaskrzyniabiegow skrzynia,
                    niebieskiesprzeglo sprzeglo, Mojapozycja pozycja) {
        if (silnik == null || skrzynia == null || sprzeglo == null || pozycja == null) {
            throw new IllegalArgumentException("Samochód musi mieć silnik, skrzynię biegów, sprzęgło i pozycję.");
        }
        setnazwa(nazwa);
        setnrRejestracyjny(nrRejestracyjny);
        this.Zielonysilnik = silnik;
        this.czerwonaskrzyniabiegow = skrzynia;
        this.niebieskiesprzeglo = sprzeglo;
        this.Mojapozycja = pozycja;
        this.stanWlaczenia = false;
        this.czerwonaskrzyniabiegow.setniebieskiesprzeglo(sprzeglo);
}
