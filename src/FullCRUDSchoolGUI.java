import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class FullCRUDSchoolGUI {

    static final String DB_URL = "jdbc:mysql://localhost:3306/school_management_system1?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
    static final String USER = "root";
    static final String PASS = "dbms";

    JFrame frame;

    public FullCRUDSchoolGUI() {
        frame = new JFrame("School Management System");
        frame.setSize(900, 500);

        JTabbedPane tabs = new JTabbedPane();
        tabs.add("Students", studentPanel());
        tabs.add("Teachers", teacherPanel());
        tabs.add("Courses", coursePanel());

        frame.add(tabs);
        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    // ================= STUDENTS =================
    JPanel studentPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        DefaultTableModel model = new DefaultTableModel(
                new String[]{"ID","Name","Class","Mark"},0);
        JTable table = new JTable(model);

        JButton load=new JButton("Load");
        JButton add=new JButton("Add");
        JButton update=new JButton("Update");
        JButton delete=new JButton("Delete");

        JPanel btn=new JPanel();
        btn.add(load);btn.add(add);btn.add(update);btn.add(delete);

        load.addActionListener(e->{
            model.setRowCount(0);
            try(Connection c=DriverManager.getConnection(DB_URL,USER,PASS)){
                ResultSet rs=c.createStatement().executeQuery("SELECT * FROM students");
                while(rs.next())
                    model.addRow(new Object[]{rs.getInt(1),rs.getString(2),rs.getString(3),rs.getInt(4)});
            }catch(Exception ex){ex.printStackTrace();}
        });

        add.addActionListener(e->{
            try(Connection c=DriverManager.getConnection(DB_URL,USER,PASS)){
                PreparedStatement ps=c.prepareStatement(
                        "INSERT INTO students VALUES (?,?,?,?)");
                ps.setInt(1,Integer.parseInt(JOptionPane.showInputDialog("ID")));
                ps.setString(2,JOptionPane.showInputDialog("Name"));
                ps.setString(3,JOptionPane.showInputDialog("Class"));
                ps.setInt(4,Integer.parseInt(JOptionPane.showInputDialog("Mark")));
                ps.executeUpdate();
            }catch(Exception ex){ex.printStackTrace();}
        });

        // ✅ UPDATE WITH SINGLE FORM
        update.addActionListener(e->{
            int r = table.getSelectedRow();
            if(r == -1) return;

            int id = (int) model.getValueAt(r,0);

            JTextField nameField = new JTextField(model.getValueAt(r,1).toString());
            JTextField classField = new JTextField(model.getValueAt(r,2).toString());
            JTextField markField = new JTextField(model.getValueAt(r,3).toString());

            JPanel form = new JPanel(new GridLayout(3,2));
            form.add(new JLabel("Name:"));
            form.add(nameField);
            form.add(new JLabel("Class:"));
            form.add(classField);
            form.add(new JLabel("Mark:"));
            form.add(markField);

            int result = JOptionPane.showConfirmDialog(null, form,
                    "Update Student", JOptionPane.OK_CANCEL_OPTION);

            if(result == JOptionPane.OK_OPTION){
                try(Connection c = DriverManager.getConnection(DB_URL,USER,PASS)){
                    PreparedStatement ps = c.prepareStatement(
                            "UPDATE students SET name=?, class=?, mark=? WHERE student_id=?");

                    ps.setString(1, nameField.getText());
                    ps.setString(2, classField.getText());
                    ps.setInt(3, Integer.parseInt(markField.getText()));
                    ps.setInt(4, id);

                    ps.executeUpdate();
                }catch(Exception ex){ex.printStackTrace();}
            }
        });

        delete.addActionListener(e->{
            int r=table.getSelectedRow(); if(r==-1)return;
            int id=(int)model.getValueAt(r,0);

            try(Connection c=DriverManager.getConnection(DB_URL,USER,PASS)){
                PreparedStatement ps=c.prepareStatement(
                        "DELETE FROM students WHERE student_id=?");
                ps.setInt(1,id);
                ps.executeUpdate();
            }catch(Exception ex){ex.printStackTrace();}
        });

        panel.add(new JScrollPane(table));
        panel.add(btn,BorderLayout.SOUTH);
        return panel;
    }

    // ================= TEACHERS =================
    JPanel teacherPanel() {
        JPanel panel=new JPanel(new BorderLayout());
        DefaultTableModel model=new DefaultTableModel(
                new String[]{"ID","Name","Subject","Salary"},0);
        JTable table=new JTable(model);

        JButton load=new JButton("Load");
        JButton add=new JButton("Add");
        JButton update=new JButton("Update");
        JButton delete=new JButton("Delete");

        JPanel btn=new JPanel();
        btn.add(load);btn.add(add);btn.add(update);btn.add(delete);

        load.addActionListener(e->{
            model.setRowCount(0);
            try(Connection c=DriverManager.getConnection(DB_URL,USER,PASS)){
                ResultSet rs=c.createStatement().executeQuery("SELECT * FROM teachers");
                while(rs.next())
                    model.addRow(new Object[]{rs.getInt(1),rs.getString(2),rs.getString(3),rs.getDouble(4)});
            }catch(Exception ex){ex.printStackTrace();}
        });

        add.addActionListener(e->{
            try(Connection c=DriverManager.getConnection(DB_URL,USER,PASS)){
                PreparedStatement ps=c.prepareStatement(
                        "INSERT INTO teachers VALUES (?,?,?,?)");
                ps.setInt(1,Integer.parseInt(JOptionPane.showInputDialog("ID")));
                ps.setString(2,JOptionPane.showInputDialog("Name"));
                ps.setString(3,JOptionPane.showInputDialog("Subject"));
                ps.setDouble(4,Double.parseDouble(JOptionPane.showInputDialog("Salary")));
                ps.executeUpdate();
            }catch(Exception ex){ex.printStackTrace();}
        });

        // ✅ UPDATE FORM
        update.addActionListener(e->{
            int r = table.getSelectedRow();
            if(r == -1) return;

            int id = (int) model.getValueAt(r,0);

            JTextField nameField = new JTextField(model.getValueAt(r,1).toString());
            JTextField subjectField = new JTextField(model.getValueAt(r,2).toString());
            JTextField salaryField = new JTextField(model.getValueAt(r,3).toString());

            JPanel form = new JPanel(new GridLayout(3,2));
            form.add(new JLabel("Name:"));
            form.add(nameField);
            form.add(new JLabel("Subject:"));
            form.add(subjectField);
            form.add(new JLabel("Salary:"));
            form.add(salaryField);

            int result = JOptionPane.showConfirmDialog(null, form,
                    "Update Teacher", JOptionPane.OK_CANCEL_OPTION);

            if(result == JOptionPane.OK_OPTION){
                try(Connection c = DriverManager.getConnection(DB_URL,USER,PASS)){
                    PreparedStatement ps = c.prepareStatement(
                            "UPDATE teachers SET name=?, subject=?, salary=? WHERE teacher_id=?");

                    ps.setString(1, nameField.getText());
                    ps.setString(2, subjectField.getText());
                    ps.setDouble(3, Double.parseDouble(salaryField.getText()));
                    ps.setInt(4, id);

                    ps.executeUpdate();
                }catch(Exception ex){ex.printStackTrace();}
            }
        });

        delete.addActionListener(e->{
            int r=table.getSelectedRow(); if(r==-1)return;
            int id=(int)model.getValueAt(r,0);

            try(Connection c=DriverManager.getConnection(DB_URL,USER,PASS)){
                PreparedStatement ps=c.prepareStatement(
                        "DELETE FROM teachers WHERE teacher_id=?");
                ps.setInt(1,id);
                ps.executeUpdate();
            }catch(Exception ex){ex.printStackTrace();}
        });

        panel.add(new JScrollPane(table));
        panel.add(btn,BorderLayout.SOUTH);
        return panel;
    }

    // ================= COURSES =================
    JPanel coursePanel() {
        JPanel panel=new JPanel(new BorderLayout());
        DefaultTableModel model=new DefaultTableModel(
                new String[]{"ID","Course Name","Duration","Fees"},0);
        JTable table=new JTable(model);

        JButton load=new JButton("Load");
        JButton add=new JButton("Add");
        JButton update=new JButton("Update");
        JButton delete=new JButton("Delete");

        JPanel btn=new JPanel();
        btn.add(load);btn.add(add);btn.add(update);btn.add(delete);

        load.addActionListener(e->{
            model.setRowCount(0);
            try(Connection c=DriverManager.getConnection(DB_URL,USER,PASS)){
                ResultSet rs=c.createStatement().executeQuery("SELECT * FROM courses");
                while(rs.next())
                    model.addRow(new Object[]{rs.getInt(1),rs.getString(2),rs.getString(3),rs.getDouble(4)});
            }catch(Exception ex){ex.printStackTrace();}
        });

        add.addActionListener(e->{
            try(Connection c=DriverManager.getConnection(DB_URL,USER,PASS)){
                PreparedStatement ps=c.prepareStatement(
                        "INSERT INTO courses VALUES (?,?,?,?)");
                ps.setInt(1,Integer.parseInt(JOptionPane.showInputDialog("ID")));
                ps.setString(2,JOptionPane.showInputDialog("Course Name"));
                ps.setString(3,JOptionPane.showInputDialog("Duration"));
                ps.setDouble(4,Double.parseDouble(JOptionPane.showInputDialog("Fees")));
                ps.executeUpdate();
            }catch(Exception ex){ex.printStackTrace();}
        });

        // ✅ UPDATE FORM
        update.addActionListener(e->{
            int r = table.getSelectedRow();
            if(r == -1) return;

            int id = (int) model.getValueAt(r,0);

            JTextField nameField = new JTextField(model.getValueAt(r,1).toString());
            JTextField durationField = new JTextField(model.getValueAt(r,2).toString());
            JTextField feesField = new JTextField(model.getValueAt(r,3).toString());

            JPanel form = new JPanel(new GridLayout(3,2));
            form.add(new JLabel("Course Name:"));
            form.add(nameField);
            form.add(new JLabel("Duration:"));
            form.add(durationField);
            form.add(new JLabel("Fees:"));
            form.add(feesField);

            int result = JOptionPane.showConfirmDialog(null, form,
                    "Update Course", JOptionPane.OK_CANCEL_OPTION);

            if(result == JOptionPane.OK_OPTION){
                try(Connection c = DriverManager.getConnection(DB_URL,USER,PASS)){
                    PreparedStatement ps = c.prepareStatement(
                            "UPDATE courses SET course_name=?, duration=?, fees=? WHERE course_id=?");

                    ps.setString(1, nameField.getText());
                    ps.setString(2, durationField.getText());
                    ps.setDouble(3, Double.parseDouble(feesField.getText()));
                    ps.setInt(4, id);

                    ps.executeUpdate();
                }catch(Exception ex){ex.printStackTrace();}
            }
        });

        delete.addActionListener(e->{
            int r=table.getSelectedRow(); if(r==-1)return;
            int id=(int)model.getValueAt(r,0);

            try(Connection c=DriverManager.getConnection(DB_URL,USER,PASS)){
                PreparedStatement ps=c.prepareStatement(
                        "DELETE FROM courses WHERE course_id=?");
                ps.setInt(1,id);
                ps.executeUpdate();
            }catch(Exception ex){ex.printStackTrace();}
        });

        panel.add(new JScrollPane(table));
        panel.add(btn,BorderLayout.SOUTH);
        return panel;
    }

    public static void main(String[] args) {
        new FullCRUDSchoolGUI();
    }
}