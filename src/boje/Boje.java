package boje;

import java.awt.Color;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JButton;
import javax.swing.JColorChooser;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Boje {

    private JFrame frame;
    private JButton btnInnerColor;
    private JButton btnBorderColor; 

    /**
     * Launch the application.
     */
    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    Boje window = new Boje();
                    window.frame.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    /**
     * Create the application.
     */
    public Boje() {
        initialize();
    }
    

    /**
     * Initialize the contents of the frame.
     */
    private void initialize() {
        frame = new JFrame();
        frame.setBounds(100, 100, 450, 300); 
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.getContentPane().setLayout(null);
        
     
        btnBorderColor = new JButton("Border Color"); 
        btnBorderColor.setBounds(140, 39, 162, 61);
        frame.getContentPane().add(btnBorderColor);
        
       
        btnInnerColor = new JButton("Inner Color");
        btnInnerColor.setBounds(140, 129, 162, 61);
        frame.getContentPane().add(btnInnerColor);


        btnInnerColor.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
            
                Color initialColor = btnInnerColor.getBackground(); 
                
                Color chosenColor = JColorChooser.showDialog(
                    frame,                         
                    "Izaberite Boju Dugmeta (Inner)",
                    initialColor                   
                );
                
              
                if (chosenColor != null) {
                    btnInnerColor.setBackground(chosenColor);
                }
            }
        });
        

        btnBorderColor.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
              
                Color initialColor = btnBorderColor.getBackground(); 
                
                Color chosenColor = JColorChooser.showDialog(
                    frame,                          
                    "Izaberite Boju Dugmeta (Border)",       
                    initialColor                    
                );
                
               
                if (chosenColor != null) {
                    btnBorderColor.setBackground(chosenColor);
                }
            }
        });
    }
}