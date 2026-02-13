package org.example;

import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class Form_GUI extends JFrame {
    JTextField textName ,textBatch;
    JTextArea textAddress;
    JButton btnAdd,btnUpdate,btnView,btnDelete;

    public Form_GUI(){
        setTitle("Students Entry Form");
        setSize(500,250);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BoxLayout(getContentPane(),BoxLayout.Y_AXIS)); //Layout for Main Frame

        //Form Panel
        JPanel formpanel = new JPanel(new GridLayout(3,2,10,10));
        formpanel.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));
        JLabel nameLabel = new JLabel("Enter name:");
        textName = new JTextField();
        formpanel.add(nameLabel);
        formpanel.add(textName);

        JLabel batchLabel = new JLabel("Enter Batch:");
        textBatch = new JTextField();
        formpanel.add(batchLabel);
        formpanel.add(textBatch);

        JLabel addressLabel = new JLabel("Enter Address:");
        textAddress = new JTextArea();
        formpanel.add(addressLabel);
        formpanel.add(new JScrollPane(textAddress));

        add(formpanel);

        //Button Panel
        JPanel buttonpanel = new JPanel(new FlowLayout());
        btnAdd = new JButton("Add");
        btnUpdate = new JButton("Update");
        btnView = new JButton("Select");
        btnDelete = new JButton("Delete");

        buttonpanel.add(btnAdd);
        buttonpanel.add(btnUpdate);
        buttonpanel.add(btnView);
        buttonpanel.add(btnDelete);

        add(buttonpanel);

        //buttons Actions
        btnAdd.addActionListener(e -> addStudent());
        btnUpdate.addActionListener(e -> updateStudent());
        btnView.addActionListener(e -> viewStudent());
        btnDelete.addActionListener(e -> deleteStudent());

        setVisible(true);


    }
    // When Button Add
        public void addStudent(){
        String name = textName.getText();
        String batch = textBatch.getText();
        String address = textAddress.getText();

        try (Connection con = DBconnection.getConnection()){
            String addQuery = "insert into students(name,batch,address) values(?,?,?)";
            PreparedStatement ps = con.prepareStatement(addQuery);
            ps.setString(1,name);
            ps.setString(2,batch);
            ps.setString(3,address);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(this,"Student Added!");
            textName.setText("");
            textBatch.setText("");
            textAddress.setText("");
        }
        catch (Exception e){
            JOptionPane.showMessageDialog(this,"Error:"+e.getMessage());
        }
        }

    //When Button Update
        public void updateStudent(){
                String idStr = JOptionPane.showInputDialog(this,"Enter the ID you want to update");
                if (idStr == null)return;
                int id = Integer.parseInt(idStr);
                String name = textName.getText();
                String batch = textBatch.getText();
                String address = textAddress.getText();

                try (Connection con = DBconnection.getConnection()){
                    String updateQuery = "update students set name = ?, batch = ?, address = ? where id = ?";
                    PreparedStatement ps = con.prepareStatement(updateQuery);
                    ps.setString(1,name);
                    ps.setString(2,batch);
                    ps.setString(3,address);
                    ps.setInt(4,id);
                    int result=ps.executeUpdate();
                    if (result > 0){
                        JOptionPane.showMessageDialog(this,"Student Updated Successfully");
                    }
                    else {
                        JOptionPane.showMessageDialog(this,"ID not found");
                    }
                }
                catch (Exception e){
                    JOptionPane.showMessageDialog(this,"Error:"+e.getMessage());
                }
            }


    //When Button View
    public void viewStudent(){
        try (Connection con = DBconnection.getConnection()){
            String viewQuery = "select * from students";
            PreparedStatement ps = con.prepareStatement(viewQuery);
            ResultSet rs = ps.executeQuery();

            StringBuilder data = new StringBuilder();

            while (rs.next()){
                data.append(rs.getInt("id")).append(" ")
                        .append(rs.getString("name")).append(" ")
                        .append(rs.getString("batch")).append(" ")
                        .append(rs.getString("address"))
                        .append("\n");
            }

            JTextArea area = new JTextArea(data.toString());
            area.setEditable(false);

            JOptionPane.showMessageDialog(
                    this,
                    new JScrollPane(area),
                    "Student List",
                    JOptionPane.INFORMATION_MESSAGE
            );

        }
        catch (Exception e){
            JOptionPane.showMessageDialog(this,"Error:"+e.getMessage());
        }
    }

    //When Button Delete
        public void deleteStudent(){
            String idStr = JOptionPane.showInputDialog(this,"Enter the ID you want to Delete");
            if (idStr == null)return;
            int id = Integer.parseInt(idStr);
            try (Connection con = DBconnection.getConnection()){
                String deleteQuery = "delete from students where id = ?";
                PreparedStatement ps = con.prepareStatement(deleteQuery);
                ps.setInt(1,id);
                int result=ps.executeUpdate();
                if (result > 0){
                    JOptionPane.showMessageDialog(this,"Student Deleted Successfully");
                }
                else {
                    JOptionPane.showMessageDialog(this,"ID not found");
                }
            }
            catch (Exception e){
                JOptionPane.showMessageDialog(this,"Error:"+e.getMessage());
            }
        }
}

