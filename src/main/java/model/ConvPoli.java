package model;

import java.security.cert.PolicyNode;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ConvPoli {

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

        public static Monome splitMonome(String mon) {
            Monome monome = new Monome(0,0,'-');
            int coef = 0;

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
            System.out.println(coef);

            return monome;
        }
       public static Polynome convertP(String exp) {
           Pattern pattern = Pattern.compile("([+-]?[^-+]+)");
           Matcher matcher = pattern.matcher(exp);

           int x = 0;
           while (matcher.find()) {
               x = x + 1;
               System.out.println("Group " + x + ": " + matcher.group(1));
           }
           Monome[] monomes = new Monome[10];
           Polynome polynome = new Polynome(monomes,0);
           return polynome;
       }


}
