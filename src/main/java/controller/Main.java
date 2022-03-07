package controller;
import java.util.Arrays;
import java.util.regex.*;

import model.Monome;
import view.Calc;

public class Main {

    public static void main(String[] args) {
        Calc calc = new Calc();
    }
}
/*for(Monome m1 : polynome1.getMonomes()){
                    for(Monome m2 : polynome2.getMonomes()){
                        if(m1!=null && m2!=null &&(m1.getPow())==m2.getPow()){
                            if(m1.getSign()==m2.getSign()){
                                rC = m1.getCoef()+m2.getCoef();
                            }
                            else{
                                if(m1.getSign() == '-'){
                                    rC = m2.getCoef() - m1.getCoef();
                                }
                                else
                                    rC = m1.getCoef()-m2.getCoef();
                            }
                            if(m1.getSign()==m2.getSign())
                                System.out.println(m1.getSign()+rC);
                            else if(rC!=0 && m1.getCoef()>m2.getCoef() )
                                System.out.print(m1.getSign()+rC);
                            else if(rC!=0)
                                System.out.print(m2.getSign()+rC);
                            if(m1.getPow()>=1)
                                System.out.print("x^"+m1.getPow());
                        }
                    }
                } */