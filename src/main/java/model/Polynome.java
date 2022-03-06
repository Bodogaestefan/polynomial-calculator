package model;

public class Polynome {
    Monome[] monomes;
    int bigPower;

    public Polynome(Monome[] monomes, int bigPower) {
        this.monomes = monomes;
        this.bigPower = bigPower;
    }

    public Monome[] getMonomes() {
        return monomes;
    }

    public void setMonomes(Monome[] monomes) {
        this.monomes = monomes;
    }

    public int getBigPower() {
        return bigPower;
    }

    public void setBigPower(int bigPower) {
        this.bigPower = bigPower;
    }
}
