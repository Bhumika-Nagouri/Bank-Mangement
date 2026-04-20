
package BankManagement;

// used for building GUI
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;


public class Login extends JFrame implements ActionListener {

  // declaring these buttons globally so they can be accessed by other constructors.
  JButton Signin , clear , Signup;
  JTextField cardtext;
  JPasswordField pintext;

  // constructor
  Login() {

    setTitle("AUTOMATED TELLER MACHINE");
    // auto Layout of frame is set null to apply customized layouts.
    setLayout(null);

    ImageIcon i1 = new ImageIcon(getClass().getResource("icons/logo.jpg"));
    Image i2 = i1.getImage().getScaledInstance(100, 100, Image.SCALE_DEFAULT);
    ImageIcon i3 = new ImageIcon(i2);
    JLabel label = new JLabel(i3);
    // to manually set layout of frames
    label.setBounds(70, 10, 100, 100);
    add(label);

    JLabel text = new JLabel("WELCOME TO ATM");
    text.setFont(new Font("Osward", Font.BOLD, 38));
    text.setBounds(200, 45, 390, 40);
    add(text);

    JLabel cardno = new JLabel("Card No: ");
    cardno.setFont(new Font("Raleway", Font.BOLD, 28));
    cardno.setBounds(120, 160, 150, 30);
    add(cardno);

    cardtext = new JTextField();
    cardtext.setBounds(300, 165, 250, 30);
    cardtext.setFont(new Font("Arial" ,Font.BOLD, 15));
    cardtext.addActionListener(this);
    add(cardtext);

    JLabel pin = new JLabel("PIN: ");
    pin.setFont(new Font("Raleway ", Font.BOLD, 28));
    pin.setBounds(120, 230, 320, 40);
    add(pin);

    pintext = new JPasswordField();
    pintext.setBounds(300, 230, 250, 30);
    pintext.addActionListener(this);
    add(pintext);

    Signin = new JButton("SIGN IN");
    Signin.setBounds(300, 300, 100, 30);
    Signin.setBackground(Color.BLACK);
    Signin.setForeground(Color.WHITE);
    Signin.addActionListener(this);
    add(Signin);

    clear = new JButton("CLEAR");
    clear.setBounds(450, 300, 100, 30);
    clear.setBackground(Color.BLACK);
    clear.setForeground(Color.WHITE);
    clear.addActionListener(this);
    add(clear);

    Signup = new JButton("SIGN UP");
    Signup.setBounds(300, 350, 250, 30);
    Signup.setBackground(Color.BLACK);
    Signup.setForeground(Color.WHITE);
    Signup.addActionListener(this);
    add(Signup);

    getContentPane().setBackground(Color.WHITE);

    setSize(800, 480);
    setVisible(true);
    // location of frame to open in centre.
    setLocation(350, 200);
  }

    public void actionPerformed  (ActionEvent ae){
      if(ae.getSource() == Signin){
        Conn c = new Conn();
        String cardnumber = cardtext.getText();
        String pinnumber = pintext.getText();
        String query = "Select * from login where cardnumber = '"+cardnumber+"' and pin ='"+pinnumber+"'";
        
        try{
          ResultSet rs = c.s.executeQuery(query);
          if(rs.next()){
            setVisible(false);
            new Transaction(pinnumber).setVisible(true);
          }else{
            JOptionPane.showMessageDialog(null, "Incorrect card number and pin");
          }
        }catch(Exception e){
          System.out.println(e);
        }

      }else if(ae.getSource() == clear){
        cardtext.setText("");
        pintext.setText("");
      }else if(ae.getSource() == Signup){
           new SignUpOne();
      }
    }
  public static void main(String[] args) {

    // this is an login object which triggers the constructor and opens the window .
    new Login();
  }
}
