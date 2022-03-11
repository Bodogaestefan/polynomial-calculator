import model.Monome;
import model.Operations;
import model.Polynome;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import org.junit.jupiter.api.Test;

import model.Operations;
import model.Monome;
import model.Polynome;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

    public class SubOperationTest {
        @Test
        public void substractionTest() {
            ArrayList<Monome> monomes = new ArrayList<Monome>();
            monomes.add(new Monome(1,1,'-'));
            monomes.add(new Monome(1,2,'-'));
            monomes.add(new Monome(1,3,'-'));
            Polynome p1 = new Polynome(monomes);
            Polynome p2 = new Polynome(monomes);
            Polynome p3;
            p3 = Operations.sub(p1,p2);
            System.out.println(Operations.printP(p3));
        }


    }


