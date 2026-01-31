package ödev1;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class form1 extends JFrame {
    private JTextField textField1;
    private JTextField textField2;
    private JButton toplama;
    private JButton cikarma;
    private JButton carpma;
    private JButton bolme;
    private JPanel panel;
    private JLabel label;
    float sayi1,sayi2;
    float sonuc;

    form1(){
        add(panel);
        setSize(500,500);
        setTitle("ödev1-dört işlem-Vefa YILDIZ-23410051042");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);


        toplama.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                sayi1=Float.parseFloat(textField1.getText());
                sayi2=Float.parseFloat(textField2.getText());
                sonuc=sayi1+sayi2;
                label.setText(sonuc+"");

            }
        });
        cikarma.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                sayi1=Float.parseFloat(textField1.getText());
                sayi2=Float.parseFloat(textField2.getText());
                sonuc=sayi1-sayi2;
                label.setText(sonuc+"");

            }
        });
        carpma.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                sayi1=Float.parseFloat(textField1.getText());
                sayi2=Float.parseFloat(textField2.getText());
                sonuc=sayi1*sayi2;
                label.setText(sonuc+"");

            }
        });
        bolme.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                sayi1=Float.parseFloat(textField1.getText());
                sayi2=Float.parseFloat(textField2.getText());
                if (sayi2==0){
                    label.setText(String.valueOf("sayı 1 sıfıra(0) bölünemez"));
                }else{
                    label.setText(String.valueOf(sayi1/sayi2));
                }

            }
        });
    }
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                form1 frame = new form1();
                frame.setVisible(true);
            }
        });
    }
}
