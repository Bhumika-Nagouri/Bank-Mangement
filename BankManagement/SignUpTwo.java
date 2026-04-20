package BankManagement;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class SignUpTwo extends JFrame implements ActionListener {

    JTextField pantext, aadhartext;
    JRadioButton syes, sno, eyes, eno;
    JComboBox<String> religionbox, categorybox, incomebox, educationvalues, oocupationbox;
    JButton next;
    String formno;
  

    SignUpTwo(String formno) {
        this.formno = formno;
        setLayout(null);

        setTitle("NEW ACCOUNT APPLICATION FORM - PAGE 2");

        JLabel additionalDetails = new JLabel("Page 2: Additional Details");
        additionalDetails.setBounds(290, 80, 400, 30);
        additionalDetails.setFont(new Font("Raleway", Font.BOLD, 22));
        add(additionalDetails);

        JLabel religion = new JLabel("Religion: ");
        religion.setBounds(100, 140, 100, 30);
        religion.setFont(new Font("Raleway", Font.BOLD, 20));
        add(religion);

        String valreligion[] = { "Hindu", "Muslim", "Sikh", "Christian", "Other" };
        religionbox = new JComboBox<>(valreligion);
        religionbox.setBounds(300, 140, 400, 30);
        religionbox.setBackground(Color.WHITE);
        add(religionbox);

        JLabel category = new JLabel("Category: ");
        category.setBounds(100, 190, 150, 30);
        category.setFont(new Font("Raleway", Font.BOLD, 20));
        add(category);

        String valcateogry[] = { "General", "OBC", "ST", "SC", "Other" };
        categorybox = new JComboBox<>(valcateogry);
        categorybox.setBounds(300, 190, 400, 30);
        categorybox.setBackground(Color.WHITE);
        add(categorybox);

        JLabel income = new JLabel("Income: ");
        income.setBounds(100, 240, 150, 30);
        income.setFont(new Font("Raleway", Font.BOLD, 20));
        add(income);

        String incomecategory[] = { "Null", "<1,50,000", "<2,50,000", "<5,00,000", "Upto 10,00,000" };
        incomebox = new JComboBox<>(incomecategory);
        incomebox.setBounds(300, 240, 400, 30);
        incomebox.setBackground(Color.WHITE);
        add(incomebox);

        JLabel education = new JLabel("Educational: ");
        education.setBounds(100, 290, 150, 30);
        education.setFont(new Font("Raleway", Font.BOLD, 20));
        add(education);

        JLabel qualification = new JLabel("Qualification: ");
        qualification.setBounds(100, 315, 150, 30);
        qualification.setFont(new Font("Raleway", Font.BOLD, 20));
        add(qualification);

        String valedu[] = { "Non-Graduate", "Under-Graduate", "Post Graduate", "Doctorate", "Other" };
        educationvalues = new JComboBox<>(valedu);
        educationvalues.setBackground(Color.WHITE);
        educationvalues.setBounds(300, 300, 400, 30);
        add(educationvalues);

        JLabel occupation = new JLabel("Occupation: ");
        occupation.setBounds(100, 390, 150, 30);
        occupation.setFont(new Font("Raleway", Font.BOLD, 20));
        add(occupation);

        String Valoccupational[] = { "Salaried", "Self-Employed", "Bussiness", "Student", "Retired", "Other" };
        oocupationbox = new JComboBox<>(Valoccupational);
        oocupationbox.setBackground(Color.WHITE);
        oocupationbox.setBounds(300, 390, 400, 30);
        add(oocupationbox);

        JLabel pan = new JLabel("PAN Number: ");
        pan.setBounds(100, 440, 200, 30);
        pan.setFont(new Font("Raleway", Font.BOLD, 20));
        add(pan);

        pantext = new JTextField();
        pantext.setBounds(300, 440, 400, 30);
        add(pantext);

        JLabel aadhar = new JLabel("Addhar Number: ");
        aadhar.setBounds(100, 490, 200, 30);
        aadhar.setFont(new Font("Raleway", Font.BOLD, 20));
        add(aadhar);

        aadhartext = new JTextField();
        aadhartext.setBounds(300, 490, 400, 30);
        add(aadhartext);

        JLabel senior = new JLabel("Senior Citizen: ");
        senior.setBounds(100, 540, 200, 30);
        senior.setFont(new Font("Raleway", Font.BOLD, 20));
        add(senior);

        syes = new JRadioButton("Yes");
        syes.setBounds(300, 540, 70, 30);
        syes.setBackground(Color.WHITE);
        add(syes);

        sno = new JRadioButton("No");
        sno.setBounds(400, 540, 70, 30);
        sno.setBackground(Color.WHITE);
        add(sno);

        ButtonGroup seniorcit = new ButtonGroup();
        seniorcit.add(syes);
        seniorcit.add(sno);

        JLabel exixstingAcc = new JLabel("Exisiting Account: ");
        exixstingAcc.setBounds(100, 590, 200, 30);
        exixstingAcc.setFont(new Font("Raleway", Font.BOLD, 20));
        add(exixstingAcc);

        eyes = new JRadioButton("Yes");
        eyes.setBounds(300, 590, 70, 30);
        eyes.setBackground(Color.WHITE);
        add(eyes);

        eno = new JRadioButton("No");
        eno.setBounds(400, 590, 70, 30);
        eno.setBackground(Color.WHITE);
        add(eno);

        ButtonGroup existacc = new ButtonGroup();
        existacc.add(eyes);
        existacc.add(eno);

        next = new JButton("Next");
        next.setBackground(Color.BLACK);
        next.setForeground(Color.WHITE);
        next.setFont(new Font("Arial", Font.BOLD, 14));
        next.setBounds(610, 630, 90, 35);
        next.addActionListener(this);
        add(next);

        setSize(850, 800);
        setLocation(350, 30);
        setVisible(true);
        getContentPane().setBackground(Color.WHITE);
    }

    public void actionPerformed(ActionEvent ae) {

        String sreligion = (String) religionbox.getSelectedItem();
        String scategory = (String) categorybox.getSelectedItem();
        String sincome = (String) incomebox.getSelectedItem();
        String seducation = (String) educationvalues.getSelectedItem();
        String soccupation = (String) oocupationbox.getSelectedItem();
        String seniorcitizen = null;
        if (syes.isSelected()) {
            seniorcitizen = "Yes";
        } else if (sno.isSelected()) {
            seniorcitizen = "No";
        }

        String exisitingAcc = null;
        if (eyes.isSelected()) {
            exisitingAcc = "Yes";
        } else if (eno.isSelected()) {
            exisitingAcc = "No";
        }
        String span = pantext.getText();
        String saadhar = aadhartext.getText();

        try {
            Conn c = new Conn();
            String query = "insert into signuptwo values ('" + formno + "', '" + sreligion + "', '" + scategory + "', '" + sincome
                    + "', '" + seducation + "', '" + soccupation + "' , '" + span + "', '" + saadhar + "', '" + seniorcitizen
                    + "' ,'" + exisitingAcc + "') ";
                      c.s.executeUpdate(query);

                    setVisible(false);
                    new SignUpThree(formno).setVisible(true);
        } catch (Exception e) {
            System.out.println(e);
        }

    }

    public static void main(String[] args) {
        new SignUpTwo("");
    }
}
