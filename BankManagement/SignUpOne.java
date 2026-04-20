package BankManagement;

import javax.swing.*;
import java.awt.*;
import java.util.*;
import com.toedter.calendar.JDateChooser;
import java.awt.event.*;




public class SignUpOne extends JFrame implements ActionListener {

    long random;
    JTextField nametext,fnametext,emailtext,addresstext,citytext,statetext,pincodetext;
    JDateChooser dateChooser;
    JRadioButton male, female , married, unmarried, other;
    JButton next;
   
    SignUpOne(){
      
        setLayout(null);
        Random ran = new Random();
        random = Math.abs(ran.nextLong() % 9000l +1000l);

        JLabel formno = new JLabel("APPLICATION FORM NO. " + random);
        formno.setBounds(140 ,20 , 600 , 40 );
        formno.setFont(new Font("Raleway", Font.BOLD, 38));
        add(formno);

        JLabel PersonDetails = new JLabel("Page 1: Personal Details");
        PersonDetails.setBounds(290 ,80 , 400 , 30 );
        PersonDetails.setFont(new Font("Raleway", Font.BOLD, 22));
        add(PersonDetails);

        JLabel name = new JLabel("Name: ");
        name.setBounds(100, 140, 100, 30);
        name.setFont(new Font("Raleway" ,Font.BOLD , 20));   
        add(name);

        nametext = new JTextField();
        nametext.setBounds(300,140, 400,30);
        add(nametext);

        JLabel fname = new JLabel("Father's Name: ");
        fname.setBounds(100, 190, 150, 30);
        fname.setFont(new Font("Raleway" ,Font.BOLD , 20));
        add(fname);

        fnametext = new JTextField();
        fnametext.setBounds(300,190, 400,30);
        add(fnametext);


        JLabel dob = new JLabel("Date of Birth: ");
        dob.setBounds(100, 240, 150, 30);
        dob.setFont(new Font("Raleway" ,Font.BOLD , 20));
        add(dob);

        dateChooser = new JDateChooser();
        dateChooser.setBounds(300, 240, 400, 30);
        dateChooser.setForeground(new Color(105,105,105));
        add(dateChooser);

        JLabel gender = new JLabel("Gender: ");
        gender.setBounds(100, 290, 150, 30);
        gender.setFont(new Font("Raleway" ,Font.BOLD , 20));
        add(gender);

        male = new JRadioButton("Male");
        male.setBounds(300, 290, 60, 30 );
        male.setBackground(Color.WHITE);
        add(male);

        female = new JRadioButton("Female");
        female.setBounds(400, 290, 80, 30 );
        female.setBackground(Color.WHITE);
        add(female);

        //for radio button to work 
        ButtonGroup gendergroup = new ButtonGroup();
        gendergroup.add(male);
        gendergroup.add(female);
        

        JLabel email = new JLabel("Email Address: ");
        email.setBounds(100, 340, 150, 30);
        email.setFont(new Font("Raleway" ,Font.BOLD , 20));
        add(email);

        emailtext = new JTextField();
        emailtext.setBounds(300,340, 400,30);
        add(emailtext);

        JLabel marital = new JLabel("Marital Status: ");
        marital.setBounds(100, 390, 150, 30);
        marital.setFont(new Font("Raleway" ,Font.BOLD , 20));
        add(marital);

        married = new JRadioButton("Married");
        married.setBounds(300, 390, 70, 30 );
        married.setBackground(Color.WHITE);
        add(married);

        unmarried = new JRadioButton("Unmarried");
        unmarried.setBounds(400, 390, 90, 30 );
        unmarried.setBackground(Color.WHITE);
        add(unmarried);

        other = new JRadioButton("Other");
        other.setBounds(520, 390, 80, 30 );
        other.setBackground(Color.WHITE);
        add(other);

        //for radio button to work 
        ButtonGroup maritalGroup = new ButtonGroup();
        maritalGroup.add(married);
        maritalGroup.add(unmarried);
        maritalGroup.add(other);


        JLabel address = new JLabel("Address: ");
        address.setBounds(100, 440, 150, 30);
        address.setFont(new Font("Raleway" ,Font.BOLD , 20));
        add(address);

        addresstext = new JTextField();
        addresstext.setBounds(300,440, 400,30);
        add(addresstext);

        JLabel city = new JLabel("City: ");
        city.setBounds(100, 490, 150, 30);
        city.setFont(new Font("Raleway" ,Font.BOLD , 20));
        add(city);

        citytext = new JTextField();
        citytext.setBounds(300,490, 400,30);
        add(citytext);

        JLabel state = new JLabel("State: ");
        state.setBounds(100, 540, 150, 30);
        state.setFont(new Font("Raleway" ,Font.BOLD , 20));
        add(state);

        statetext = new JTextField();
        statetext.setBounds(300,540, 400,30);
        add(statetext);

        JLabel pincode = new JLabel("Pincode: ");
        pincode.setBounds(100, 590, 150, 30);
        pincode.setFont(new Font("Raleway" ,Font.BOLD , 20));
        add(pincode);

        pincodetext = new JTextField();
        pincodetext.setBounds(300,590, 400,30);
        add(pincodetext);

        next = new JButton("Next");
        next.setBackground(Color.BLACK);
        next.setForeground(Color.WHITE);
        next.setFont(new Font("Arial" ,Font.BOLD, 14));
        next.setBounds(610, 630, 90, 35);
        next.addActionListener(this); 
        add(next);
        

        setSize(850 , 800);
        setLocation(350 , 30);
        setVisible(true);
        getContentPane().setBackground(Color.WHITE);
    }

    public void actionPerformed (ActionEvent ae){
        String formno = "" + random;
        String name = nametext.getText();
        String fname = fnametext.getText();
        String dob = ((JTextField) dateChooser.getDateEditor().getUiComponent()) .getText();
        String gender = null;
        if(male.isSelected()){
            gender = "Male";
        }else if (female.isSelected()){
            gender = "Female";
        }
        String email = emailtext.getText();
        String marital = null;
        if(married.isSelected()){
            marital = "Married";
        }else if(unmarried.isSelected()){
            marital = "Unmarried";
        }else if(other.isSelected()){
            marital = "Other";
        }
        String address = addresstext.getText();
        String city = citytext.getText();
        String state = statetext.getText();
        String pin = pincodetext.getText();
        

        try{
            if(name.equals("")){
                JOptionPane.showMessageDialog(null, "Name is required"); 
            }else{
                Conn c = new Conn();
                String query = "insert into signup values ('"+formno+"', '"+name+"', '"+fname+"', '"+dob+"', '"+gender+"', '"+email+"' , '"+marital+"', '"+address+"', '"+city+"' ,'"+state+"', '"+pin+"') ";
                c.s.executeUpdate(query);

                setVisible(false);
                new SignUpTwo(formno).setVisible(true);
            }
        }catch(Exception e){
            System.out.println(e);
        }
        
    }
    public static void main(String[] args) {
        new SignUpOne();
    }
}
