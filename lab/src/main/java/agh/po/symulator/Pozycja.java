package agh.po.symulator;

public class Pozycja {
    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    private double x;
    private double y;
    public Pozycja() {
        this.x = 0;
        this.y = 0;
    }

    public Pozycja(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public double odlegloscDo(Pozycja cel) {
        double dx = cel.x - this.x;
        double dy = cel.y - this.y;

        return Math.sqrt(dx * dx + dy * dy);
    }

    public boolean przemiesc(double dt, int v, Pozycja cel) {
        if (v < 0 || dt < 0) {
            throw new IllegalArgumentException("Prędkość i czas nie mogą być ujemne.");
        }

        double dx = cel.x - this.x;
        double dy = cel.y - this.y;

        double droga = odlegloscDo(cel);
        double skok = v * dt;

        if (droga == 0 || skok >= droga) {
            this.x = cel.x;
            this.y = cel.y;
            return true;
        }

        this.x += (dx / droga) * skok;
        this.y += (dy / droga) * skok;

        return false;
    }
}
