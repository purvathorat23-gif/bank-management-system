
package bank.management.system;
import java.awt.*;
import javax.swing.*;
import java.sql.*;



public class ministatment extends JFrame {
    ministatment(String pinnumber)
    {
        setTitle("mini statement");
        setLayout(null);
        
        JLabel mini=new JLabel();
        add(mini);
        JLabel balance=new JLabel();
        balance.setBounds(20,400,300,20);
        add(balance);
        JLabel bank=new JLabel("indian bank");
        bank.setBounds(150,20,100,20);
        add(bank);
         JLabel card=new JLabel();
        card.setBounds(20,80,300,20);
        add(card);
        try{
            conn conn=new conn();
            
            ResultSet rs=conn.s.executeQuery("select*from login where pinnumber='"+pinnumber+"'");
            while(rs.next())
            {
                card.setText("cardnumber "+rs.getString("cardnumber").substring(0,4)+"XXXXXXXX"+rs.getString("cardnumber").substring(12));
            }
            
        }catch(Exception e)
        {
            System.out.println(e);
        }
        
         try{
            conn conn=new conn();
            int bal=0;
            ResultSet rs=conn.s.executeQuery("select*from bank where pin='"+pinnumber+"'");
            while(rs.next())
            {
                mini.setText(mini.getText()+"<html>"+rs.getString("date")+"&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;"+rs.getString("type")+"&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;"+rs.getString("amount")+"<br><br><html>");
             if(rs.getString("type").equals("deposit"))
                {
                    bal+=Integer.parseInt(rs.getString("amount"));
                }
                else
                {
                    bal-=Integer.parseInt(rs.getString("amount"));
                }
            }
            balance.setText("your current amount in bank is"+bal);
        }catch(Exception e)
        {
            System.out.println(e);
        }
        mini.setBounds(20,140,400,200);
        setSize(400,600);
        setLocation(20,20); 
        getContentPane().setBackground(Color.WHITE);
        setVisible(true);
    }
    public static void main(String args[])
    {
        new ministatment("");
    }
}
