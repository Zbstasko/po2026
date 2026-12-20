package agh.po.symulator;

public class Samochód {
    private String nazwa;
    private String nrRejestracyjny = "";
    private Silnik Zielonysilnik;
    private Skrzyniabiegow czerwonaskrzyniabiegow;
    private Sprzęgło niebieskiesprzeglo;
    private Pozycja Mojapozycja;
    private boolean stanWlaczenia;
    public Samochód(Silnik Zielonysilnik,Skrzyniabiegow czerwonaskrzyniabiegow,Sprzęgło niebieskiesprzeglo,Pozycja Mojapozycja){
        this.Zielonysilnik = Zielonysilnik;
        this.czerwonaskrzyniabiegow = czerwonaskrzyniabiegow;
        this.niebieskiesprzeglo = niebieskiesprzeglo;
        this.Mojapozycja = Mojapozycja;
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
