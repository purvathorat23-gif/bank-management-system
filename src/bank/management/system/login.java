package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class login extends JFrame implements ActionListener {

    JButton clear, signin, login;
    JTextField cardTextField;
    JPasswordField pinTextField;

    login() {

        setTitle("ATM Management System");
        setSize(900, 550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        // Background
        getContentPane().setBackground(new Color(33, 47, 61));

        // White Panel
        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBounds(120, 40, 650, 430);
        panel.setBackground(Color.WHITE);
        add(panel);

        // Logo
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/logo.jpg"));
     Image i2 = i1.getImage().getScaledInstance(90, 90, Image.SCALE_SMOOTH);   
        JLabel logo = new JLabel(new ImageIcon(i2));
        logo.setBounds(40, 20, 90, 90);
        panel.add(logo);

        // Heading
        JLabel heading = new JLabel("WELCOME TO ATM");
        heading.setBounds(150, 35, 420, 40);
        heading.setFont(new Font("Arial", Font.BOLD, 30));
        heading.setForeground(new Color(25, 118, 210));
        panel.add(heading);

        // Card Number
        JLabel card = new JLabel("Card Number");
        card.setBounds(80, 140, 170, 30);
        card.setFont(new Font("Arial", Font.BOLD, 20));
        panel.add(card);

        cardTextField = new JTextField();
        cardTextField.setBounds(260, 140, 280, 35);
        cardTextField.setFont(new Font("Arial", Font.PLAIN, 18));
        panel.add(cardTextField);

        // PIN
        JLabel pin = new JLabel("PIN");
        pin.setBounds(80, 210, 170, 30);
        pin.setFont(new Font("Arial", Font.BOLD, 20));
        panel.add(pin);

        pinTextField = new JPasswordField();
        pinTextField.setBounds(260, 210, 280, 35);
        pinTextField.setFont(new Font("Arial", Font.PLAIN, 18));
        panel.add(pinTextField);

        // Login Button
        login = new JButton("LOGIN");
        login.setBounds(260, 290, 120, 40);
        login.setBackground(new Color(25, 118, 210));
        login.setForeground(Color.WHITE);
        login.setFocusPainted(false);
        login.setFont(new Font("Arial", Font.BOLD, 16));
        login.addActionListener(this);
        panel.add(login);

        // Clear Button
        clear = new JButton("CLEAR");
        clear.setBounds(420, 290, 120, 40);
        clear.setBackground(new Color(220, 53, 69));
        clear.setForeground(Color.WHITE);
        clear.setFocusPainted(false);
        clear.setFont(new Font("Arial", Font.BOLD, 16));
        clear.addActionListener(this);
        panel.add(clear);

        // Sign Up Button
        signin= new JButton("SIGN UP");
        signin.setBounds(260, 350, 280, 40);
        signin.setBackground(new Color(40, 167, 69));
        signin.setForeground(Color.WHITE);
        signin.setFocusPainted(false);
        signin.setFont(new Font("Arial", Font.BOLD, 16));
        signin.addActionListener(this);
        panel.add(signin);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {

        if (ae.getSource() == clear) {

            cardTextField.setText("");
            pinTextField.setText("");

        } else if (ae.getSource() == login) {

            JOptionPane.showMessageDialog(null, "Login Clicked");

        
        conn conn=new conn();
        String cardnumber=cardTextField.getText();
        String pinnumber=pinTextField.getText();
        String query="select*from login where cardnumber='"+cardnumber+"' and pinnumber='"+pinnumber+"'";
                
        try{
            ResultSet rs=conn.s.executeQuery(query);
            if(rs.next())
            {
                setVisible(true);
                new Transaction(pinnumber).setVisible(true);
            }
            else
                    {
                      JOptionPane.showMessageDialog(null, "INCORRECT PIN ");
                    }
        }
        catch(Exception e){
            System.out.println(e);
            
        }
        }
        else if (ae.getSource() == signin) {


    setVisible(false);      // Hide login window
    new signupone();        // Open signup page


        }

    }

    public static void main(String[] args) {
        new login();
    }
}