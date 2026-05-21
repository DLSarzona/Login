package open;
import javax.swing.*;
import java.awt.*;
import java.util.*;
import java.io.*;

public class RegisterMenu extends JFrame{
	
	public JLabel a;
	public JTextField a1, a2, a3;
	public JButton b1, b2, b3;

	public RegisterMenu() {
		setSize(300,250);
		setTitle("Register");
		setLayout(null);
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		setLocationRelativeTo(null);
	
		
		a = new JLabel("Fullname");
		a.setBounds(20,-20,100,100);
		add(a);
		a = new JLabel("Username");
		a.setBounds(20,30,100,100);
		add(a);
		a = new JLabel("Password");
		a.setBounds(20,80,100,100);
		add(a);
		
		a1 = new JTextField();
		a1.setBounds(20,40,120,20);
		add(a1);
		a2 = new JTextField();
		a2.setBounds(20,90,120,20);
		add(a2);
		a3 = new JTextField();
		a3.setBounds(20,140,120,20);
		add(a3);
		
		b1 = new JButton("Register");
		b1.setBounds(170,50,90,20);
		add(b1);
		b1.addActionListener(e-> register());
		
		b2 = new JButton("Clear");
		b2.setBounds(170,90,90,20);
		add(b2);
		b2.addActionListener(e->{a1.setText(""); a2.setText(""); a3.setText("");});
		
		b3 = new JButton("Back");
		b3.setBounds(170,130,90,20);
		add(b3);
		b3.addActionListener(e->{new loginMenu(); dispose();});
		
		a.setFont(new Font("Arial", Font.BOLD, 12));
		setVisible(true);
	}
	void register() {
		if(a1.getText().isEmpty() || a2.getText().isEmpty() || a3.getText().isEmpty()) {
		JOptionPane.showMessageDialog(null, "Please fill up all fields!");
		return;}
		
		else {try {
			FileWriter fw = new FileWriter("accounts.txt", true);
			fw.write(a1.getText() + "," + a2.getText() + "," + a3.getText() +"\n");
			fw.close();
			loginMenu d = new loginMenu();
			d.loadUser();
		}catch(IOException e) {System.out.println(e);}
		JOptionPane.showMessageDialog(null, "Account successfully registered!");
		a1.setText(""); a2.setText(""); a3.setText("");}
		
	}
	
	

	}

