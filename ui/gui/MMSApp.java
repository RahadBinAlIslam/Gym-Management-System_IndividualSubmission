package edu.wsu.ict711.mms.ui.gui;
import edu.wsu.ict711.mms.model.*; import edu.wsu.ict711.mms.repo.MemberRepository; import edu.wsu.ict711.mms.service.MMSService; import edu.wsu.ict711.mms.algorithms.Comparators;
import javax.swing.*; import javax.swing.table.*; import java.awt.*; import java.time.*; import java.util.*;
public class MMSApp extends JFrame {
  private final MMSService service;
  private final DefaultTableModel tableModel = new DefaultTableModel(new Object[]{"ID","Name","Email","Phone","Join Date","Type"},0);
  public MMSApp(MMSService service){ super("Member Management System (GUI)"); this.service=service; setDefaultCloseOperation(EXIT_ON_CLOSE); setSize(900,600); setLocationRelativeTo(null); initUI(); }
  private void initUI(){
    JTable table = new JTable(tableModel); JScrollPane scroll = new JScrollPane(table);
    JPanel form = new JPanel(new GridLayout(0,2,8,8));
    JTextField id=new JTextField(), name=new JTextField(), email=new JTextField(), phone=new JTextField(), joinDate=new JTextField("2025-01-01");
    JComboBox<MembershipType> type = new JComboBox<>(MembershipType.values());
    form.add(new JLabel("ID")); form.add(id); form.add(new JLabel("Name")); form.add(name); form.add(new JLabel("Email")); form.add(email);
    form.add(new JLabel("Phone")); form.add(phone); form.add(new JLabel("Join Date (yyyy-mm-dd)")); form.add(joinDate); form.add(new JLabel("Membership Type")); form.add(type);
    JButton addBtn=new JButton("Add"), delBtn=new JButton("Delete"), listBtn=new JButton("Refresh"), sortNameBtn=new JButton("Sort by Name"), searchBtn=new JButton("Search by ID");
    JPanel actions = new JPanel(); actions.add(addBtn); actions.add(delBtn); actions.add(listBtn); actions.add(sortNameBtn); actions.add(searchBtn);
    addBtn.addActionListener(e->{ try{ Member m=new Member(id.getText().trim(), name.getText().trim(), email.getText().trim(), phone.getText().trim(), LocalDate.parse(joinDate.getText().trim()), (MembershipType)type.getSelectedItem()); service.addMember(m); JOptionPane.showMessageDialog(this,"Member added."); refreshTable(); }catch(Exception ex){ JOptionPane.showMessageDialog(this,"Error: "+ex.getMessage(),"Error",JOptionPane.ERROR_MESSAGE);} });
    delBtn.addActionListener(e->{ String target=JOptionPane.showInputDialog(this,"ID to delete?"); if(target!=null && !target.isBlank()){ boolean ok=service.deleteMember(target.trim()); JOptionPane.showMessageDialog(this, ok?"Deleted.":"Not found."); refreshTable(); }});
    listBtn.addActionListener(e->refreshTable());
    sortNameBtn.addActionListener(e->{ var sorted=service.sortMembers(Comparators.BY_NAME); fillTable(sorted); });
    searchBtn.addActionListener(e->{ String target=JOptionPane.showInputDialog(this,"ID to search?"); if(target!=null && !target.isBlank()){ var m=service.binarySearchById(target.trim()); JOptionPane.showMessageDialog(this, m.isPresent()? m.get().toString() : "Not found."); }});
    setLayout(new BorderLayout(8,8)); JPanel top=new JPanel(new BorderLayout()); top.add(form,BorderLayout.CENTER); top.add(actions,BorderLayout.SOUTH); add(top,BorderLayout.NORTH); add(scroll,BorderLayout.CENTER);
    refreshTable();
  }
  private void refreshTable(){ fillTable(service.allMembers()); }
  private void fillTable(java.util.List<Member> list){ tableModel.setRowCount(0); for(Member m: list){ tableModel.addRow(new Object[]{m.getId(),m.getName(),m.getEmail(),m.getPhone(),m.getJoinDate(),m.getMembershipType()}); } }
  public static void main(String[] args){ SwingUtilities.invokeLater(()->{ var repo=new MemberRepository(); var service=new MMSService(repo); new MMSApp(service).setVisible(true); }); }
}