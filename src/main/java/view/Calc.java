package view;

import model.ConvPoli;
import model.Monome;
import model.Operations;
import model.Polynome;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Calc extends JFrame {
    private JPanel mainForm;
    public JFormattedTextField fP1;
    private JFormattedTextField fP2;
    private JLabel lP1;
    private JLabel lP2;
    private JButton bMulti;
    private JButton bSubstract;
    private JButton bDivide;
    private JButton bMod;
    private JButton bAdd;
    private JButton bExit;



    public Calc(){
        setContentPane(mainForm);
        setDefaultCloseOperation(HIDE_ON_CLOSE);
        setSize(500,500);
        setVisible(true);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        class printP{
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

        bAdd.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                Polynome polynome1;
                Polynome polynome2;
                Polynome r;
                polynome1 = ConvPoli.convertP(fP1.getText());
                polynome2 = ConvPoli.convertP(fP2.getText());
                r = Operations.add(polynome1,polynome2);
                fP1.setText(printP.printP(r));


            }
        });
        bSubstract.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Polynome polynome1;
                Polynome polynome2;
                Polynome r;
                polynome1 = ConvPoli.convertP(fP1.getText());
                polynome2 = ConvPoli.convertP(fP2.getText());
                r = Operations.sub(polynome1,polynome2);
                fP1.setText(printP.printP(r));
            }
        });
        bExit.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });
        bMulti.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Polynome polynome1;
                Polynome polynome2;
                Polynome r;
                polynome1 = ConvPoli.convertP(fP1.getText());
                r = Operations.shrink(polynome1);
                fP1.setText(printP.printP(r));
            }
        });
    }
}
