import java.awt.*;
import java.awt.Color;
import java.awt.event.*;

public class awtdemo 
{
public static void main(String args[])
{

Frame f=new Frame();

Label l1=new Label("Enter Your Name ");
l1.setBounds(20,40,120,20);
f.add(l1);

TextField t1=new TextField();
t1.setBounds(160,40,90,20);
f.add(t1);


Label l2=new Label("Enter Your Address");
l2.setBounds(20,70,120,20);
f.add(l2);

TextField t2=new TextField();
t2.setBounds(160,70,90,20);
f.add(t2);

Label l3=new Label("Select Your City");
l3.setBounds(20,100,120,20);
f.add(l3);

Choice ch=new Choice();
ch.setBounds(160,100,120,20);
ch.add("Mumbai");
ch.add("Delhi");
ch.add("Chennai");
ch.add("Banglore");
ch.add("Kolkata");
ch.add("Kota");
ch.add("Indore");
ch.add("Chandigarh");
f.add(ch);

Label l4=new Label("Select Your Favourite Games");
l4.setBounds(20,130,170,20);
f.add(l4);

Checkbox cb=new Checkbox("Cricket");
cb.setBounds(200,130,70,20);
f.add(cb);
Checkbox cb1=new Checkbox("Tennis");
cb1.setBounds(280,130,70,20);
f.add(cb1);

Checkbox cb2=new Checkbox("Football");
cb2.setBounds(360,130,70,20);
f.add(cb2);

Label l5=new Label("Select Your Gender");
l5.setBounds(20,160,120,20);
f.add(l5);

CheckboxGroup cg=new CheckboxGroup();

Checkbox cbb1=new Checkbox("Male",cg,false);
cbb1.setBounds(150,160,50,20);
f.add(cbb1);
cbb1.setForeground(Color.red);


Checkbox cbb2=new Checkbox("Female",cg,false);
cbb2.setBounds(200,160,70,20);
f.add(cbb2);
cbb2.setForeground(Color.red);


l1.setForeground(Color.blue);
l2.setForeground(Color.blue);
l3.setForeground(Color.blue);
l4.setForeground(Color.blue);
l5.setForeground(Color.blue);

Label l6=new Label(" ");
l6.setBounds(20,220,200,20);
f.add(l6);

Label l7=new Label("");
l7.setBounds(20,250,200,20);
f.add(l7);

Label l8=new Label("");
l8.setBounds(20,280,200,20);
f.add(l8);

Label l9=new Label("");
l9.setBounds(20,310,200,20);
f.add(l9);


Label l10=new Label("");
l10.setBounds(20,340,200,20);
f.add(l10);

Button b1=new Button("Submit Values");
b1.setBounds(140,190,100,20);
f.add(b1);
b1.addActionListener(new ActionListener()
{
public void actionPerformed(ActionEvent e)
{
String s1 = t1.getText(); 
String s2 = t2.getText();
l6.setText("Your Name is "+s1);
l7.setText("Your Address is "+s2);
l8.setText("Your City is ");
l9.setText("Your Fav Sport is ");
l10.setText("Your Gender is ");
}
});
f.setSize(500,500);
f.setLayout(new BorderLayout());
f.setVisible(true);


}

}
