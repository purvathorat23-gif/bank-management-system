
package bank.management.system;
import javax.swing.*;
import java.awt.*;
import java.util.*;
import com.toedter.calendar.JDateChooser;
import java.awt.event.*;






public class signupone extends JFrame implements ActionListener{
    Long random;
    JTextField nameTextField, fnameTextField,eTextField,aTextField,cTextField,sTextField,pinTextField;
     JRadioButton male,female,married,unmarried,other;
     JButton next;
     JDateChooser dateChooser;
     
    
    signupone(){
        getContentPane().setBackground(Color.WHITE);
        
        setLayout(null);
        Random ran=new Random();
       random=Math.abs((ran.nextLong()% 9000L)+1000L);
        
        
        JLabel formno=new JLabel("Aplication form no."+random);
        formno.setFont(new Font("Raleway",Font.BOLD,38));
        formno.setBounds(140,20,600,40);
        add(formno);
        
        JLabel personaldetails=new JLabel("page 1:perssonal details");
        personaldetails.setFont(new Font("Raleway",Font.BOLD,22));
        personaldetails.setBounds(290,80,400,30);
        add(personaldetails);
                
        JLabel name=new JLabel("name:");
        name.setFont(new Font("Raleway",Font.BOLD,22));
        name.setBounds(100,140,100,30);
        add(name);
       nameTextField=new JTextField("");
        nameTextField.setFont(new Font("Raleway",Font.BOLD,14));
        nameTextField.setBounds(300,140,400,30);
        add(nameTextField);
        
        JLabel fname=new JLabel("father:");
        fname.setFont(new Font("Raleway",Font.BOLD,22));
        fname.setBounds(100,190,100,30);
        add(fname);
         fnameTextField=new JTextField("");
        fnameTextField.setFont(new Font("Raleway",Font.BOLD,14));
        fnameTextField.setBounds(300,190,400,30);
        add(fnameTextField);
        
        JLabel dob=new JLabel("dob");
        dob.setFont(new Font("Raleway",Font.BOLD,22));
        dob.setBounds(100,240,200,30);
        add(dob);
       dateChooser=new JDateChooser();
        dateChooser.setBounds(300,240,400,30);
        dateChooser.setForeground(new Color(105,105,105));
        add(dateChooser);
        JLabel gender=new JLabel("gender");
        gender.setFont(new Font("Raleway",Font.BOLD,22));
        gender.setBounds(100,290,200,30);
        add(gender);
       male=new JRadioButton("male");
        male.setBounds(300,290,60,30);
        male.setBackground(Color.WHITE);
        add(male);
        female=new JRadioButton("female");
        female.setBounds(450,290,120,30);
        female.setBackground(Color.WHITE);
        add(female);
        ButtonGroup gendergroup=new ButtonGroup();
        gendergroup.add(male);
        gendergroup.add(female);
         JLabel email=new JLabel("email");
        email.setFont(new Font("Raleway",Font.BOLD,22));
        email.setBounds(100,340,200,30);
        add(email);
        
          eTextField=new JTextField("");
       eTextField.setFont(new Font("Raleway",Font.BOLD,14));
        eTextField.setBounds(300,340,400,30);
        add(eTextField);
        
        JLabel marietal=new JLabel("marietal status");
        marietal.setFont(new Font("Raleway",Font.BOLD,22));
        marietal.setBounds(100,390,200,30);
        add(marietal);
     married=new JRadioButton("married");
        married.setBounds(300,390,100,30);
        married.setBackground(Color.WHITE);
        add(married);
         unmarried=new JRadioButton("unmarried");
        unmarried.setBounds(450,390,100,30);
        unmarried.setBackground(Color.WHITE);
        add(unmarried);
       other=new JRadioButton("others");
        other.setBounds(630,390,100,30);
        other.setBackground(Color.WHITE);
        add(other);
        ButtonGroup maritalgroup=new ButtonGroup();
        maritalgroup.add(married);
        maritalgroup.add(unmarried);
        maritalgroup.add(other);
        
        JLabel address=new JLabel("address");
        address.setFont(new Font("Raleway",Font.BOLD,22));
        address.setBounds(100,440,200,30);
        add(address);
         aTextField=new JTextField("");
        aTextField.setFont(new Font("Raleway",Font.BOLD,14));
        aTextField.setBounds(300,440,400,30);
        add(aTextField);
        
        
        JLabel city=new JLabel("city");
        city.setFont(new Font("Raleway",Font.BOLD,22));
        city.setBounds(100,490,200,30);
        add(city);
          cTextField=new JTextField("");
        cTextField.setFont(new Font("Raleway",Font.BOLD,14));
        cTextField.setBounds(300,490,400,30);
        add(cTextField);
        
        
        
        JLabel state=new JLabel("state");
        state.setFont(new Font("Raleway",Font.BOLD,22));
        state.setBounds(100,540,200,30);
        add(state);
        sTextField=new JTextField("");
        sTextField.setFont(new Font("Raleway",Font.BOLD,14));
        sTextField.setBounds(300,540,400,30);
        add(sTextField);
        
        JLabel pincode=new JLabel("pinncode");
        pincode.setFont(new Font("Raleway",Font.BOLD,22));
        pincode.setBounds(100,590,200,30);
        add(pincode);
         pinTextField=new JTextField("");
        pinTextField.setFont(new Font("Raleway",Font.BOLD,14));
        pinTextField.setBounds(300,590,400,30);
        add(pinTextField);
       next=new JButton("next");
        next.setBackground(Color.BLACK);
        next.setForeground(Color.WHITE);
        next.setFont(new Font("Raleway",Font.BOLD,14));
        next.setBounds(620,660,80,30);
        next.addActionListener(this);
        add(next);
        
        setSize(850,800);
        setLocation(350,10);
        setVisible(true);
    }
      public void actionPerformed (ActionEvent ae){
            String formno=""+random;
            String name=nameTextField.getText();
                    String fname=fnameTextField.getText();
                    String dob= ((JTextField) dateChooser.getDateEditor().getUiComponent()).getText();
                    String gender=null;
                    if(male.isSelected())
                    {
                        gender="male";
                    }
                    else if(female.isSelected())
                    {
                        gender="female";
                    }
                    String email=eTextField.getText();
                    String marietal=null;
                    if(married.isSelected())
                    {
                        marietal="married";
                    }
                    else if(unmarried.isSelected())
                    {
                        marietal="unmarried";
                      
                    }
                    else if(other.isSelected())
                    {
                        marietal="other";
                    }
                   String address=aTextField.getText();
                   String city=cTextField.getText();
                   String state=sTextField.getText();
                   String pin=pinTextField.getText();
                   
                   try
                   {
                      if(name.equals(""))
                      {
                          JOptionPane.showMessageDialog(null," name is required ");
                          
                          
                      }else
                      {
                          conn c=new conn();
                          String query="insert into signup values('"+formno+"','"+name+"','"+fname+"','"+dob+"','"+gender+"','"+email+"','"+marietal+"','"+address+"','"+city+"','"+pin+"','"+state+"')";
                          c.s.executeUpdate(query);
                          
                          setVisible(false);
                          new signuptwo(formno).setVisible(true);
                      }
                       
                   }
                
                   catch(Exception e)
                   {
                       System.out.println(e);
                   }
                  
} 
    public static void main(String args[])
    {
        new signupone();
    }
}
