package model;

import java.security.cert.PolicyNode;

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

}
