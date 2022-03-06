package view;

import model.ConvPoli;
import model.Polynome;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Calc extends JFrame {
    private JPanel mainForm;
    private JFormattedTextField fP1;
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



        bAdd.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                Polynome polynome1;
                Polynome polynome2;
                polynome1 = ConvPoli.convertP(fP1.getText());
                polynome2 = ConvPoli.convertP(fP2.getText());


            }
        });
    }
}
