
package mp0_2nd;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

public class Frame1 extends JFrame implements ActionListener{
    
    JLabel label1;
    JButton button1;
    JTextField field1;
    JPasswordField field2;
    String password;
    JLabel show;
    AccountManager am;
    
    Frame1(){
        
        am = new AccountManager();
        
        label1 = new JLabel("Log in");
        label1.setFont(new Font("Times New Roman", Font.PLAIN, 30));
        label1.setBounds(180, 15, 230, 80);
        label1.setHorizontalAlignment(SwingConstants.CENTER);
        label1.setForeground(Color.WHITE);
        
        field1 = new JTextField(20);
        field2 = new JPasswordField(20);
        field1.setBounds(100, 100, 400, 35);
        field2.setBounds(100, 155, 400, 35);
        
        String ph1 = "Enter Username";
        String ph2 = "Enter Pin";
        
        field1.setText(ph1);
        field2.setText(ph2);
        field1.setForeground(Color.GRAY);
        field2.setForeground(Color.GRAY);
        field2.setEchoChar((char) 0);
        field1.addFocusListener(new FocusListener() {
            @Override
            public void focusGained(FocusEvent e) {
                if(field1.getText().equals(ph1)){
                    field1.setText("");
                    field1.setForeground(Color.BLACK);
                }
            }
            @Override
            public void focusLost(FocusEvent e) {
                if(field1.getText().isEmpty()){
                    field1.setText(ph1);
                    field1.setForeground(Color.GRAY);
                }
            }
        });
        
        field2.addFocusListener(new FocusListener() {
            @Override
            public void focusGained(FocusEvent e) {
                String textF = new String(field2.getPassword());
                if(textF.equals(ph2)){
                    field2.setText("");
                    field2.setForeground(Color.BLACK);
                    field2.setEchoChar('*');
                }
            }

            @Override
            public void focusLost(FocusEvent e) {
                if(field2.getPassword().length==0){
                    field2.setText(ph2);
                    field2.setForeground(Color.GRAY);
                    field2.setEchoChar((char)0);
                }
            }
        });
        
        show = new JLabel("Show");
        show.setFont( new Font("Times New Roman", Font.PLAIN, 12));
        show.setBounds(505,156, 100, 30);
        show.setForeground(Color.decode("#592e39"));
        show.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        
        show.addMouseListener(new MouseAdapter() {
            boolean censor = true;
            
            @Override
            public void mouseClicked(MouseEvent e) {
                if(censor){
                 field2.setEchoChar((char) 0);
                 censor = false;
                }else{
                field2.setEchoChar('*');
                 censor = true;
                }
            }
            @Override
            public void mouseEntered(MouseEvent e) {
                show.setForeground(Color.DARK_GRAY);
            }
            @Override
            public void mouseExited(MouseEvent e) {
                show.setForeground(Color.decode("#592e39"));
            }
        
        });

        button1 = new JButton("Log In");
        button1.setBounds(200, 220, 175, 35);
        button1.setBackground(Color.decode("#611e30"));
        button1.setForeground(Color.white);
        button1.setFocusable(false);
        button1.setBorderPainted(false);
        button1.addActionListener(this);
        
        this.add(label1);
        this.add(field1);
        this.add(field2);
        this.add(button1);
        this.add(show);
        
        this.setLayout(null);
        this.getContentPane().setBackground(Color.decode("#db6e89"));
        this.setSize(600, 350);
        this.setLocationRelativeTo(null);
        this.setResizable(false);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        this.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        
        if(e.getSource()==button1){
            
            String pass = new String(field2.getPassword());
            
            if(pass.equals("Enter Pin") || pass.equals("") || field1.getText().equals("Enter Username") || field1.getText().equals("Enter Username")){
                
                JOptionPane.showMessageDialog(null, "Enter username and password", "Missing Credentials", JOptionPane.WARNING_MESSAGE);
                
            }else if(!am.checkLogin(field1.getText(), pass)){
                
                JOptionPane.showMessageDialog(null, "Wrong username or password", "Wrong Credentials", JOptionPane.WARNING_MESSAGE);
                
            }else{
                new Frame2(am);
                this.dispose();
            }
        }
    }
    
}
