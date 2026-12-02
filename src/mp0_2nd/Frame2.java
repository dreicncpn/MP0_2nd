
package mp0_2nd;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;


public class Frame2 extends JFrame implements ActionListener{
    
    
    JLabel label1;
    JLabel label2;
    AccountManager am;
    JTextField field1;
    JButton button1;
    JButton button2;
    
    JPanel divider;
    
    JLabel label3;
    JPanel panel1;
    JLabel trans1;
    JPanel panel2;
    JLabel trans2;
    JPanel panel3;
    JLabel trans3;
    JPanel panel4;
    JLabel trans4;
    JPanel panel5;
    JLabel trans5;
    
    
    Frame2(AccountManager am){
        
        this.am=am;
        
        label1 = new JLabel(Double.toString(am.getAcc().getBalance()));
        label1.setFont(new Font("Times New Roman", Font.PLAIN, 30));
        label1.setBounds(180, 55, 230, 80);
        label1.setHorizontalAlignment(SwingConstants.CENTER);
        label1.setForeground(Color.WHITE);
        
        label2 = new JLabel("Your Balance:");
        label2.setFont(new Font("Times New Roman", Font.PLAIN, 30));
        label2.setBounds(180, 15, 230, 80);
        label2.setHorizontalAlignment(SwingConstants.CENTER);
        label2.setForeground(Color.WHITE);
        
        field1 = new JTextField(20);
        field1.setBounds(100, 135, 400, 35);
        field1.setForeground(Color.GRAY);
        field1.addKeyListener(new KeyAdapter() {
            @Override
            public void keyTyped(KeyEvent e) {
                char c = e.getKeyChar();
                if(c < '0' || c > '9'){
                    e.consume();
                }
            }
        });
        
        button1 = new JButton("Deposit");
        button1.setBounds(100, 200, 175, 35);
        button1.setBackground(Color.decode("#611e30"));
        button1.setForeground(Color.white);
        button1.setFocusable(false);
        button1.setBorderPainted(false);
        button1.addActionListener(this);
        
        button2 = new JButton("Withdraw");
        button2.setBounds(325, 200, 175, 35);
        button2.setBackground(Color.decode("#611e30"));
        button2.setForeground(Color.white);
        button2.setFocusable(false);
        button2.setBorderPainted(false);
        button2.addActionListener(this);
        
        divider = new JPanel();
        divider.setBounds(8,255,570,1);
        divider.setBackground(Color.decode("#523d45"));
        
        label3 = new JLabel("Transactions");
        label3.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        label3.setBounds(185, 245, 230, 80);
        label3.setHorizontalAlignment(SwingConstants.CENTER);
        label3.setForeground(Color.WHITE);
        
        panel1 = new JPanel();
        panel1.setBounds(100, 300, 400, 30);
        trans1 = new JLabel("No Transactions Yet");
        trans1.setForeground(Color.decode("#592e39"));
        panel1.add(trans1);
        
        panel2 = new JPanel();
        panel2.setBounds(100, 300, 400, 30);
        trans2 = new JLabel("");
        trans2.setForeground(Color.decode("#592e39"));
        panel2.add(trans2);
        
        panel3 = new JPanel();
        panel3.setBounds(100, 300, 400, 30);
        trans3 = new JLabel("");
        trans3.setForeground(Color.decode("#592e39"));
        panel3.add(trans3);
        
        panel4 = new JPanel();
        panel4.setBounds(100, 300, 400, 30);
        trans4 = new JLabel("");
        trans4.setForeground(Color.decode("#592e39"));
        panel4.add(trans4);
        
        panel5 = new JPanel();
        panel5.setBounds(100, 300, 400, 30);
        trans5 = new JLabel("");
        trans5.setForeground(Color.decode("#592e39"));
        panel5.add(trans5);
        
        this.add(label1);
        this.add(label2);
        this.add(field1);
        this.add(button1);
        this.add(button2);
        this.add(divider);
        this.add(panel1);
        this.add(label3);
        this.add(panel2);
        this.add(panel3);
        this.add(panel4);
        this.add(panel5);
    
        this.setLayout(null);
        this.getContentPane().setBackground(Color.decode("#db6e89"));
        this.setSize(600, 400);
        this.setLocationRelativeTo(null);
        this.setResizable(false);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        this.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource()==button1){
            
            if(field1.getText().equals("")){
                JOptionPane.showMessageDialog(null, "Enter deposit amount", "Invalid amount", JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            Double depo = Double.parseDouble(field1.getText());
            
            if(am.deposit(depo)){
                JOptionPane.showMessageDialog(null, "Deposited: " +depo +"\nCurrent balance: " + am.getAcc().getBalance(), "Transaction Successfull", JOptionPane.PLAIN_MESSAGE);
                updateFrame();
                updateTransaction();
            }else{
                
                JOptionPane.showMessageDialog(null, "Minimum deposit amount: 500", "Invalid Amount", JOptionPane.WARNING_MESSAGE);
                updateFrame();
            }
        }
        
        if(e.getSource()==button2){
            
            if(field1.getText().equals("")){
                JOptionPane.showMessageDialog(null, "Enter withdraw amount", "Invalid amount", JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            Double with = Double.parseDouble(field1.getText());
            
            switch(am.withdraw(with)){
            
                case 1 : JOptionPane.showMessageDialog(null, "Minimum withdrawal amount: 1000", "Invalid Amount", JOptionPane.WARNING_MESSAGE);
                
                updateFrame();
                break;
                
                case 2 : JOptionPane.showMessageDialog(null, "Cannot withdraw: " + with +"\nCurrent balance: " + am.getAcc().getBalance(), "Insufficient Balance", JOptionPane.WARNING_MESSAGE);
                
                updateFrame();
                break;
                
                case 3 : JOptionPane.showMessageDialog(null, "Withdrawed: " +with +"\nCurrent balance: " + am.getAcc().getBalance(), "Transaction Successfull", JOptionPane.PLAIN_MESSAGE);
                        
                updateFrame();
                updateTransaction();
                break;
                
                default: System.out.println("Invalid input");
            }
        
        }
    }
    
    void updateFrame(){
        label1.setText(Double.toString(am.getAcc().getBalance()));
        field1.setText("");
        
        for(Transaction tr : am.getHistory()){
           
        }
    }
    
    void updateTransaction(){
    
        JPanel[] panels = {panel1, panel2, panel3, panel4, panel5};
        JLabel[] labels = {trans1, trans2, trans3, trans4, trans5};
        
        int count = am.getHistory().size() - 1;
        
        for(int i = 0; i < am.getHistory().size(); i++){
            
            labels[i].setText(am.getHistory().get(count--).getTransaction());
            panels[i].setBounds(100, 300 + (i * (30 + 10)), 400, 30);
        }
        if(am.getHistory().size() == 1){
            return;
        }
        
        this.setSize(600, 400 + (am.getHistory().size() -1) * 40);
    }
    
}
    

