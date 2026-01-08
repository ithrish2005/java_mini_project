package atm_mang_sys;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.ImageIcon;
import javax.swing.JLabel;


public class Regpage implements ActionListener {

    JFrame f;
    JLabel l, l1, l2, l3, l4,logo;
    JTextField t1, t2, t3;
    JPasswordField t4;
    JButton b;

    public void register() {

        f = new JFrame("ATM Register Page");
        f.setSize(700, 550);
        f.setLayout(null);
        f.getContentPane().setBackground(Color.WHITE);
        f.setVisible(true);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        l = new JLabel("ATM Register");
        l.setBounds(230, 40, 300, 50);
        l.setFont(new Font("Arial", Font.BOLD, 36));
        l.setForeground(Color.BLUE);
        f.add(l);

        logo = new JLabel(new ImageIcon("C:\\Users\\ithir\\Downloads\\Screenshot_8-1-2026_2204_www.bing.com.jpeg"));
        logo.setBounds(700, -130, 400, 800); //x,y,width,height
        f.add(logo);


        l1 = new JLabel("Account Holder Name:");
        l1.setBounds(100, 130, 250, 30);
        l1.setFont(new Font("Arial", Font.PLAIN, 18));
        f.add(l1);

        t1 = new JTextField();
        t1.setBounds(350, 130, 200, 30);
        f.add(t1);

        l2 = new JLabel("Account Number:");
        l2.setBounds(100, 190, 250, 30);
        l2.setFont(new Font("Arial", Font.PLAIN, 18));
        f.add(l2);

        t2 = new JTextField();
        t2.setBounds(350, 190, 200, 30);
        f.add(t2);

        l3 = new JLabel("ATM Card Number:");
        l3.setBounds(100, 250, 250, 30);
        l3.setFont(new Font("Arial", Font.PLAIN, 18));
        f.add(l3);

        t3 = new JTextField();
        t3.setBounds(350, 250, 200, 30);
        f.add(t3);

        l4 = new JLabel("PIN:");
        l4.setBounds(100, 310, 250, 30);
        l4.setFont(new Font("Arial", Font.PLAIN, 18));
        f.add(l4);

        t4 = new JPasswordField();
        t4.setBounds(350, 310, 200, 30);
        f.add(t4);
        
        


        b = new JButton("Register");
        b.setBounds(260, 390, 150, 40);
        b.setFont(new Font("Arial", Font.BOLD, 18));
        b.setBackground(Color.BLUE);
        b.setForeground(Color.WHITE);
        f.add(b);

        b.addActionListener(this);
    }

    public static void main(String[] args) {
        new Regpage().register();
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        String name = t1.getText();
        String accNo = t2.getText();
        String cardNo = t3.getText();
        String pin = new String(t4.getPassword());

        if (name.equals("") || accNo.equals("") || cardNo.equals("") || pin.equals("")) {
            JOptionPane.showMessageDialog(f, "Please fill all fields");
        } else {

            String url = "jdbc:mysql://localhost/atm_db";
            String user = "root";
            String pass = "ithrish@2005";

            try {
                Connection con = DriverManager.getConnection(url, user, pass);
                PreparedStatement ps = con.prepareStatement(
                        "INSERT INTO atm_users(name, account_no, card_no, pin) VALUES (?, ?, ?, ?)");

                ps.setString(1, name);
                ps.setString(2, accNo);
                ps.setString(3, cardNo);
                ps.setString(4, pin);

                ps.executeUpdate();

                JOptionPane.showMessageDialog(f, "ATM Registration Successful");
                f.dispose();

                // new LoginPage().login();  // optional
                Loginpage Log = new Loginpage();
                Log.login();
            } catch (SQLException ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(f, "Database Error");
            }
        }
    }
}
