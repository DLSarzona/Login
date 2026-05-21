package open;

import java.time.*;
import java.awt.Font;
import javax.swing.table.DefaultTableModel;
import javax.swing.*;
import java.io.*;
import java.awt.event.*;

public class EmpTrack extends JFrame{
	LocalDate now = LocalDate.now();
	JLabel t, c;
	JTextField a1, a2, a3, a4, a5, a6, a7, a8, a9;
	JButton b1, b2, b3, b4, b5;
	JRadioButton r1, r2;
	JComboBox<String> cb;
	ButtonGroup bg;

	DefaultTableModel tb1;
	JTable tb2;
	JScrollPane sp;
	
	public EmpTrack(Accounts acc) {
		loginMenu z = new loginMenu();
		setTitle("Employee Tracker");
		setSize(1000,600);
		setLayout(null);
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		setLocationRelativeTo(null);
		
		t = new JLabel("Welcome, " + acc.name);
		t.setFont(new Font("Arial", Font.BOLD, 15));
		t.setBounds(20,-10,400,100);
		add(t);
		c = new JLabel("Date: " + now);
		c.setBounds(20,10,400,100);
		add(c);
		c = new JLabel("Employee ID");
		c.setBounds(20,30,100,100);
		add(c);
		a1 = new JTextField();
		a1.setBounds(20, 90, 140, 20);
		add(a1);
		
		c = new JLabel("Fullname");
		c.setBounds(20,70,100,100);
		add(c);
		a2 = new JTextField();
		a2.setBounds(20, 130, 140, 20);
		add(a2);
		
		c = new JLabel("Date of Birth");
		c.setBounds(20,110,100,100);
		add(c);
		a3 = new JTextField();
		a3.setBounds(20, 170, 140, 20);
		add(a3);
		
		c = new JLabel("Age");
		c.setBounds(220,30,100,100);
		add(c);
		a4 = new JTextField();
		a4.setBounds(220, 90, 140, 20);
		add(a4);
	
		c = new JLabel("Status");
		c.setBounds(220,70,100,100);
		add(c);
		String[] cs = {"Single", "Married", "Widowed", "Separaed", "Divorced"};
		cb = new JComboBox<>(cs);
		cb.setBounds(220, 130, 120, 20);
		add(cb);
		
		c = new JLabel("Nationality");
		c.setBounds(220,110,100,100);
		add(c);
		a5 = new JTextField();
		a5.setBounds(220, 170, 140, 20);
		add(a5);
		
		c = new JLabel("Gender");
		c.setBounds(420,30,100,100);
		add(c);
		r1 = new JRadioButton("Male");
		r1.setBounds(420,90,60,20);
		add(r1);
		r2 = new JRadioButton("Female");
		r2.setBounds(480, 90, 70, 20);
		add(r2);
		bg = new ButtonGroup();
		bg.add(r1); bg.add(r2);
		
		c = new JLabel("Contact Number");
		c.setBounds(420,70,100,100);
		add(c);
		a6 = new JTextField();
		a6.setBounds(420, 130, 140, 20);
		add(a6);
		
		c = new JLabel("Email");
		c.setBounds(420,110,100,100);
		add(c);
		a7 = new JTextField();
		a7.setBounds(420, 170, 140, 20);
		add(a7);
		
		c = new JLabel("Department");
		c.setBounds(620,70,100,100);
		add(c);
		a8 = new JTextField();
		a8.setBounds(620, 130, 140, 20);
		add(a8);
		
		c = new JLabel("Job");
		c.setBounds(620,110,100,100);
		add(c);
		a9 = new JTextField();
		a9.setBounds(620, 170, 140, 20);
		add(a9);
		
		b1 = new JButton("Add");
		b1.setBounds(800, 90,60, 20);
		add(b1);
		b1.addActionListener(e -> add());
		
		b2 = new JButton("Clear");
		b2.setBounds(870, 90, 70, 20);
		add(b2);
		setVisible(true);
		b2.addActionListener( e -> clear());
		
		b3 = new JButton("Delete");
		b3.setBounds(800, 170,140, 20);
		add(b3);
		b3.addActionListener(e -> delete());
		
		b4 = new JButton("Update");
		b4.setBounds(800, 130, 140, 20);
		add(b4);
		b4.addActionListener(e -> update());
		

		b5 = new JButton("Logout");
		b5.setBounds(850, 510,90, 20);
		add(b5);
		b5.addActionListener(e-> {new loginMenu(); dispose();});
		
		tb1 = new DefaultTableModel();
		tb1.setColumnIdentifiers(new String[] {"Employee ID", "Fullname", "Birth", "Age", "Civil Status", "Nationality", "Gender", "Contact", "Email", "Department", "Job"});
		
		tb2 = new JTable(tb1);
		sp = new JScrollPane(tb2);
		sp.setBounds(20, 200, 920,300);
		add(sp);
		tb2.addMouseListener(new MouseAdapter() {
			public void mouseClicked(MouseEvent e) {
			 int rw = tb2.getSelectedRow();
			 
		if(rw != -1) {
			String gender2 = tb2.getValueAt(rw, 6).toString();
			if(gender2.equals("Male")){
				r1.setSelected(true);
			}
			else {
				r2.setSelected(true);
			}
			
			a1.setText(tb2.getValueAt(rw, 0).toString());
			a2.setText(tb2.getValueAt(rw, 1).toString());
			a3.setText(tb2.getValueAt(rw, 2).toString());
			a4.setText(tb2.getValueAt(rw, 3).toString());
			cb.setSelectedItem(tb2.getValueAt(rw, 4).toString());
			a5.setText(tb2.getValueAt(rw, 5).toString());
			a6.setText(tb2.getValueAt(rw, 7).toString());
			a7.setText(tb2.getValueAt(rw, 8).toString());
			a8.setText(tb2.getValueAt(rw, 9).toString());
			a9.setText(tb2.getValueAt(rw, 10).toString());

		}
			
		}});
	}
	
	public void add() {		
		
		String p1 = a1.getText();
		String p2 = a2.getText();
		String p3 = a3.getText();
		String p4 = a4.getText();
		String p5 = a5.getText();
		String p6 = a6.getText();
		String p7 = a7.getText();
		String p8 = a8.getText();
		String p9 = a9.getText();
		String cp = (String) cb.getSelectedItem();
		String gender = "";
		
		if(p1.isEmpty()) {
			JOptionPane.showMessageDialog(null, "Please fill all fields!", "Error", JOptionPane.WARNING_MESSAGE);
		return;
		}
		
		if (r1.isSelected()) {
			gender = "Male";
		}
		else {
			gender = "Female";
		}
		
		tb1.addRow(new Object[] {p1, p2, p3, p4, cp, p5, gender, p6, p7, p8, p9});
		
		try {
			
			FileWriter fw = new FileWriter("emp.txt", true);
			fw.write(p1 + "#" + p2 + "#" + p3 + "#" + p4 + "#" + cp + "#" + p5 + "#" + gender + "#" + p6 + "#" + p7 + "#" + p8 + "#" + p9 + "\n");
			
			fw.close();
		}
		catch(IOException f) {
			JOptionPane.showMessageDialog(null, "Error saving file", "Error", JOptionPane.WARNING_MESSAGE);
		}
		
	}
		
	public void clear() {
		a1.setText(null);
		a2.setText(null);
		a3.setText(null);
		a4.setText(null);
		a5.setText(null);
		a6.setText(null);
		a7.setText(null);
		a8.setText(null);
		a9.setText(null);
		cb.setSelectedIndex(0);
		bg.clearSelection();
	}
	
	public void delete() {
		int rw = tb2.getSelectedRow();
		
		if(rw != -1) {
			tb1.removeRow(rw);
		}
		
		a1.setText(null);
		a2.setText(null);
		a3.setText(null);
		a4.setText(null);
		a5.setText(null);
		a6.setText(null);
		a7.setText(null);
		a8.setText(null);
		a9.setText(null);
		cb.setSelectedIndex(0);
		bg.clearSelection();
	}
	
	public void update() {
		String gender = "";
		
		if(r1.isSelected()) {
			gender = "Male";
		}
		else {
			gender = "Female";
		}
		
		int rw = tb2.getSelectedRow();
		
		tb1.setValueAt(a1.getText(), rw, 0);
		tb1.setValueAt(a2.getText(), rw, 1);
		tb1.setValueAt(a3.getText(), rw, 2);
		tb1.setValueAt(a4.getText(), rw, 3);
		tb1.setValueAt(cb.getSelectedItem(), rw, 4);
		tb1.setValueAt(a5.getText(), rw, 5);
		tb1.setValueAt(gender, rw, 6);
		tb1.setValueAt(a6.getText(), rw, 7);
		tb1.setValueAt(a7.getText(), rw, 8);
		tb1.setValueAt(a8.getText(), rw, 9);
		tb1.setValueAt(a9.getText(), rw, 10);
	}
	
	
}