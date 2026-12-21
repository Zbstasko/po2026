package agh.po.symulator;

public class main {
    public static void main(String[] args)
    {

        Pozycja p = new Pozycja(0, 0);
        p.przemiesc(0.1, 10, new Pozycja(3, 4));
        System.out.println("Pozycja po kroku: " + p);

        Silnik silnik = new Silnik("V8", 200, 5000, 6000);
        silnik.uruchom();
        silnik.zwiekszObroty();
        System.out.println("Obroty: " + silnik.());


        Sprzęgło sprzeglo = new Sprzęgło("Sachs", 10, 800);
        Skrzyniabiegow skrzynia = new Skrzyniabiegow("ZF", 50, 3000, 5);

        try
        {
            sprzeglo.wcisnij();
            skrzynia.zwiekszbieg();
            sprzeglo.zwolnij();
            System.out.println("Bieg: " + skrzynia.());
        }
        catch (Exception e)
        {
            System.out.println("Wyjatek: " + e.getMessage());
        }

        try
        {
            skrzynia.zwiekszbieg();
        }
        catch (Exception e)
        {
            System.out.println("Wyjatek: " + e.getMessage());
        }
    }
}
