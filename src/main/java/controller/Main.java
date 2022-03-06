package controller;
import java.util.Arrays;
import java.util.regex.*;

import model.Monome;
import view.Calc;

public class Main {
    public static boolean isInt(String s) {
        try
        {
            Integer.parseInt(s);
            return true;
        } catch (NumberFormatException ex)
        {
            return false;
        }

    }
    public static void main(String[] args) {
        //Calc calc = new Calc();

        //test

        Monome monome = new Monome(0,0,'-');
        int coef = 0;
        int pow = 0;
        String mon = "5x^10";
        int i = 0;
        if(mon.charAt(i) != '-'){
            monome.setSign('+');
            if(mon.charAt(i) == '+')
                i++;
        }
        else{
            i++;
        }
        int j = i;
        while(isInt(mon.substring(i,j+1))){
            j++;
        }
        coef = Integer.parseInt(mon.substring(i,j));
        System.out.println("coef: "+coef);

        if(mon.substring(j,j+2).equals("x^")){
            i = j+2;
            j = i;
            while(j<mon.length() && isInt(mon.substring(i,j+1))){
                j++;
            }
            pow = Integer.parseInt(mon.substring(i,j));
        }

        System.out.println("power: " + pow);


    }
}
