package open;
import javax.swing.*;
import java.util.*;
import java.awt.*;
import java.io.*;
public class loginMenu extends JFrame {
	
	ArrayList<Accounts> info = new ArrayList<>();
	JLabel logintxt;
	JTextField u1;
	JPasswordField p1;
	JButton l1, l2, l3;
	
	
	public loginMenu() {
		setSize(300,250);
		setTitle("Login");
		setLayout(null);
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		setLocationRelativeTo(null);
		
		logintxt = new JLabel("Enter Username");
		logintxt.setBounds(20,10,100,100);
		add(logintxt);
		logintxt = new JLabel("Enter Password");
		logintxt.setBounds(20,60,100,100);
		add(logintxt);
		
		u1 = new JTextField();
		u1.setBounds(20,70,120,20);
		add(u1);
		p1 = new JPasswordField();
		p1.setBounds(20,120,120,20);
		add(p1);
		
		l1 = new JButton("Login");
		l1.setBounds(170,50,90,20);
		add(l1);
		l1.addActionListener(e->
		{ 
			Accounts loggedUser = null;
			Boolean fol = false;
			String p2 =  new String(p1.getPassword());
			for(int a = 0; a<info.size(); a++) {
				if (info.get(a).user.equals(u1.getText()) && info.get(a).pass.equals(p2) ) {
					loggedUser = info.get(a);
					fol = true;
					break;
				}
			}
			if(fol) {new EmpTrack(loggedUser); dispose();}
			
			else {JOptionPane.showMessageDialog(null, "Incorrect username or password.");}
				
		});
		
		
		l2 = new JButton("Register");
		l2.setBounds(170,90,90,20);
		add(l2);
		l2.addActionListener(e -> {new RegisterMenu(); dispose();});
		
		l3 = new JButton("Exit");
		l3.setBounds(170,130,90,20);
		add(l3);
		l3.addActionListener(e->{dispose();});
		
		
		
		
		logintxt.setFont(new Font("Arial", Font.BOLD, 12));
		setVisible(true);
	}
	public void loadUser() {
		try {
			BufferedReader br = 
					new BufferedReader(new FileReader("accounts.txt"));
			String line;
			while ((line = br.readLine()) != null) {
				String[] data = line.split(",");
				String fn = data[0];
				String user = data[1];
				String pass = data[2];
				
				info.add(new Accounts(fn, user, pass));
				
			}
			br.close();
		}catch(IOException e) {}
	}
public static void main(String[]args) {
	loginMenu d = new loginMenu();
	d.loadUser();
	
	
}
}
