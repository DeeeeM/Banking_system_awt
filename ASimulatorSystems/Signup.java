package ASimulatorSystem;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.sql.*;
import com.toedter.calendar.DateChooser;
import java.util.*;

public class Signup extends JFrame implements ActionListener{
    
    Label l1,l2,l3,l4,l5,l6,l7,l8,l9,l10,l11,l12,l13,l14,l15;
    TextField t1,t2,t3,t4,t5,t6,t7;
    Choice r1 = new Choice();
    Choice r2 = new Choice();
    Button b;
    DateChooser dateChooser;
    
    
    Random ran = new Random();
    long first4 = (ran.nextLong() % 9000L) + 1000L;
    String first = "" + Math.abs(first4);
    
    Signup(){
        
        setTitle("NEW ACCOUNT APPLICATION FORM");
        
        Label l11 = new Label(i3);
        l11.setBounds(20, 0, 100, 100);
        add(l11);
        
        l1 = new Label("APPLICATION FORM NO. "+first);
        l1.setFont(new Font("Raleway", Font.BOLD, 38));
        
        l2 = new Label("Page 1: Personal Details");
        l2.setFont(new Font("Raleway", Font.BOLD, 22));
        
        l3 = new Label("Name:");
        l3.setFont(new Font("Raleway", Font.BOLD, 20));
        
        l4 = new Label("Father's Name:");
        l4.setFont(new Font("Raleway", Font.BOLD, 20));
        
        l5 = new Label("Date of Birth:");
        l5.setFont(new Font("Raleway", Font.BOLD, 20));
        
        l6 = new Label("Gender:");
        l6.setFont(new Font("Raleway", Font.BOLD, 20));
        
        l7 = new Label("Email Address:");
        l7.setFont(new Font("Raleway", Font.BOLD, 20));
        
        l8 = new Label("Marital Status:");
        l8.setFont(new Font("Raleway", Font.BOLD, 20));
        
        l9 = new Label("Address:");
        l9.setFont(new Font("Raleway", Font.BOLD, 20));
        
        l10 = new Label("City:");
        l10.setFont(new Font("Raleway", Font.BOLD, 20));
        
        l11 = new Label("Pin Code:");
        l11.setFont(new Font("Raleway", Font.BOLD, 20));
        
        l12 = new Label("State:");
        l12.setFont(new Font("Raleway", Font.BOLD, 20));
        
        l13 = new Label("Date");
        l13.setFont(new Font("Raleway", Font.BOLD, 14));
        
        l14 = new Label("Month");
        l14.setFont(new Font("Raleway", Font.BOLD, 14));
        
        l15 = new Label("Year");
        l15.setFont(new Font("Raleway", Font.BOLD, 14));
        
        
        t1 = new TextField();
        t1.setFont(new Font("Raleway", Font.BOLD, 14));
        
        t2 = new TextField();
        t2.setFont(new Font("Raleway", Font.BOLD, 14));
        
        t3 = new TextField();
        t3.setFont(new Font("Raleway", Font.BOLD, 14));
        
        t4 = new TextField();
        t4.setFont(new Font("Raleway", Font.BOLD, 14));
        
        t5 = new TextField();
        t5.setFont(new Font("Raleway", Font.BOLD, 14));
        
        t6 = new TextField();
        t6.setFont(new Font("Raleway", Font.BOLD, 14));
        
        t7 = new TextField();
        t7.setFont(new Font("Raleway", Font.BOLD, 14));
        
       
        
        b = new Button("Next");
        b.setFont(new Font("Raleway", Font.BOLD, 14));
        b.setBackground(Color.BLACK);
        b.setForeground(Color.WHITE);
        
        r1.add("Male");
        r1.add("Female");
        r1.setBackground(Color.WHITE);
        r1.setFont(new Font("Raleway", Font.BOLD, 14));
        
        r2.add("Married");
        r2.add("UnMarried");
        r2.add("Other");
        r2.setBackground(Color.WHITE);
        r2.setFont(new Font("Raleway", Font.BOLD, 14));
        
        dateChooser = new DateChooser();
	//dateChooser.setBorder(new LineBorder(new Color(0, 0, 0), 1, true));
	dateChooser.setForeground(new Color(105, 105, 105));
	dateChooser.setBounds(137, 337, 200, 29);
	add(dateChooser);
        
        setLayout(null);
        l1.setBounds(140,20,600,40);
        add(l1);
        
        l2.setBounds(290,80,600,30);
        add(l2);
        
        l3.setBounds(100,140,100,30);
        add(l3);
        
        t1.setBounds(300,140,400,30);
        add(t1);
        
        l4.setBounds(100,190,200,30);
        add(l4);
        
        t2.setBounds(300,190,400,30);
        add(t2);
        
        l5.setBounds(100,240,200,30);
        add(l5);
        
        dateChooser.setBounds(300, 240, 400, 30);
        
        l6.setBounds(100,290,200,30);
        add(l6);
        
        r1.setBounds(300,290,60,30);
        add(r1);
        
        r2.setBounds(450,290,90,30);
        add(r2);
        
        l7.setBounds(100,340,200,30);
        add(l7);
        
        t3.setBounds(300,340,400,30);
        add(t3);
        
        l8.setBounds(100,390,200,30);
        add(l8);
        
        l9.setBounds(100,440,200,30);
        add(l9);
        
        t4.setBounds(300,440,400,30);
        add(t4);
        
        l10.setBounds(100,490,200,30);
        add(l10);
        
        t5.setBounds(300,490,400,30);
        add(t5);
        
        l11.setBounds(100,540,200,30);
        add(l11);
        
        t6.setBounds(300,540,400,30);
        add(t6);
        
        l12.setBounds(100,590,200,30);
        add(l12);
        
        t7.setBounds(300,590,400,30);
        add(t7);
        
        b.setBounds(620,660,80,30);
        add(b);
        
        b.addActionListener(this); 
        
        getContentPane().setBackground(Color.WHITE);
        
        setSize(850,800);
        setLocation(500,120);
        setVisible(true);
    }
    
    public void actionPerformed(ActionEvent ae){
        
        String formno = first;
        String name = t1.getText();
        String fname = t2.getText();
        String dob = ((TextField) dateChooser.getDateEditor().getUiComponent()).getText();
        String gender = r1.getItem(r1.getSelectedIndex());
        String email = t3.getText();
        String marital = r2.getItem(r2.getSelectedIndex());      
        String address = t4.getText();
        String city = t5.getText();
        String pincode = t6.getText();
        String state = t7.getText();
        

        try{
           
            if(t6.getText().equals("")){
                JOptionPane.showMessageDialog(null, "Fill all the required fields");
            }else{
                Conn c1 = new Conn();
                String q1 = "insert into signup values('"+formno+"','"+name+"','"+fname+"','"+dob+"','"+gender+"','"+email+"','"+marital+"','"+address+"','"+city+"','"+pincode+"','"+state+"')";
                c1.s.executeUpdate(q1);
                
                new Signup2(first).setVisible(true);
                setVisible(false);
            }
            
        }catch(Exception e){
             e.printStackTrace();
        }
        
    }
    
    
    public static void main(String[] args){
        new Signup().setVisible(true);
    }
}
