package BankManagement;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;

public class SignUpThree extends JFrame implements ActionListener {
    JRadioButton r1, r2, r3, r4;
    JCheckBox c1, c2, c3, c4, c5, c6, c7;
    JButton Sumbit, Cancel;
    String formno;
    SignUpThree(String formno) {
        this.formno = formno;
        setLayout(null);

        JLabel L1 = new JLabel("Page 3: Account Details");
        L1.setFont(new Font("Raleway", Font.BOLD, 22));
        L1.setBounds(280, 40, 400, 40);
        add(L1);

        JLabel type = new JLabel("Account Type");
        type.setFont(new Font("Raleway", Font.BOLD, 22));
        type.setBounds(100, 140, 200, 30);
        add(type);

        r1 = new JRadioButton("Saving Account");
        r1.setFont(new Font("Raleway", Font.BOLD, 16));
        r1.setBounds(100, 180, 150, 20);
        r1.setBackground(Color.white);
        add(r1);

        r2 = new JRadioButton("Fixed Deposit Account");
        r2.setFont(new Font("Raleway", Font.BOLD, 16));
        r2.setBounds(350, 180, 200, 20);
        r2.setBackground(Color.white);
        add(r2);

        r3 = new JRadioButton("Current Account");
        r3.setFont(new Font("Raleway", Font.BOLD, 16));
        r3.setBounds(100, 220, 150, 20);
        r3.setBackground(Color.white);
        add(r3);

        r4 = new JRadioButton("Recurring Account");
        r4.setFont(new Font("Raleway", Font.BOLD, 16));
        r4.setBounds(350, 220, 180, 20);
        r4.setBackground(Color.white);
        add(r4);

        ButtonGroup Accountgroup = new ButtonGroup();
        Accountgroup.add(r1);
        Accountgroup.add(r2);
        Accountgroup.add(r3);
        Accountgroup.add(r4);

        JLabel card = new JLabel("Card Number:");
        card.setFont(new Font("Raleway", Font.BOLD, 22));
        card.setBounds(100, 300, 200, 30);
        add(card);

        JLabel number = new JLabel("XXXX-XXXX-XXXX-4184");
        number.setFont(new Font("Raleway", Font.BOLD, 22));
        number.setBounds(330, 300, 300, 30);
        add(number);

        JLabel cdetails = new JLabel("Your 16 digit Card Number");
        cdetails.setFont(new Font("Raleway", Font.BOLD, 12));
        cdetails.setBounds(100, 330, 300, 20);
        add(cdetails);

        JLabel pin = new JLabel("PIN:");
        pin.setFont(new Font("Raleway", Font.BOLD, 22));
        pin.setBounds(100, 370, 200, 30);
        add(pin);

        JLabel pinnumber = new JLabel("XXXX");
        pinnumber.setFont(new Font("Raleway", Font.BOLD, 22));
        pinnumber.setBounds(330, 370, 300, 30);
        add(pinnumber);

        JLabel pdetails = new JLabel("Your 4 digit Pin");
        pdetails.setFont(new Font("Raleway", Font.BOLD, 12));
        pdetails.setBounds(100, 400, 300, 20);
        add(pdetails);

        JLabel Services = new JLabel("Services Required:");
        Services.setFont(new Font("Raleway", Font.BOLD, 22));
        Services.setBounds(100, 450, 270, 30);
        add(Services);

        c1 = new JCheckBox("ATM CARD");
        c1.setFont(new Font("Raleway", Font.BOLD, 16));
        c1.setBackground(Color.WHITE);
        c1.setBounds(100, 500, 200, 30);
        add(c1);

        c2 = new JCheckBox("Internet Banking");
        c2.setFont(new Font("Raleway", Font.BOLD, 16));
        c2.setBackground(Color.WHITE);
        c2.setBounds(350, 500, 200, 30);
        add(c2);

        c3 = new JCheckBox("Mobile Banking");
        c3.setFont(new Font("Raleway", Font.BOLD, 16));
        c3.setBackground(Color.WHITE);
        c3.setBounds(100, 550, 200, 30);
        add(c3);

        c4 = new JCheckBox("Email/SMS Alerts ");
        c4.setFont(new Font("Raleway", Font.BOLD, 16));
        c4.setBackground(Color.WHITE);
        c4.setBounds(350, 500, 200, 30);
        add(c4);

        c5 = new JCheckBox("Cheque Book");
        c5.setFont(new Font("Raleway", Font.BOLD, 16));
        c5.setBackground(Color.WHITE);
        c5.setBounds(100, 600, 200, 30);
        add(c5);

        c6 = new JCheckBox("E-Statments");
        c6.setFont(new Font("Raleway", Font.BOLD, 16));
        c6.setBackground(Color.WHITE);
        c6.setBounds(350, 600, 200, 30);
        add(c6);

        c7 = new JCheckBox("I hereby declares that the above entered details are correct to the best of my knowledge");
        c7.setFont(new Font("Raleway", Font.BOLD, 12));
        c7.setBackground(Color.WHITE);
        c7.setBounds(100, 680, 600, 30);
        add(c7);

        Sumbit = new JButton("Sumbit");
        Sumbit.setForeground(Color.WHITE);
        Sumbit.setBackground(Color.BLACK);
        Sumbit.setFont(new Font("Raleway", Font.BOLD, 14));
        Sumbit.setBounds(250, 720, 100, 30);
        Sumbit.addActionListener(this);
        add(Sumbit);

        Cancel = new JButton("Cancel");
        Cancel.setForeground(Color.WHITE);
        Cancel.setBackground(Color.BLACK);
        Cancel.setFont(new Font("Raleway", Font.BOLD, 14));
        Cancel.setBounds(440, 720, 100, 30);
        add(Cancel);

        setSize(850, 820);
        setLocation(350, 0);
        setVisible(true);
        getContentPane().setBackground(Color.WHITE);

    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == Sumbit) {
            String accountType = null;
            if (r1.isSelected()) {
                accountType = "Saving Account";
            }
            else if (r2.isSelected()) {
                accountType = "Fixed Deposit Account";
            }
            else if (r3.isSelected()) {
                accountType = "Current Account";
            }
            else if (r4.isSelected()) {
                accountType = "Reccuring Account";
            }

            Random random = new Random();
            String cardnumber = "" + Math.abs((random.nextLong() % 90000000L) + 5040936000000000L);

            String pinumber = "" + Math.abs((random.nextLong() % 9000L) + 1000L);

            String facility = "";
            if(c1.isSelected()){
                facility = facility + " ATM Card";
            } if(c2.isSelected()){
                 facility = facility + " Internet Banking";
            } if(c3.isSelected()){
                 facility = facility + " Mobile Banking";
            }  if(c4.isSelected()){
                 facility = facility + " Email/SMS Alerts";
            } if(c5.isSelected()){
                 facility = facility + " Cheque Book";
            }  if(c6.isSelected()){
                 facility = facility + " E-Statements";
            }  

            try{
                if(accountType.equals("")){
                JOptionPane.showMessageDialog(null, "Account type is Required");
                }else{
                    Conn c = new Conn();
                    String query1 = "insert into signupthree values('"+formno+"', '"+accountType+"', '"+cardnumber+"', '"+pinumber+"', '"+facility+"') ";
                      String query2 = "insert into login values('"+formno+"', '"+cardnumber+"', '"+pinumber+"') ";
                    c.s.executeUpdate(query1);
                    c.s.executeUpdate(query2);
 
                    JOptionPane.showMessageDialog(null, "Your Card Number:" +cardnumber+"\n Pin Number:"+pinumber);

                    setVisible(false);
                    new Transaction(pinumber).setVisible(true);
                }
            }catch(Exception e){
                System.out.println(e);
            }

        } else if (ae.getSource() == Cancel) {
            setVisible(false);
            new Login().setVisible(true);
        }
    }

    public static void main(String[] args) {
        new SignUpThree("");
    }
}
