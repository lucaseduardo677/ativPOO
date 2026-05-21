package main;

public class Func {
    public String nome;
    public double sal;

    public double nsal() {
        if (sal >= 1 && sal <= 1000) {
            return sal * 1.15;
        }
        if (sal > 1000 && sal <= 1500) {
            return sal * 1.10;
        }
        if (sal > 1500 && sal <= 2000) {
            return sal * 1.05;
        }
        return sal;
    }
}