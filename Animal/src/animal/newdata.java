
package animal;

import com.toedter.calendar.JDateChooser;
import javax.swing.*;
import java.awt.*;
import java.util.*;

import java.awt.event.*;

public class newdata extends JFrame implements ActionListener {
    
    JTextField tfname,tffname,tfrollno, tfaddress,tfphone,tfemail,tfx,tfxii,tfadar;
    
    JDateChooser dcdob;
    JComboBox cbcourse, cbbranch;
    JButton submit,cancel;
    
    
    
    newdata () {
    
        setSize(900,600);
        setLocation(350,50);
        setLayout(null);
        
        JLabel heading =new JLabel("New Animal Details");
        heading.setBounds(310,30,500,50);
        heading.setFont(new Font("serif",Font.BOLD,30));
        add(heading);
        
        JLabel lblname=new JLabel("Animal");
        lblname.setBounds(50,150,100,30);
        lblname.setFont(new Font("serif",Font.BOLD,20));
        add(lblname);
        
        tfname=new JTextField();
        tfname.setBounds(200,150,150,30);
        add(tfname);
        
        JLabel lblfname=new JLabel("Owner's Name");
        lblfname.setBounds(400,150,200,30);
        lblfname.setFont(new Font("serif",Font.BOLD,20));
        add(lblfname);
        
        tffname=new JTextField();
        tffname.setBounds(600,150,150,30);
        add(tffname);
        
        JLabel lblrollno=new JLabel("Disease");
        lblrollno.setBounds(50,200,200,30);
        lblrollno.setFont(new Font("serif",Font.BOLD,20));
        add(lblrollno);
        
        tfrollno =new JTextField();
        tfrollno.setBounds(200,200,150,30);
        tfrollno.setFont(new Font("serif",Font.BOLD,20));
        add(tfrollno);
        
        JLabel lbldob=new JLabel("Date");
        lbldob.setBounds(400,200,200,30);
        lbldob.setFont(new Font("serif",Font.BOLD,20));
        add(lbldob);
        
        dcdob =new JDateChooser();
        dcdob.setBounds(600,200,150,30);
        add(dcdob);
        
        JLabel lbladdress=new JLabel("Address");
        lbladdress.setBounds(50,250,200,30);
        lbladdress.setFont(new Font("serif",Font.BOLD,20));
        add(lbladdress);
        
        tfaddress=new JTextField();
        tfaddress.setBounds(200,250,150,30);
        add(tfaddress);
        
        JLabel lblphone=new JLabel("Phone no");
        lblphone.setBounds(400,250,200,30);
        lblphone.setFont(new Font("serif",Font.BOLD,20));
        add(lblphone);
        
        tfphone=new JTextField();
        tfphone.setBounds(600,250,150,30);
        add(tfphone);
        
        JLabel lblemail=new JLabel("Amount");
        lblemail.setBounds(50,300,200,30);
        lblemail.setFont(new Font("serif",Font.BOLD,20));
        add(lblemail);
        
        tfemail=new JTextField();
        tfemail.setBounds(200,300,150,30);
        add(tfemail);
        
        JLabel lblcourse=new JLabel("Payment");
        lblcourse.setBounds(400,300,200,30);
        lblcourse.setFont(new Font("serif",Font.BOLD,20));
        add(lblcourse);
        
        String course[]={"Paid","Unpaid"};
        cbcourse = new JComboBox(course);
        cbcourse.setBounds(600,300,150,30);
        add(cbcourse);
        
        submit = new JButton("Submit");
        submit.setBounds(250,450,120,30);
        submit.setBackground(Color.black);
        submit.setForeground(Color.white);
        submit.addActionListener(this);
        submit.setFont(new Font("roman",Font.BOLD,16));
        add(submit);
        
        cancel = new JButton("Cancel");
        cancel.setBounds(450,450,120,30);
        cancel.setBackground(Color.black);
        cancel.setForeground(Color.white);
        cancel.addActionListener(this);
        cancel.setFont(new Font("roman",Font.BOLD,16));
        add(cancel);
        
        setVisible(true);
    }
    
    public void actionPerformed(ActionEvent ae){
        if(ae.getSource()==submit){
            String name =tfname.getText(); 
            String fname=tffname.getText();
            String rollno=tfrollno.getText();
            String dob=((JTextField)dcdob.getDateEditor().getUiComponent()).getText();
            String address=tfaddress.getText();
            String phone=tfphone.getText();
            String email=tfemail.getText();
            
            
            String course=(String) cbcourse.getSelectedItem();
            
            try{
                String query ="insert into animal3 values('"+name+"','"+fname+"','"+rollno+"','"+dob+"','"+address+"','"+phone+"','"+email+"','"+course+"')";
                
                Conn con=new Conn();
                con.s.executeUpdate(query);
                
                JOptionPane.showMessageDialog(null,"Updated Successfully");
                setVisible(false);
            }catch (Exception e){
                  e.printStackTrace();
            }
        
        }else {
        setVisible(false);
        }
    
    
    }
    
    
    
    public static void main(String[] args){
         new newdata();
    
    }
    
}

    

