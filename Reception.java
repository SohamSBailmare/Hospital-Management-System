package Hospital.Management.System;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Reception extends JFrame {

    Reception(){

        JPanel panel=new JPanel();
        panel.setLayout(null);
        panel.setBounds(5,160,1525,670);
        panel.setBackground(new Color(223, 223, 222));
        add(panel);

        JPanel panel1=new JPanel();
        panel1.setLayout(null);
        panel1.setBounds(5,5,1525,150);
        panel1.setBackground(new Color(223, 223, 222));
        add(panel1);

        ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("icon/dr.png"));
        Image image=i1.getImage().getScaledInstance(250,250,Image.SCALE_DEFAULT);
        ImageIcon i2=new ImageIcon(image);
        JLabel label=new JLabel(i2);
        label.setBounds(1250,0,230,250);
        add(label);
        panel1.add(label);

        ImageIcon i11=new ImageIcon(ClassLoader.getSystemResource("icon/amb.png"));
        Image image1=i11.getImage().getScaledInstance(300,100,Image.SCALE_DEFAULT);
        ImageIcon i22=new ImageIcon(image1);
        JLabel label1=new JLabel(i22);
        label1.setBounds(1000,50,300,100);
        add(label1);
        panel1.add(label1);

        JButton btm1=new JButton("Add New Patient");
        btm1.setBounds(30,15,200,30);
        btm1.setBackground(new Color(140, 171, 168));
        panel1.add(btm1);
        btm1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new NEW_PATIENT();

            }
        });

        JButton btm2=new JButton("Room");
        btm2.setBounds(30,58,200,30);
        btm2.setBackground(new Color(140, 171, 168));
        panel1.add(btm2);
        btm2.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new Room();

            }
        });

        JButton btm3=new JButton("Department");
        btm3.setBounds(30,100,200,30);
        btm3.setBackground(new Color(140, 171, 168));
        panel1.add(btm3);
        btm3.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new Department();

            }
        });

        JButton btm4=new JButton("All Employee Info");
        btm4.setBounds(270,15,200,30);
        btm4.setBackground(new Color(140, 171, 168));
        panel1.add(btm4);
        btm4.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new Employee_info();

            }
        });

        JButton btm5=new JButton("Patient Info");
        btm5.setBounds(270,58,200,30);
        btm5.setBackground(new Color(140, 171, 168));
        panel1.add(btm5);
        btm5.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new ALL_Patient_info();

            }
        });

        JButton btm6=new JButton("Patient Discharge");
        btm6.setBounds(270,100,200,30);
        btm6.setBackground(new Color(140, 171, 168));
        panel1.add(btm6);
        btm6.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new patient_discharge();

            }
        });

        JButton btm7=new JButton("Upadate Patient Details");
        btm7.setBounds(510,15,200,30);
        btm7.setBackground(new Color(140, 171, 168));
        panel1.add(btm7);
        btm7.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new update_patient_details();

            }
        });

        JButton btm8=new JButton("Hospital Ambulance");
        btm8.setBounds(510,58,200,30);
        btm8.setBackground(new Color(140, 171, 168));
        panel1.add(btm8);
        btm8.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new Ambulance();

            }
        });


        JButton btm9=new JButton("Search Room");
        btm9.setBounds(510,100,200,30);
        btm9.setBackground(new Color(140, 171, 168));
        panel1.add(btm9);
        btm9.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new SearchRoom();

            }
        });

        JButton btm10=new JButton("Logout");
        btm10.setBounds(750,15,200,30);
        btm10.setBackground(new Color(140, 171, 168));
        panel1.add(btm10);
        btm10.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
                new Login();

            }
        });


        setSize(1950,1090);
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);
        setVisible(true);
    }

    public static void main(String[] args){
        new Reception();

    }
}
