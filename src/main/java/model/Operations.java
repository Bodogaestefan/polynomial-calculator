package model;

import java.security.cert.PolicyNode;
import java.util.Arrays;
import java.util.Comparator;

public class Operations {

       public static Polynome add(Polynome p1, Polynome p2){
            Monome[] m1 = p1.getMonomes();
            Monome[] m2 = p2.getMonomes();
            Monome[] mr = new Monome[10];
            int i,j;
            i=j=0;
            int r=0;

            while(m1[i]!=null || m2[j]!=null){
                if(m1[i]!=null && m2[j]!=null && m1[i].getPow() == m2[j].getPow()){
                    // do op
                    double coef = m1[i].coef+m2[j].coef;
                    int pow = m1[i].pow;
                    char sign = m1[i].sign;
                    mr[r] = new Monome(coef,pow,sign);
                    System.out.println(mr[r].coef+" "+mr[r].pow);
                    i++;
                    j++;
                    r++;
                }
                else if(m1[i]!=null && (m2[j]==null || m1[i].getPow()>m2[j].getPow())){
                    mr[r] = new Monome(m1[i].coef,m1[i].pow,m1[i].sign);
                    System.out.println(mr[r].coef+" "+mr[r].pow);
                    i++;
                    r++;
                }
                else if(m2[j]!= null){
                    mr[r] = new Monome(m2[j].coef,m2[j].pow,m2[j].sign);
                    System.out.println(mr[r].coef+" "+mr[r].pow);
                    j++;
                    r++;
                }
            }

            Polynome result=new Polynome(mr,0);
            return result;
        }

    public static Polynome sub(Polynome p1, Polynome p2){
        Monome[] m1 = p1.getMonomes();
        Monome[] m2 = p2.getMonomes();
        Monome[] mr = new Monome[10];
        int i,j;
        i=j=0;
        int r=0;

        while(m1[i]!=null || m2[j]!=null){
            if(m1[i]!=null && m2[j]!=null && m1[i].getPow() == m2[j].getPow()){
                // do op
                double coef = m1[i].coef-m2[j].coef;
                int pow = m1[i].pow;
                char sign = m1[i].sign;
                mr[r] = new Monome(coef,pow,sign);
                System.out.println(mr[r].coef+" "+mr[r].pow);
                i++;
                j++;
                r++;
            }
            else if(m1[i]!=null && (m2[j]==null || m1[i].getPow()>m2[j].getPow())){
                mr[r] = new Monome(m1[i].coef,m1[i].pow,m1[i].sign);
                System.out.println(mr[r].coef+" "+mr[r].pow);
                i++;
                r++;
            }
            else if(m2[j]!= null){
                mr[r] = new Monome(-m2[j].coef,m2[j].pow,m2[j].sign);
                System.out.println(mr[r].coef+" "+mr[r].pow);
                j++;
                r++;
            }
        }

        Polynome result=new Polynome(mr,0);
        return result;
    }

    /*public static Monome[] sort(Monome[] m){
           int i,j;
    }*/

    public static Polynome shrink(Polynome p){
        Monome[] r = new Monome[10];
        Monome[] m = p.getMonomes();


        return p;
    }
    public static String printP(Polynome p){
        Monome[] m = p.getMonomes();
        int i=0;
        String result="";
        while(m[i]!=null && i< m.length-1){
            if(m[i]!=null){
                if(m[i].getPow()==0 && m[i].getCoef()!=0.0){
                    if(result!="" && m[i].getCoef()>0)
                        result = result+'+';
                    result = result + m[i].getCoef();
                }
                else if(m[i].getPow() == 1 && m[i].getCoef()!=0.0){
                    if(result!="" && m[1].getCoef()>0)
                        result = result+'+';
                    if(m[i].getCoef()==1.0)
                        result = result +"x";
                    else if(m[i].getCoef()==-1.0)
                        result = result+"-x";
                    else result = result + m[i].getCoef()+"x";
                }
                else if (m[i].getCoef()!=0.0){
                    if (result != "" && m[i].getCoef()>0)
                        result = result + '+';
                    result = result + m[i].getCoef() + "x^" + m[i].getPow();
                }
                if(result.equals(""))
                    result = "0";
            }
            else break;
            i++;
        }
        return result;
    }
}


