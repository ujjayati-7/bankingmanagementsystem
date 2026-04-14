package bank.management.system;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;


public class SignupTwo extends JFrame implements ActionListener{
    
    JTextField pan,aadhar;
    JButton next;
    JRadioButton syes,sno,eyes,eno;
    JComboBox religiontype,categorytype,education,occupation,income;
    String formno;
    
    SignupTwo(String formno){
        
        this.formno=formno;
        
        setLayout(null);
        
        setTitle("NEW ACCOUNT APPLICATION FORM - PAGE 2");
        
        
        JLabel additionalDetails=new JLabel("Page 2: Additional Details");
        additionalDetails.setFont(new Font("Raleway",Font.BOLD,22));
        additionalDetails.setBounds(290,80,300,30);
        add(additionalDetails);
        
        JLabel religionname=new JLabel("Religion: ");
        religionname.setFont(new Font("Raleway",Font.BOLD,20));
        religionname.setBounds(100,140,100,30);
        add(religionname);
        
        String valReligion[]= {"Hindu","Muslim","Christian","Sikh","Buddhist","Others"};
        religiontype= new JComboBox(valReligion);
        religiontype.setBounds(300,140,400,30);
        religiontype.setBackground(Color.WHITE);
        add(religiontype);
        
        JLabel categorys=new JLabel("Category: ");
        categorys.setFont(new Font("Raleway",Font.BOLD,20));
        categorys.setBounds(100,190,200,30);
        add(categorys);
        
        String valCategory[]= {"General","OBC","SC","ST","Others"};
        categorytype= new JComboBox(valCategory);
        categorytype.setBounds(300,190,400,30);
        categorytype.setBackground(Color.WHITE);
        add(categorytype);
        
        JLabel dob=new JLabel("Income: ");
        dob.setFont(new Font("Raleway",Font.BOLD,20));
        dob.setBounds(100,240,200,30);
        add(dob);
        
        String valIncome[]= {"Null","<1,50,000","<2,50,000","<5,00,000","<10,00,000",">=10,00,000"};
        income= new JComboBox(valIncome);
        income.setBounds(300,240,400,30);
        income.setBackground(Color.WHITE);
        add(income);
        
        JLabel gender=new JLabel("Educational: ");
        gender.setFont(new Font("Raleway",Font.BOLD,20));
        gender.setBounds(100,290,150,30);
        add(gender);
        
        JLabel email=new JLabel("Qualification: ");
        email.setFont(new Font("Raleway",Font.BOLD,20));
        email.setBounds(100,315,200,30);
        add(email);
        
        String valEducation[]= {"Less than High School","High School or Equivalent","Graduate","Post-graduate","Doctorate","Others"};
        education= new JComboBox(valEducation);
        education.setBounds(300,320,400,30);
        education.setBackground(Color.WHITE);
        add(education);
        
        JLabel marital=new JLabel("Occupation: ");
        marital.setFont(new Font("Raleway",Font.BOLD,20));
        marital.setBounds(100,390,200,30);
        add(marital);
        
        String valOccupation[]= {"Salaried","Self-Employed","Business","Student","Retired","Others"};
        occupation= new JComboBox(valOccupation);
        occupation.setBounds(300,390,400,30);
        occupation.setBackground(Color.WHITE);
        add(occupation);
        
        JLabel address=new JLabel("PAN Number: ");
        address.setFont(new Font("Raleway",Font.BOLD,20));
        address.setBounds(100,440,200,30);
        add(address);
        
        pan=new JTextField();
        pan.setFont(new Font("Raleway",Font.BOLD,14));
        pan.setBounds(300, 440, 400, 30);
        add(pan);
        
        JLabel city=new JLabel("Aadhar Number: ");
        city.setFont(new Font("Raleway",Font.BOLD,20));
        city.setBounds(100,490,200,30);
        add(city);
        
        aadhar=new JTextField();
        aadhar.setFont(new Font("Raleway",Font.BOLD,14));
        aadhar.setBounds(300, 490, 400, 30);
        add(aadhar);
        
        JLabel state=new JLabel("Senior Citizen: ");
        state.setFont(new Font("Raleway",Font.BOLD,20));
        state.setBounds(100,540,200,30);
        add(state);
        
        syes=new JRadioButton("Yes");
        syes.setBounds(300,540,60,30);
        syes.setBackground(Color.WHITE);
        add(syes);
        
        sno=new JRadioButton("No");
        sno.setBounds(440,540,60,30);
        sno.setBackground(Color.WHITE);
        add(sno);
        
        ButtonGroup senior=new ButtonGroup();
        senior.add(syes);
        senior.add(sno);
        
        JLabel pincode=new JLabel("Existing Account: ");
        pincode.setFont(new Font("Raleway",Font.BOLD,20));
        pincode.setBounds(100,590,200,30);
        add(pincode);
        
        eyes=new JRadioButton("Yes");
        eyes.setBounds(300,590,60,30);
        eyes.setBackground(Color.WHITE);
        add(eyes);
        
        eno=new JRadioButton("No");
        eno.setBounds(440,590,60,30);
        eno.setBackground(Color.WHITE);
        add(eno);
        
        ButtonGroup existing=new ButtonGroup();
        existing.add(eyes);
        existing.add(eno);
        
        next=new JButton("Next >");
        next.setBackground(Color.BLACK);
        next.setForeground(Color.WHITE);
        next.setFont(new Font("Arial",Font.BOLD,14));
        next.setBounds(620,660,80,30);
        next.addActionListener(this);
        add(next);
        
        getContentPane().setBackground(Color.WHITE);
        
        setSize(850,800);
        setLocation(350,10);
        setVisible(true);
    }
    
    public void actionPerformed(ActionEvent ae){
        String religion=(String)religiontype.getSelectedItem();
        String category=(String)categorytype.getSelectedItem();
        String sincome=(String)income.getSelectedItem();
        String qualification=(String)education.getSelectedItem();
        String soccupation=(String)occupation.getSelectedItem();
        String span=pan.getText();
        String saadhar=aadhar.getText();
        String seniorc=null;
        if(syes.isSelected()){
            seniorc="Yes";
        }
        else if(sno.isSelected()){
            seniorc="No";
        }
        String existingacc=null;
        if(eyes.isSelected()){
            existingacc="Yes";
        }
        else if(eno.isSelected()){
            existingacc="No";
        }
        
        try{
                Conn c=new Conn();
                String query="insert into signuptwo values('"+formno+"','"+religion+"','"+category+"','"+sincome+"','"+qualification+"','"+soccupation+"','"+span+"','"+saadhar+"','"+seniorc+"','"+existingacc+"')";
                c.s.executeUpdate(query);
                
                setVisible(false);
                new SignupThree(formno).setVisible(true);
        }catch(Exception e){
        System.out.println(e);
        }
    }
    
    public static void main(String args[]){
        new SignupTwo("");
    }
}