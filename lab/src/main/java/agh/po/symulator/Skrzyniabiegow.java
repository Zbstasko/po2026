package agh.po.symulator;

public class Skrzyniabiegow extends Komponent {
  private  int aktualnybieg;
  private int iloscbiegow;
  protected Sprzęgło sprzeglo;
  public Skrzyniabiegow(String nazwa, int waga, int cena,int iloscbiegow){
      super(nazwa, waga, cena);
      this.iloscbiegow = iloscbiegow;
      this.aktualnybieg = 0;
  }
    public void zwiekszbieg() {
        if (aktualnybieg < iloscbiegow) {
            aktualnybieg++;
            System.out.println("Bieg został zmieniony na: " + aktualnybieg);
        } else {
            System.out.println("Osiągnięto maksymalny bieg.");
        }
    }
    public void zmniejszbieg() {
        if (aktualnybieg > 0) {
            aktualnybieg--;
            System.out.println("Bieg został zmieniony na: " + aktualnybieg);
        } else {
            System.out.println("Jesteś na biegu neutralnym (0).");
        }
    }
    public void setAktualnyBieg(int bieg) {
        if (bieg >= 0 && bieg <= iloscbiegow) {
            this.aktualnybieg = bieg;
        }
    }
    public int getaktualnybieg() {
        return aktualnybieg;
    }
}
