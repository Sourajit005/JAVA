package com.jdbc.practice;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JTextField;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.FlowLayout;
import javax.swing.JLabel;import javax.swing.JOptionPane;

import java.awt.Dimension;
import java.awt.Point;

public class DisplayImage extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField field;
	private JLabel imageLabel;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				DisplayImage f = new DisplayImage();
				f.setLocationRelativeTo(null);
				f.setVisible(true);
//				try {
//					DisplayImage frame = new DisplayImage();
//					frame.setVisible(true);
//				} catch (Exception e) {
//					e.printStackTrace();
//				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public DisplayImage() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		field = new JTextField();
		field.setBounds(93, 14, 105, 35);
		contentPane.add(field);
		field.setColumns(10);
		
		JButton button = new JButton("Show Image");
		button.setBounds(229, 14, 105, 35);
		button.setPreferredSize(new Dimension(105, 35));
		button.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String str = field.getText();
				int id = Integer.parseInt(str);
				ImageIcon icon = Helper.getImageIconById(id,ConnectionProvider.getConnection());
				if(icon == null) {
					JOptionPane.showMessageDialog(null, "no image is found of your id");
				}else {
					imageLabel.setIcon(icon);
				}
				imageLabel.setIcon(icon);
			}
		});
		contentPane.add(button);
		
		imageLabel = new JLabel("");
		imageLabel.setLocation(new Point(93, 59));
		imageLabel.setPreferredSize(new Dimension(60, 20));
		imageLabel.setSize(new Dimension(241, 165));
		contentPane.add(imageLabel);
		
		button.addActionListener(new ActionListener() {
		    public void actionPerformed(ActionEvent e) {
		        String str = field.getText().trim();
		        if (str.isEmpty()) {
		            JOptionPane.showMessageDialog(null, "Please enter an ID first!");
		            return;
		        }
		        try {
		            int id = Integer.parseInt(str);
		            ImageIcon icon = Helper.getImageIconById(id, ConnectionProvider.getConnection());
		            if (icon == null) {
		                JOptionPane.showMessageDialog(null, "No image found for ID " + id);
		            } else {
		                imageLabel.setIcon(icon);
		            }
		        } catch (NumberFormatException ex) {
		            JOptionPane.showMessageDialog(null, "Invalid ID format. Please enter a number.");
		        }
		    }
		});

	}

}
