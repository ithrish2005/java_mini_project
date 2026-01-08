package atm_mang_sys;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

public class Loginpage implements ActionListener {

    JFrame f;
    JLabel l, l1, l2;
    JTextField t1;
    JPasswordField t2;
    JButton b;

    public void login() {

        f = new JFrame("ATM Login Page");
        f.setSize(600, 400);
        f.setLayout(null);
        f.getContentPane().setBackground(Color.WHITE);
        f.setVisible(true);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        l = new JLabel("ATM Login");
        l.setBounds(200, 30, 250, 40);
        l.setFont(new Font("Arial", Font.BOLD, 32));
        l.setForeground(Color.BLUE);
        f.add(l);

        l1 = new JLabel("ATM Card Number:");
        l1.setBounds(80, 120, 200, 30);
        l1.setFont(new Font("Arial", Font.PLAIN, 18));
        f.add(l1);

        t1 = new JTextField();
        t1.setBounds(280, 120, 200, 30);
        f.add(t1);

        l2 = new JLabel("PIN:");
        l2.setBounds(80, 180, 200, 30);
        l2.setFont(new Font("Arial", Font.PLAIN, 18));
        f.add(l2);

        t2 = new JPasswordField();
        t2.setBounds(280, 180, 200, 30);
        f.add(t2);

        b = new JButton("Login");
        b.setBounds(220, 250, 150, 40);
        b.setFont(new Font("Arial", Font.BOLD, 18));
        b.setBackground(Color.BLUE);
        b.setForeground(Color.WHITE);
        f.add(b);

        b.addActionListener(this);
    }

    public static void main(String[] args) {
        new Loginpage().login();
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        String cardNo = t1.getText();
        String pin = new String(t2.getPassword());

        if (cardNo.equals("") || pin.equals("")) {
            JOptionPane.showMessageDialog(f, "Please fill all fields");
        } else {

            String url = "jdbc:mysql://localhost/atm_db";
            String user = "root";
            String pass = "ithrish@2005"; 

            try {
                Connection con = DriverManager.getConnection(url, user, pass);

                PreparedStatement ps = con.prepareStatement(
                        "SELECT * FROM atm_users WHERE card_no=? AND pin=?");

                ps.setString(1, cardNo);
                ps.setString(2, pin);

                ResultSet rs = ps.executeQuery();

                if (rs.next()) {
                    JOptionPane.showMessageDialog(f, "Login Successful 😊");
                    f.dispose();

                    // Open ATM Menu Page
                     new Menupage(cardNo).menu();
//                    Menupage menu = new Menupage();
//                    menu.menu();

                } else {
                    JOptionPane.showMessageDialog(f, "Invalid Card Number or PIN");
                }

                rs.close();
                ps.close();
                con.close();

            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(f, ex.getMessage());
            }
        }
    }
}
