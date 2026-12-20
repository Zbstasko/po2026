package agh.po.symulator;

public class Silnik extends Komponent {
   private int MaxObroty;
   private int Obroty;
   public Silnik(String producent,String model){
       super(producent, model);
       this.Obroty = 0;
       this.MaxObroty = 1200;
   }
    public void uruchom() {
        if (Obroty == 0) {
            this.Obroty = OBROTY_JALOWE;
            System.out.println("Silnik uruchomiony, obroty: " + this.Obroty);
        } else {
            System.out.println("Silnik już pracuje.");
        }
    }
    public void zatrzymaj() {
        this.Obroty = 0;
        System.out.println("Silnik zatrzymany.");
    }
    public void zwiekszObroty() {
        if (Obroty > 0) {
            this.Obroty += 100;
            if (this.Obroty > this.MaxObroty) {
                this.Obroty = this.MaxObroty;
            }
            System.out.println("Obroty: " + this.Obroty);
        } else {
            System.out.println("Nie można zwiększyć obrotów - silnik wyłączony.");
        }
    }
    public void zmniejszObroty() {
        if (Obroty > ) {
            this.Obroty -= 100;
            System.out.println("Obroty: " + this.Obroty);
        } else if (Obroty > 0) {
            System.out.println(".");
        } else {
            System.out.println("Silnik wyłączony.");
        }
    }
}

