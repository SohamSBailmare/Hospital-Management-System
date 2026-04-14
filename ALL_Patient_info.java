package Hospital.Management.System;

import net.proteanit.sql.DbUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class ALL_Patient_info extends JFrame {
    ALL_Patient_info(){

        JPanel panel=new JPanel();
        panel.setBounds(5,5,940,540);
        panel.setBackground(new Color(123, 122, 106));
        panel.setLayout(null);
        setVisible(true);
        add(panel);

        setSize(900,550);
        setLayout(null);
        setLocation(300,250);
        setVisible(true);



        JTable table=new JTable();
        table.setBounds(10,50,900,250);
        table.setBackground(new Color(123, 122, 106));
        table.setFont(new Font("Tahoma", Font.BOLD,14));
        panel.add(table);

        try {
            conn c=new conn();
            String q="select*from Patient_info";
            ResultSet resultSet=c.statement.executeQuery(q);
            table.setModel(DbUtils.resultSetToTableModel(resultSet));

        }catch (Exception e){
            e.printStackTrace();
        }

        JLabel label1=new JLabel("ID");
        label1.setBounds(20,12,200,14);
        label1.setFont(new Font("Tahoma", Font.BOLD,14));
        panel.add(label1);

        JLabel label2=new JLabel("Number");
        label2.setBounds(150,12,200,14);
        label2.setFont(new Font("Tahoma", Font.BOLD,14));
        panel.add(label2);

        JLabel label3=new JLabel("Name");
        label3.setBounds(250,12,200,14);
        label3.setFont(new Font("Tahoma", Font.BOLD,14));
        panel.add(label3);

        JLabel label4=new JLabel("Gender");
        label4.setBounds(360,12,200,14);
        label4.setFont(new Font("Tahoma", Font.BOLD,14));
        panel.add(label4);

        JLabel label5=new JLabel("Disease");
        label5.setBounds(480,12,200,14);
        label5.setFont(new Font("Tahoma", Font.BOLD,14));
        panel.add(label5);

        JLabel label6=new JLabel("Room");
        label6.setBounds(600,12,200,14);
        label6.setFont(new Font("Tahoma", Font.BOLD,14));
        panel.add(label6);

        JLabel label7=new JLabel("Time");
        label7.setBounds(700,12,200,14);
        label7.setFont(new Font("Tahoma", Font.BOLD,14));
        panel.add(label7);

        JLabel label8=new JLabel("Deposit");
        label8.setBounds(820,12,200,14);
        label8.setFont(new Font("Tahoma", Font.BOLD,14));
        panel.add(label8);

        JButton button=new JButton("Back");
        button.setBounds(450,310,120,30);
        button.setBackground(Color.BLACK);
        button.setForeground(Color.WHITE);
        panel.add(button);
        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
            }
        });


    }

    public static void main(String[] args) {
        new ALL_Patient_info();
    }
}
