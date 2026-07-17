package bank.management.system;
import javax.swing.*;
import java.awt.*;
import java.util.*;
import com.toedter.calendar.JDateChooser;
import java.awt.event.*;






public class signuptwo extends JFrame implements ActionListener{
    
    JTextField pan,adhar;
     JRadioButton syes,sno,eyes,eno;
     JButton next;
     JDateChooser dateChooser;
     JComboBox religion,category,occupation,education,income;
     String formno;
     
    
    signuptwo(String formno){
        this.formno=formno;
        getContentPane().setBackground(Color.WHITE);
        
        setLayout(null);
        Random ran=new Random();
    
        
        setTitle("new application form page 2");
        
        
        JLabel additionaldetails=new JLabel("page 2:additional details");
        additionaldetails.setFont(new Font("Raleway",Font.BOLD,22));
        additionaldetails.setBounds(290,80,400,30);
        add(additionaldetails);
                
        JLabel name=new JLabel("Regional");
        name.setFont(new Font("Raleway",Font.BOLD,22));
        name.setBounds(100,140,100,30);
        add(name);
        String valreligion[]={"MUSLIM","SIKH","CHRISTIAN","HINDU","OTHER"};
        religion=new JComboBox(valreligion);
        religion.setBounds(300,140,400,30);
        religion.setBackground(Color.WHITE);
        add(religion);
       
        JLabel fname=new JLabel("category:");
        fname.setFont(new Font("Raleway",Font.BOLD,22));
        fname.setBounds(100,190,400,30);
        add(fname);
        String valcategory[]={"general","sc","st","obc","other"};
         category=new JComboBox(valcategory);
        category.setBounds(300,190,400,30);
        category.setBackground(Color.WHITE);
        add(category);
        
     
        JLabel dob=new JLabel("income");
        dob.setFont(new Font("Raleway",Font.BOLD,22));
        dob.setBounds(100,240,200,30);
        add(dob);
        String valincome[]={"NULL","<2,50,000","<5,50,000","upto 10,00,000"};
         income=new JComboBox(valincome);
        income.setBounds(300,240,400,30);
         income.setBackground(Color.WHITE);
        add(income);
        
      
        JLabel gender=new JLabel("Education");
        gender.setFont(new Font("Raleway",Font.BOLD,22));
        gender.setBounds(100,290,200,30);
        add(gender);
       
         JLabel email=new JLabel("Qualification");
        email.setFont(new Font("Raleway",Font.BOLD,22));
        email.setBounds(100,315,200,30);
        add(email);
        
        String educationvalue[]={"non-graduation","graduate","post graduate","doctrate","other"};
         education=new JComboBox(educationvalue);
        education.setBounds(300,315,400,30); 
         education.setBackground(Color.WHITE);
        add(education);
        
        
       
        
        
        JLabel marietal=new JLabel("Occupation");
        marietal.setFont(new Font("Raleway",Font.BOLD,22));
        marietal.setBounds(100,390,200,30);
        add(marietal);
        
         String occupationvalue[]={"salaried","selfearn","bussiness","student","retired","other"};
       occupation=new JComboBox(occupationvalue);
        occupation.setBounds(300,390,400,30); 
         occupation.setBackground(Color.WHITE);
        add(occupation);
        
    
        
        JLabel address=new JLabel("PAN number");
        address.setFont(new Font("Raleway",Font.BOLD,22));
        address.setBounds(100,440,200,30);
        add(address);
        pan=new JTextField("");
        pan.setFont(new Font("Raleway",Font.BOLD,14));
        pan.setBounds(300,440,400,30);
        add(pan);
        
        
        JLabel city=new JLabel("Aadhar number");
        city.setFont(new Font("Raleway",Font.BOLD,22));
        city.setBounds(100,490,200,30);
        add(city);
          adhar=new JTextField("");
        adhar.setFont(new Font("Raleway",Font.BOLD,14));
        adhar.setBounds(300,490,400,30);
        add(adhar);
        
        
        
        JLabel state=new JLabel("senior citizen");
        state.setFont(new Font("Raleway",Font.BOLD,22));
        state.setBounds(100,540,200,30);
        add(state);
          syes=new JRadioButton("yes");
        syes.setBounds(300,540,100,30);
        syes.setBackground(Color.WHITE);
        add(syes);
         sno=new JRadioButton("no");
        sno.setBounds(450,540,100,30);
        sno.setBackground(Color.WHITE);
        add(sno);
       
        ButtonGroup smaritalgroup=new ButtonGroup();
        smaritalgroup.add(syes);
        smaritalgroup.add(sno);
       
       
        JLabel pincode=new JLabel("existing account");
        pincode.setFont(new Font("Raleway",Font.BOLD,22));
        pincode.setBounds(100,590,200,30);
        add(pincode);
        
        eyes=new JRadioButton("yes");
        eyes.setBounds(300,590,100,30);
        eyes.setBackground(Color.WHITE);
        add(eyes);
         eno=new JRadioButton("no");
        eno.setBounds(450,590,100,30);
        eno.setBackground(Color.WHITE);
        add(eno);
       
        ButtonGroup emaritalgroup=new ButtonGroup();
        emaritalgroup.add(eyes);
        emaritalgroup.add(eno);
        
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
            
            String sreligion=(String)religion.getSelectedItem();
                    String scategory=(String) category.getSelectedItem();
                    String sincome=(String) income.getSelectedItem();
                    String seducation=(String)education.getSelectedItem();
                    String soccupation=(String) occupation.getSelectedItem();
                    String seniorcitizen=null;  
                    if(syes.isSelected())
                    {
                        seniorcitizen="yes";
                    }
                    else if(sno.isSelected())
                    {
                        seniorcitizen="no";
                    }
                    
                    String existing=null;
                    if(eyes.isSelected())
                    {
                        existing="yes";
                    }
                    else if(eno.isSelected())
                    {
                        existing="no";
                      
                    }
                   String span=pan.getText();
                   String sadhar=adhar.getText();
                                     
                   try
                   {
                      
                          conn c=new conn();
                          String query="insert into signuptwo values('"+formno+"','"+sreligion+"','"+scategory+"','"+sincome+"','"+seducation+"','"+soccupation+"','"+span+"','"+sadhar+"','"+seniorcitizen+"','"+existing+"')";
                          c.s.executeUpdate(query);
                           setVisible(false);
                new signupthree(formno).setVisible(true);
                
                      
                       
                   }
                
                   catch(Exception e)
                   {
                       System.out.println(e);
                   }
                  
} 
    public static void main(String args[])
    {
        new signuptwo("");
    }
}
