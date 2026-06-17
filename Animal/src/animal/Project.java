package animal;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;


public class Project extends JFrame implements ActionListener{
    
    Project(){
    
    setSize(1278,650);
    
    
    
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/veternary.jpg"));
        Image i2=i1.getImage().getScaledInstance(1880,980,Image.SCALE_DEFAULT);
        ImageIcon i3=new ImageIcon(i2); 
        JLabel image = new JLabel(i3);
        add(image);
        
        JMenuBar mb= new JMenuBar();
        
        //New Information
        JMenu newInformation =new JMenu("   Update Data");
        newInformation.setForeground(Color.BLUE);
        mb.add(newInformation);
        
        JMenuItem facultyInfo= new JMenuItem("New Patient Information");
        facultyInfo.setBackground(Color.white);
        facultyInfo.addActionListener(this);
        newInformation.add(facultyInfo);
        
        //data details
        JMenu details =new JMenu("   Fetch Data");
        details.setForeground(Color.BLUE);
        mb.add(details);
        
        JMenuItem faculty= new JMenuItem("Fetch Data");
        faculty.setBackground(Color.white);
        faculty.addActionListener(this);
        details.add(faculty);
        
        
        //search data
        JMenu search =new JMenu("   Search");
        search.setForeground(Color.BLUE);
        mb.add(search);
        
        JMenuItem facult= new JMenuItem("search");
        facult.setBackground(Color.white);
        facult.addActionListener(this);
        search.add(facult);
        
        //search data
        JMenu exit =new JMenu("   Exit");
        exit.setForeground(Color.BLUE);
        mb.add(exit);
        
        JMenuItem facul= new JMenuItem("Exit");
        facul.setBackground(Color.white);
        facul.addActionListener(this);
        exit.add(facul);
        
    
    
    
    setJMenuBar(mb);
    setVisible(true);
    
    }
    
    public void  actionPerformed(ActionEvent ae){
        String msg =ae.getActionCommand();
        
        if(msg.equals("Exit")){
            setVisible(false);
        }else if(msg.equals("search")){
              new data();
        }
        else if(msg.equals("Fetch Data")){
              new search();
        }else{
            new newdata();
        }
    
    }
    
    public static void main(String[] args){
    new Project();
    }
    
}
