
package bankmanagmentsystem;




import javax.swing.*;
import java.awt.*;
import java.awt.event.*;


public class SignupTwo extends JFrame implements ActionListener{
     
     JTextField pan,aadhar;
     JButton next;
     JRadioButton syes,sno,eyes,eno;
     JComboBox religion,category,occupation,education,income;
     String formno;
    SignupTwo(String formno){
        this.formno=formno;
        setLayout(null);
        
        setTitle("NEW ACCOUNT APPLICATION FORM:PAGE2");
        
        
        
        
        JLabel additionalDetails=new JLabel("PAGE2:ADDITIONAL DETAILS ");
        additionalDetails.setFont(new Font("Raleway", Font.BOLD,22));
        additionalDetails.setBounds(290,80,400,30);
        add(additionalDetails);
 
        JLabel name=new JLabel("RELIGION:");
        name.setFont(new Font("Raleway", Font.BOLD,20));
        name.setBounds(100,140,100,30);
        add(name);
        
        
        String valReligion[]={"Hindu", "Muslim", "Sikh", "Chiristan", "Other"};
         religion =new JComboBox(valReligion);
        religion.setBounds(300,140,400,30);
        religion.setBackground(Color.WHITE);
        add(religion);
        
        JLabel Fname=new JLabel("CATEGORY: ");
        Fname.setFont(new Font("Raleway", Font.BOLD,20));
        Fname.setBounds(100,190,200,30);
        add(Fname);
          String valcategory[]={"genearl", "obc", "sc", "st", "other"};
         category =new JComboBox(valcategory);
        category.setBounds(300,190,400,30);
        category.setBackground(Color.WHITE);
        add(category);
        
        JLabel DOB=new JLabel("INCOME: ");
        DOB.setFont(new Font("Raleway", Font.BOLD,20));
        DOB.setBounds(100,240,200,30);
        add(DOB);
        String incomecategory[]={"NULL", "<1,50,000", "<2,50,000", "<5,00,000", "upto 10,00,000"};
          income =new JComboBox(incomecategory);
        income .setBounds(300,240,400,30);
        income .setBackground(Color.WHITE);
        add(income);
        
        JLabel gender=new JLabel("EDUCATION: ");
        gender.setFont(new Font("Raleway", Font.BOLD,20));
        gender.setBounds(100,290,200,30);
        add(gender);
         
        JLabel email=new JLabel("QUALIFICATION: ");
        email.setFont(new Font("Raleway", Font.BOLD,20));
        email.setBounds(100,315,200,30);
        add(email);
        String educationValues[]={"Non-graduation", "gradudation", "post graduation", "doctrate", "others"};
         education =new JComboBox(educationValues);
        education .setBounds(300,315,400,30);
        education .setBackground(Color.WHITE);
        add(education);
        

        
        
        JLabel marital =new JLabel("OCCUPATION: ");
        marital.setFont(new Font("Raleway", Font.BOLD,20));
        marital.setBounds(100,390,200,30);
        add(marital);
         String occupationValues[]={"student", "salaried", "buissness", "self-employed", "retired"};
         occupation =new JComboBox(occupationValues);
        occupation .setBounds(300,390,400,30);
        occupation .setBackground(Color.WHITE);
        add(occupation);
         
        
        
        
         JLabel Address=new JLabel("PAN: ");
        Address.setFont(new Font("Raleway", Font.BOLD,20));
        Address.setBounds(100,440,200,30);
        add(Address);
        
         pan =new JTextField();
        pan.setFont(new Font("Raleway",Font.BOLD,14));
        pan.setBounds(300,440,400,30);
        add(pan);
        
        JLabel city =new JLabel("Aadhar Number :");
         city.setFont(new Font("Raleway", Font.BOLD,20));
        city.setBounds(100,490,200,30);
        add(city);
        
       aadhar =new JTextField();
        aadhar.setFont(new Font("Raleway", Font.BOLD,20));
        aadhar.setBounds(300,490,200,30);
        add(aadhar);
        
        
        
        JLabel state=new JLabel("SENOIR CITIZEN: ");
        state.setFont(new Font("Raleway", Font.BOLD,20));
        state.setBounds(100,540,200,30);
        add(state);
        
        syes=new JRadioButton("yes");
        syes.setBounds(300,540,100,30);
        syes.setBackground(Color.WHITE);
        add(syes);
        
        sno=new JRadioButton("No");
        sno.setBounds(450,540,100,30);
        sno.setBackground(Color.WHITE);
        add(sno);
        
         ButtonGroup maritalgroup=new ButtonGroup();
         maritalgroup.add(syes);
         maritalgroup.add(sno);
       
        JLabel pin=new JLabel("EXISTINGACCOUNT:");
        pin.setFont(new Font("Raleway", Font.BOLD,20));
        pin.setBounds(100,590,200,30);
        add(pin);
        
          eyes=new JRadioButton("yes");
        eyes.setBounds(300,590,100,30);
        eyes.setBackground(Color.WHITE);
        add(eyes);
        
        eno=new JRadioButton("No");
        eno.setBounds(450,590,100,30);
        eno.setBackground(Color.WHITE);
        add(eno);
        
         ButtonGroup emaritalgroup=new ButtonGroup();
         emaritalgroup.add(eyes);
         emaritalgroup.add(eno);
        
         next=new JButton("Next");
        next.setBackground(Color.BLACK);
        next.setForeground(Color.WHITE);
        next.setFont(new Font("Raleway",Font.BOLD,14));
        next.setBounds(620,660 ,80,30);
        next.addActionListener(this);
        add(next);
        
        getContentPane().setBackground(Color.WHITE);
        setSize(850,800);
        setLocation(350,10);
        setVisible(true);
    }
    public void actionPerformed(ActionEvent ae){
        
        String sreligion=(String)religion.getSelectedItem();
        String scategory=(String)category.getSelectedItem();
        String sincome =(String)income.getSelectedItem();
        String seducation =(String)education.getSelectedItem();
        String soccupation =(String)occupation.getSelectedItem();
        
        String seniorcitizen=null;
        if (syes.isSelected()){
            seniorcitizen="yes";
        }
        else if (sno.isSelected()){
            seniorcitizen="no";
        }
    
        String existingaccount=null;
        if(eyes.isSelected()){
            existingaccount="yes";
        
    }else if (eno.isSelected()){
            existingaccount="no";
    }
        
        String span =pan.getText();
        String saadhar=aadhar.getText();
         
        
        
        try{
              
                Conn c=new Conn();
                String query="insert into signupTwo values ('"+formno+"', '"+sreligion+"','"+scategory+"','"+sincome+"','"+seducation+"','"+soccupation+"','"+span+"','"+saadhar+"', '"+seniorcitizen+"','"+existingaccount+"')";
                c.s.executeUpdate(query);
                
                setVisible(false);
                new SignupThree(formno).setVisible(true);
          
        } catch(Exception e){
    System.out.println(e);
        }  
        
    }
        
    public static void main(String args[]){
        new SignupTwo("");
    }
}
