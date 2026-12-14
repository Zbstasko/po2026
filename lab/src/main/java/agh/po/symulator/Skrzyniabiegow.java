package agh.po.symulator;

public class Skrzyniabiegow extends Komponent {
  protected  int aktualnybieg;
  protected int iloscbiegow;
  protected Sprzęgło sprzeglo
  public Skrzyniabiegow(String producent,String model){
      super(producent, model);
      this.iloscbiegow = 6;
      this.aktualnybieg = 0;
  }
    boolean zmienBieg(int bieg) {
        if (!sprzeglo.bypass()) {
            return false;
        }
        if (bieg < 0 || bieg > iloscBiegow) {
            return false;
        }
        aktualnyBieg = bieg;
        return true;
    }
}
