import java.awt.*;
import java.awt.event.*;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;

public class Details extends Frame implements ActionListener {

Label l1;l2;l3;l4;l5;l6;l7;
TextField t1;t2;t3;t6;t7;
CheckboxGroup cbg;
Checkbox cb1;cb2;cb3;
Choice c1;
Button b1;
    
public Details() {
        Frame f1 = new Frame();
        Label l1= new Label("Enter Name");
        Label l2=new Label("Enter Email");
        Label l3=new Label("Contact Number");
        Label l4=new Label("Select Gender");
        Label l5=new Label("Select Country");
        Label l6=new Label("Enter Password");
        Label l7=new Label("Re-Enter Password");


        l1.setBounds(30,100,70,30);
        l2.setBounds(30,130,70,30);
        l3.setBounds(30,160,90,30);
        l4.setBounds(30,190,90,30);
        l5.setBounds(30,220,90,30);
        l6.setBounds(30,250,90,30);
        l7.setBounds(30,280,120,30);

        TextField t1=new TextField();
        TextField t2=new TextField();
        TextField t3=new TextField();
        TextField t6=new TextField();
        TextField t7=new TextField();

        t1.setBounds(150,100,200,20);
        t2.setBounds(150,130,200,20);
        t3.setBounds(150,160,200,20);
        t6.setBounds(150,250,200,20);
        t7.setBounds(150,280,200,20);

        CheckboxGroup cbg = new CheckboxGroup();
        Checkbox cb1=new Checkbox("Male",cbg,false);
        Checkbox cb2=new Checkbox("Female",cbg,false);
        Checkbox cb3=new Checkbox("Other",cbg,false);


        cb1.setBounds(150,190,50,30);
        cb2.setBounds(200,190,55,30);
        cb3.setBounds(260,190,50,30);



      Choice c1=new Choice();
      c1.add("United States");
      c1.add("India");
      c1.add("United kingdom");
      c1.add("Canada");
      c1.add("China");


      c1.setBounds(150,220,100,30);
      TextArea print = new TextArea();
      print.setBounds(50,370,400,150);

      Button b1=new Button("Register");
      b1.setBounds(200,320,100,30);
      b1.addActionListener(new ActionListener() {
        public void actionPerformed(ActionEvent ae) {
            String g;
            if(cb1.getState()) g = "Male";
            else if(cb2.getState()) g = "Female";
            else g = "others";
            print.setText(t1.getText()+"\n"+t2.getText()+"\n"+t3.getText()+"\n"+g+"\n"+c1.getSelectedItem()+"\n"+t6.getText()+"\n"+t7.getText());
        }
    });



        f1.add(l1);
        f1.add(l2);
        f1.add(l3);
        f1.add(l4);
        f1.add(l5);
        f1.add(l6);
        f1.add(l7);
        f1.add(t1);
        f1.add(t2);
        f1.add(t3);
        f1.add(t6);
        f1.add(t7);
        f1.add(c1);
        f1.add(cb1);
        f1.add(cb2);
        f1.add(cb3);
        f1.add(b1);
        f1.add(print);
      

        f1.setBackground(Color.GRAY);
        f1.setSize(500, 500);
        f1.setLayout(null);
        f1.setVisible(true);
        f1.addWindowListener((WindowListener) new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                f1.dispose();
            }
        });
        		

    }

    public static void main(String[] args) {
    	 Details ob1 = new Details();
    }
}