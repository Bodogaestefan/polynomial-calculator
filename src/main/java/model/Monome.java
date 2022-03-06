package model;

public class Monome {
    int coef;
    int pow;
    char sign;

    public Monome(int coef, int pow, char sign) {
        this.coef = coef;
        this.pow = pow;
        this.sign = sign;
    }

    public int getCoef() {
        return coef;
    }

    public void setCoef(int coef) {
        this.coef = coef;
    }

    public int getPow() {
        return pow;
    }

    public void setPow(int pow) {
        this.pow = pow;
    }

    public char getSign() {
        return sign;
    }

    public void setSign(char sign) {
        this.sign = sign;
    }
}
