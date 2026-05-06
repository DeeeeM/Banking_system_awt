import java.awt.*;
import java.awt.event.*;

public class javaprac implements ActionListener {
    Label a1,a2,a3,a4,a5,a6,a7, a8, a9, a10, a11, a12, a13, a14;
    TextField b1,b2,b3,b6,b7;
    CheckboxGroup cbg;
    Checkbox cb1,cb2,cb3;
    Choice c1;
    Button d1;

    javaprac() {
        Frame f = new Frame("PRACTICALS");
        a1= new Label("Enter Name");
        a1.setBounds(30,100,70,30);
        f.add(a1);

        a2=new Label("Enter Email");
        a2.setBounds(30,130,70,30);
        f.add(a2);

        a3=new Label("Contact Number");
        a3.setBounds(30,160,90,30);
        f.add(a3);

        a4=new Label("Select Gender");
        a4.setBounds(30,190,90,30);
        f.add(a4);

        a5=new Label("Select Country");
        a5.setBounds(30,220,90,30);
        f.add(a5);

        a6=new Label("Enter Password");
        a6.setBounds(30,250,90,30);
        f.add(a6);

        a7=new Label("Re-Enter Password");
        a7.setBounds(30,280,120,30);
        f.add(a7);


        b1=new TextField();
        b1.setBounds(150,100,200,20);
        f.add(b1);

        b2=new TextField();
        b2.setBounds(150,130,200,20);
        f.add(b2);

        b3=new TextField();
        b3.setBounds(150,160,200,20);
        f.add(b3);

        b6=new TextField();
        b6.setBounds(150,250,200,20);
        b6.setEchoChar('*');
        f.add(b6);

        b7=new TextField();
        b7.setBounds(150,280,200,20);
        b7.setEchoChar('*');
        f.add(b7);

        cbg = new CheckboxGroup();
        cb1=new Checkbox("Male",cbg,false);
        cb2=new Checkbox("Female",cbg,false);
        cb3=new Checkbox("Other",cbg,false);
        cb1.setBounds(150,190,50,30);
        cb2.setBounds(200,190,55,30);
        cb3.setBounds(260,190,50,30);
        f.add(cb1);
        f.add(cb2);
        f.add(cb3);

        c1=new Choice();
        c1.add("United States");
        c1.add("India");
        c1.add("United kingdom");
        c1.add("Canada");
        c1.add("China");
        c1.setBounds(150,220,100,30);
        f.add(c1);

        d1 =new Button("Register");
        d1.setBounds(200,320,100,30);
        f.add(d1);

        d1.addActionListener(this);

        a8=new Label();
        a8.setBounds(200,360,140,30);
        f.add(a8);

        a9=new Label();
        a9.setBounds(200,400,140,30);
        f.add(a9);

        a10=new Label();
        a10.setBounds(200,440,140,30);
        f.add(a10);

        a11=new Label();
        a11.setBounds(200,480,140,30);
        f.add(a11);

        a12=new Label();
        a12.setBounds(200,520,140,30);
        f.add(a12);

        a13=new Label();
        a13.setBounds(200,560,140,30);
        f.add(a13);

        a14=new Label();
        a14.setBounds(200,600,140,30);
        f.add(a14);

        f.setBackground(Color.GRAY);
        f.setSize(550, 700);
        f.setLayout(null);
        f.setVisible(true);
        f.addWindowListener((WindowListener) new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                f.dispose();
            }
        });


    }

    public void actionPerformed(ActionEvent e)
    {
        if (e.getSource()==d1)
        {
            String g;
            if(cb1.getState()) g = "Male";
            else if(cb2.getState()) g = "Female";
            else g = "others";
            a8.setText("Name: " + b1.getText());
            a9.setText("Email: " + b2.getText());
            a10.setText("Number: " + b3.getText());
            a11.setText("Gender: " + g);
            a12.setText("Country: " + c1.getSelectedItem());
        }
    }

    public static void main(String[] args) {
        new javaprac();
    }
}