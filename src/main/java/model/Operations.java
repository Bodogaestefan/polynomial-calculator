package model;

import java.security.cert.PolicyNode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;

public class Operations {

       public static Polynome add(Polynome p1, Polynome p2){
            ArrayList<Monome> m1 = p1.getMonomes();
            ArrayList<Monome> m2 = p2.getMonomes();
            ArrayList<Monome> mr = new ArrayList<Monome>();
            Monome m = new Monome(0,0,'+');
            int i=0,j=0;

           while (i<m1.size() && j<m2.size()){

               if(m1.get(i).pow == m2.get(j).pow){
                   m = new Monome(0,0,'+');
                   m.coef = m1.get(i).coef+m2.get(j).coef; //power is the same for both polynomials
                   m.pow = m1.get(i).pow;
                   mr.add(m);
                   i++;
                   j++;
               }
               else if(m1.get(i).pow>m2.get(j).pow){//m1 has bigger power at the current item
                   m = new Monome(0,0,'+');
                   m.coef = m1.get(i).coef;
                   m.pow = m1.get(i).pow;
                   mr.add(m);
                   i++;
               }
               else if(m1.get(i).pow<m2.get(j).pow){//m2 has bigger power at the current item
                   m = new Monome(0,0,'+');
                   m.coef = m2.get(j).coef;
                   m.pow = m2.get(j).pow;
                   mr.add(m);
                   j++;
               }
               System.out.println(m.coef);
           }

           while(i<m1.size()){
               m = new Monome(0,0,'+');
               m.coef = m1.get(i).coef; //remaining m1 monomes
               m.pow = m1.get(i).pow;
               mr.add(m);
               i++;
               System.out.println(m.coef);
           }
           while(j<m2.size()){
               m = new Monome(0,0,'+');
               m.coef = m2.get(j).coef;   //remaining m2 monomes
               m.pow = m2.get(j).pow;
               mr.add(m);
               j++;
               System.out.println(m.coef);
           }

            Polynome result=new Polynome(mr);
            return result;
        }

    public static Polynome sub(Polynome p1, Polynome p2){
        ArrayList<Monome> m1 = p1.getMonomes();
        ArrayList<Monome> m2 = p2.getMonomes();
        ArrayList<Monome> mr = new ArrayList<Monome>();
        Monome m = new Monome(0,0,'+');
        int i=0,j=0;

        while (i<m1.size() && j<m2.size()){

            if(m1.get(i).pow == m2.get(j).pow){
                m = new Monome(0,0,'+');
                m.coef = m1.get(i).coef-m2.get(j).coef; //power is the same for both polynomials
                m.pow = m1.get(i).pow;
                mr.add(m);
                i++;
                j++;
            }
            else if(m1.get(i).pow>m2.get(j).pow){//m1 has bigger power at the current item
                m = new Monome(0,0,'+');
                m.coef = m1.get(i).coef;
                m.pow = m1.get(i).pow;
                mr.add(m);
                i++;
            }
            else if(m1.get(i).pow<m2.get(j).pow){//m2 has bigger power at the current item
                m = new Monome(0,0,'+');
                m.coef = -m2.get(j).coef;
                m.pow = m2.get(j).pow;
                mr.add(m);
                j++;
            }
            System.out.println(m.coef);
        }

        while(i<m1.size()){
            m = new Monome(0,0,'+');
            m.coef = m1.get(i).coef;   //remaining m1 monomes
            m.pow = m1.get(i).pow;
            mr.add(m);
            i++;
            System.out.println(m.coef);
        }
        while(j<m2.size()){
            m = new Monome(0,0,'+');
            m.coef = -m2.get(j).coef;    //remaining m2 monomes
            m.pow = m2.get(j).pow;
            mr.add(m);
            j++;
            System.out.println(m.coef);
        }
        Polynome result=new Polynome(mr);
        return result;
    }

    public static String printP(Polynome p){
        ArrayList<Monome> m = p.getMonomes();
        int i=0;
        String result="";
        while(i < m.size()){
            if(m.get(i).getPow()==0 && m.get(i).getCoef()!=0.0){  // 4
                if(result!="" && m.get(i).getCoef()>0) //...+4
                    result = result+'+';
                result = result + m.get(i).getCoef();
            }
            else if(m.get(i).getPow() == 1 && m.get(i).getCoef()!=0.0){ //x
                if(result!="" && m.get(i).getCoef()>0) ///+2x
                    result = result+'+';
                if(m.get(i).getCoef()==1.0)
                    result = result +"x";
                else if(m.get(i).getCoef()==-1.0)
                    result = result+"-x";
                else result = result + m.get(i).getCoef()+"x";
            }
            else if (m.get(i).getCoef()!=0.0){
                if (result != "" && m.get(i).getCoef()>0)
                    result = result + '+';
                result = result + m.get(i).getCoef() + "x^" + m.get(i).getPow();
            }
            if(result.equals(""))
                result = "0";
            i++;
        }
        return result;
    }
}


