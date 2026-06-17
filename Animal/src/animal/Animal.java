package animal;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class Animal extends JFrame implements ActionListener {

    JButton login,cancel;
    JTextField tfusername,tfpassword;
    Animal(){
      
        setSize(1278,650);
        setLayout(null);

        JLabel lblproj = new JLabel("Animal Husbandury");
        lblproj.setBounds(500,10,400,35);
        lblproj.setFont(new Font("roman",Font.BOLD,25));
        add(lblproj);
//        
        JLabel lbllog = new JLabel("Login");
        lbllog.setBounds(600,100,400,35);
        lbllog.setFont(new Font("roman",Font.BOLD,25));
        add(lbllog);
        
        
        JLabel lblusername = new JLabel("Username");
        lblusername.setBounds(500,200,100,35);
        lblusername.setFont(new Font("serif",Font.BOLD,20));
        add(lblusername);
        
        tfusername =new JTextField();
        tfusername.setBounds(600,200,200,35);
        tfusername.setFont(new Font("serif",Font.BOLD,20));
        add(tfusername);
        
        JLabel lblpassword = new JLabel("Password");
        lblpassword.setBounds(500,300,100,35);
        lblpassword.setFont(new Font("serif",Font.BOLD,20));
        add(lblpassword);
        
        tfpassword =new JTextField();
        tfpassword.setBounds(600,300,200,35);
        tfpassword.setFont(new Font("serif",Font.BOLD,20));
        add(tfpassword);
        
        login = new JButton("Login");
        login.setBounds(500,400,120,30);
        login.setBackground(Color.blue);
        login.setForeground(Color.white);
        login.addActionListener(this);
        login.setFont(new Font("roman",Font.BOLD,16));
        add(login);
        
        cancel = new JButton("Cancel");
        cancel.setBounds(640,400,120,30);
        cancel.setBackground(Color.blue);
        cancel.setForeground(Color.white);
        cancel.addActionListener(this);
        cancel.setFont(new Font("roman",Font.BOLD,16));
        add(cancel);
        

        
        setVisible(true);
    
    }
    public void actionPerformed(ActionEvent ae){
        if(ae.getSource() == login){
            String username =tfusername.getText();
            String password=tfpassword.getText();
            
            String query ="select * from anilogin where username='"+username+"' and password='"+password+"'";
            
            try{
               Conn c=new Conn();
               ResultSet rs = c.s.executeQuery(query);
               
               if(rs.next()){
               setVisible(false);
               new Project();
               }else{
               JOptionPane.showMessageDialog(null,"Invalid username or password");
               setVisible(false);
               }
            }catch(Exception e){
                e.printStackTrace();
            }
        }else if(ae.getSource()== cancel){
                setVisible(false);
        }
    
    }
   
    public static void main(String[] args) {
     new Animal();
    }
    
}
