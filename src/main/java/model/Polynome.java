package model;

import java.util.ArrayList;

public class Polynome {
    ArrayList<Monome> monomes;

    public Polynome(ArrayList<Monome> monomes) {
        this.monomes = monomes;
    }

    public ArrayList<Monome> getMonomes() {
        return monomes;
    }

    public void setMonomes(ArrayList<Monome> monomes) {
        this.monomes = monomes;
    }
}
