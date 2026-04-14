package Hospital.Management.System;

import net.proteanit.sql.DbUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class Ambulance extends JFrame {
    Ambulance(){

        JPanel panel=new JPanel();
        panel.setBounds(5,5,940,540);
        panel.setBackground(new Color(223, 223, 222));
        panel.setLayout(null);
        setVisible(true);
        add(panel);

        setSize(900,550);
        setLayout(null);
        setLocation(300,250);
        setVisible(true);



        JTable table=new JTable();
        table.setBounds(10,50,900,250);
        table.setBackground(new Color(223, 223, 222));
        table.setFont(new Font("Tahoma", Font.BOLD,14));
        panel.add(table);

        try {
            conn c=new conn();
            String q="select*from ambulance";
            ResultSet resultSet=c.statement.executeQuery(q);
            table.setModel(DbUtils.resultSetToTableModel(resultSet));

        }catch (Exception e){
            e.printStackTrace();
        }

        JLabel label1=new JLabel("Name");
        label1.setBounds(20,12,200,14);
        label1.setFont(new Font("Tahoma", Font.BOLD,14));
        panel.add(label1);

        JLabel label2=new JLabel("Gender");
        label2.setBounds(264,12,200,14);
        label2.setFont(new Font("Tahoma", Font.BOLD,14));
        panel.add(label2);

        JLabel label3=new JLabel("Car Name");
        label3.setBounds(366,12,200,14);
        label3.setFont(new Font("Tahoma", Font.BOLD,14));
        panel.add(label3);

        JLabel label4=new JLabel("Available");
        label4.setBounds(500,12,200,14);
        label4.setFont(new Font("Tahoma", Font.BOLD,14));
        panel.add(label4);

        JLabel label5=new JLabel("Location");
        label5.setBounds(700,12,200,14);
        label5.setFont(new Font("Tahoma", Font.BOLD,14));
        panel.add(label5);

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
        new Ambulance();

    }
}
