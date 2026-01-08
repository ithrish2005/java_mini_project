package atm_mang_sys;

import java.awt.*;
import java.awt.event.*;
import java.sql.*;

import javax.swing.*;

public class Menupage implements ActionListener {

    JFrame f;
    JButton b1, b2, b3, b4, b5;
    String cardNo;

    public Menupage(String cardNo) {
        this.cardNo = cardNo;
    }

    public void menu() {

        f = new JFrame("ATM Menu");
        f.setSize(600, 500);
        f.setLayout(null);
        f.getContentPane().setBackground(Color.WHITE);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel l = new JLabel("ATM SERVICES");
        l.setBounds(190, 30, 300, 40);
        l.setFont(new Font("Arial", Font.BOLD, 30));
        l.setForeground(Color.BLUE);
        f.add(l);
        
       

        b1 = new JButton("Withdraw");
        b1.setBounds(200, 100, 200, 40);
        f.add(b1);

        b2 = new JButton("Deposit");
        b2.setBounds(200, 160, 200, 40);
        f.add(b2);

        b3 = new JButton("Balance Enquiry");
        b3.setBounds(200, 220, 200, 40);
        f.add(b3);

        b4 = new JButton("Mini Statement");
        b4.setBounds(200, 280, 200, 40);
        f.add(b4);

        b5 = new JButton("Exit");
        b5.setBounds(200, 340, 200, 40);
        f.add(b5);

        b1.addActionListener(this);
        b2.addActionListener(this);
        b3.addActionListener(this);
        b4.addActionListener(this);
        b5.addActionListener(this);

        f.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        String url = "jdbc:mysql://localhost/atm_db";
        String user = "root";
        String pass = "ithrish@2005";

        try {
            Connection con = DriverManager.getConnection(url, user, pass);

            //  WITHDRAW
            if (e.getSource() == b1) {

                String amt = JOptionPane.showInputDialog(f, "Enter Withdraw Amount");
                double wamt = Double.parseDouble(amt);

                PreparedStatement ps = con.prepareStatement(
                        "SELECT balance FROM atm_users WHERE card_no=?");
                ps.setString(1, cardNo);
                ResultSet rs = ps.executeQuery();

                if (rs.next()) {
                    double bal = rs.getDouble("balance");

                    if (wamt <= bal) {
                        bal -= wamt;

                        PreparedStatement ps1 = con.prepareStatement(
                                "UPDATE atm_users SET balance=? WHERE card_no=?");
                        ps1.setDouble(1, bal);
                        ps1.setString(2, cardNo);
                        ps1.executeUpdate();

                        PreparedStatement ps2 = con.prepareStatement(
                                "INSERT INTO transactions(card_no,type,amount) VALUES(?,?,?)");
                        ps2.setString(1, cardNo);
                        ps2.setString(2, "Withdraw");
                        ps2.setDouble(3, wamt);
                        ps2.executeUpdate();

                        JOptionPane.showMessageDialog(f, "Cash Withdrawn Successfully");
                    } else {
                        JOptionPane.showMessageDialog(f, "Insufficient Balance");
                    }
                }
            }

            //  DEPOSIT
            if (e.getSource() == b2) {

                String amt = JOptionPane.showInputDialog(f, "Enter Deposit Amount");
                double damt = Double.parseDouble(amt);

                PreparedStatement ps = con.prepareStatement(
                        "UPDATE atm_users SET balance = balance + ? WHERE card_no=?");
                ps.setDouble(1, damt);
                ps.setString(2, cardNo);
                ps.executeUpdate();

                PreparedStatement ps2 = con.prepareStatement(
                        "INSERT INTO transactions(card_no,type,amount) VALUES(?,?,?)");
                ps2.setString(1, cardNo);
                ps2.setString(2, "Deposit");
                ps2.setDouble(3, damt);
                ps2.executeUpdate();

                JOptionPane.showMessageDialog(f, "Cash Deposited Successfully");
            }

            //  BALANCE ENQUIRY
            if (e.getSource() == b3) {

                PreparedStatement ps = con.prepareStatement(
                        "SELECT balance FROM atm_users WHERE card_no=?");
                ps.setString(1, cardNo);
                ResultSet rs = ps.executeQuery();

                if (rs.next()) {
                    JOptionPane.showMessageDialog(f,
                            "Available Balance: ₹" + rs.getDouble("balance"));
                }
            }

            //  MINI STATEMENT
            if (e.getSource() == b4) {

                PreparedStatement ps = con.prepareStatement(
                        "SELECT type, amount, tdate FROM transactions WHERE card_no=? ORDER BY tdate DESC LIMIT 5");
                ps.setString(1, cardNo);
                ResultSet rs = ps.executeQuery();

                String msg = "Last Transactions:\n\n";
                while (rs.next()) {
                    msg += rs.getString("type") + "  ₹"
                            + rs.getDouble("amount") + "\n";
                }

                JOptionPane.showMessageDialog(f, msg);
            }

            //  EXIT
            if (e.getSource() == b5) {
                JOptionPane.showMessageDialog(f, "Thank You 😊");
                f.dispose();
            }

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(f, "Error: " + ex.getMessage());
        }
    }
}
