/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bankmanagmentsystem;


import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;

public class withdrawl extends JFrame implements ActionListener{
    
    JTextField amount;
    JButton withdraw,Back;
    String pin;
    withdrawl(String pin){
        this.pin=pin;
        setLayout(null);
        ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("icons/atm.jpg"));
        Image i2=i1.getImage().getScaledInstance(900,900,Image.SCALE_DEFAULT);
        ImageIcon i3=new ImageIcon(i2);
        JLabel image=new JLabel(i3);
        image.setBounds(0,0,900,900);
        add(image);
        
        JLabel text=new JLabel("Enter the amount you want to withdrawl");
        text.setForeground(Color.WHITE);
        text.setFont(new Font("System",Font.BOLD,16));
        text.setBounds(170,300,400,20);
        image.add(text);
        
        amount=new JTextField();
        amount.setFont(new Font("Raleway",Font.BOLD,24));
        amount.setBounds(170,350,320,20);
        image.add(amount);
        
        withdraw=new JButton("withdrawl");
        withdraw.setBounds(355,485,150,30);
        withdraw.addActionListener(this);
        image.add(withdraw);
        
        Back=new JButton("Back");
        Back.setBounds(355,520,150,30);
        Back.addActionListener(this);
        image.add(Back);
        
        setSize(900,900);
        setLocation(300,0);
        setVisible(true);
       }
        public void actionPerformed(ActionEvent ae){
             if(ae.getSource()==withdraw){
                String number = amount.getText();
                Date date = new Date();
                if(number.equals("")){
                JOptionPane.showMessageDialog(null,"Please enter the amount you want to withdrawl");
}else{
                    try{
                    Conn conn=new Conn();
                    String query="insert into bank values('"+pin+"','"+date+"','withdrawl','"+number+"')";
                    conn.s.executeUpdate(query);
                    JOptionPane.showMessageDialog(null,"Rs "+number+" withdraw Succesfullyy");
                    setVisible(false);
                    new Transaction(pin).setVisible(true);
                    
                    }catch(Exception e){
                        System.out.println(e);
                    }
                }
                
            }else if(ae.getSource()==Back){
                setVisible(true);
                new Transaction(pin).setVisible(true);
            }
    }
    public static void main(String[]args){
        new withdrawl("");
        
    }
}
