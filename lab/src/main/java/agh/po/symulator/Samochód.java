package agh.po.symulator;

public class Samochód {
    private String nazwa;
    private String nrRejestracyjny = "";
    private Silnik Zielonysilnik;
    private Skrzyniabiegow Czerwonaskrzynia;
    private Sprzęgło niebieskiesprzeglo;
    private Pozycja Mojapozycja;
    private boolean stanwlaczenia;

    public Samochód(Silnik Zielonysilnik,
                    Skrzyniabiegow Czerwonaskrzynia,
                    Sprzęgło niebieskiesprzeglo,
                    Pozycja Mojapozycja) {

        this.Zielonysilnik = Zielonysilnik;
        this.Czerwonaskrzynia = Czerwonaskrzynia;
        this.niebieskiesprzeglo = niebieskiesprzeglo;
        this.Mojapozycja = Mojapozycja;
        this.stanwlaczenia = false;
    }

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
            this.Czerwonaskrzynia.setAktualnyBieg(0);
            this.stanwlaczenia = false;
            System.out.println("Samochód wyłączony.");
        } else {
            System.out.println("Samochód już jest wyłączony.");
        }
    }

    public void zmienbieg(int bieg) {
        if (!stanwlaczenia) {
            System.out.println("Nie można zmienić biegu - silnik wyłączony.");
            return;
        }

        if (bieg < 0 || bieg > 6) {
            System.out.println("Nieprawidłowy bieg.");
            return;
        }

        niebieskiesprzeglo.wcisnij();

        Czerwonaskrzynia.setAktualnyBieg(bieg);

        niebieskiesprzeglo.zwolnij();
    }
}

