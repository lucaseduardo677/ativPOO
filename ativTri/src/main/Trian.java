package main;

public class Trian {
    double a, b, c, area;

    public Trian(double a, double b, double c) {
        this.a = a;
        this.b = b;
        this.c = c;
        this.area = calc();
    }

    double calc() {
        double p = (a + b + c) / 2.0;
        return Math.sqrt(p * (p - a) * (p - b) * (p - c));
    }

    public double getA() {
        return area;
    }
}