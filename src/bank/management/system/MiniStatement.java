package bank.management.system;
import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class MiniStatement extends JFrame{
    
    String pinnumber;
    
    MiniStatement(String pinnumber){
        
        this.pinnumber=pinnumber;
        
        setTitle("Mini Statement");
        setLayout(null);
        
        JLabel mini=new JLabel();
        mini.setBounds(20,120,400,200);
        add(mini);
        
        JLabel bank=new JLabel("Indian Bank");
        bank.setBounds(150,20,100,20);
        add(bank);
        
        JLabel card=new JLabel();
        card.setBounds(20,80,300,20);
        add(card);
        
        JLabel balance=new JLabel();
        balance.setBounds(20,350,300,20);
        add(balance);
        
        try{
            Conn con=new Conn();
            ResultSet rs=con.s.executeQuery("select * from login where pin_no ='"+pinnumber+"'");
            while(rs.next()){
                card.setText("Card Number: "+rs.getString("card_no").substring(0,4)+"XXXXXXXX"+rs.getString("card_no").substring(12));
            }
        }catch(Exception e){
            System.out.println(e);
        }
        try{
            Conn con=new Conn();
            ResultSet rs=con.s.executeQuery("select * from bank where pin_no ='"+pinnumber+"' order by date desc limit 5");
            while(rs.next()){
                mini.setText(mini.getText()+"<html>"+rs.getString("date")+"&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;"+rs.getString("type")+"&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;"+rs.getString("amount")+"<br><br><html>");
            }
        }catch(Exception e){
            System.out.println(e);
        }
        try{
            Conn con=new Conn();
            int bal=0;
            ResultSet rs=con.s.executeQuery("select * from bank where pin_no ='"+pinnumber+"'");
            while(rs.next()){
            if(rs.getString("type").equals("Deposit")){
                        bal+=Integer.parseInt(rs.getString("amount"));
               }
            else{
                        bal-=Integer.parseInt(rs.getString("amount"));
               }
            }
            balance.setText("Your current account balance is Rs."+bal);
        }catch(Exception e){
            System.out.println(e);
        }
        
        setSize(400,500);
        setLocation(20,20);
        getContentPane().setBackground(Color.WHITE);
        setVisible(true);
        
    }
    public static void main(String args[]){
        new MiniStatement("");
    }
}
