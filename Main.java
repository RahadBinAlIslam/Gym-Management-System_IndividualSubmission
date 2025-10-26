package edu.wsu.ict711.mms;
import edu.wsu.ict711.mms.repo.MemberRepository; import edu.wsu.ict711.mms.service.MMSService; import edu.wsu.ict711.mms.ui.cli.CLIApp; import edu.wsu.ict711.mms.ui.gui.MMSApp;
import javax.swing.*;
public class Main {
  public static void main(String[] args){
    MemberRepository repo = new MemberRepository(); MMSService service = new MMSService(repo);
    String[] options = {"GUI","Text"};
    int choice = JOptionPane.showOptionDialog(null,"Choose interface mode","MMS",JOptionPane.DEFAULT_OPTION,JOptionPane.QUESTION_MESSAGE,null,options,options[0]);
    if(choice==1){ new CLIApp(service).run(); } else { SwingUtilities.invokeLater(()-> new MMSApp(service).setVisible(true)); }
  }
}