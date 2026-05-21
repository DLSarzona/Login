package open;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class AdminMenu extends JFrame{
	DefaultTableModel tb;
	JTable tble;
	JScrollPane sp;
	
	

	JLabel a;
public AdminMenu(){
	setSize(800,400);
	setTitle("Account Management");
	setLayout(null);
	setDefaultCloseOperation(EXIT_ON_CLOSE);
	setLocationRelativeTo(null);
	
	
	
	
	tb = new DefaultTableModel();
	tb.setColumnIdentifiers(new String[] {"Fullname", "Username", "Password"});
	tble = new JTable(tb);
	sp = new JScrollPane(tble);
	sp.setBounds(260,10,500,270);
	add(sp);
	
	
	setVisible(true);
}
}
