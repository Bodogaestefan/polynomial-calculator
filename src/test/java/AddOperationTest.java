
import org.junit.jupiter.api.Test;

import model.Operations;
import model.Monome;
import model.Polynome;
import org.junit.jupiter.api.Test;

public class AddOperationTest {
    @Test
    public void additionTest() {
        Monome[] monomes = new Monome[10];
        Monome m1 = new Monome(1,1,'-');
        Monome m2 = new Monome(1,2,'-');
        Monome m3 = new Monome(1,3,'-');
        monomes[0] = m1;
        monomes[1] = m2;
        monomes[2] = m3;
        Polynome p1 = new Polynome(monomes,1);
        Polynome p2 = new Polynome(monomes,1);
        Polynome p3;
        p3 = Operations.add(p1,p2);
        System.out.println(Operations.printP(p3));


    }


}
