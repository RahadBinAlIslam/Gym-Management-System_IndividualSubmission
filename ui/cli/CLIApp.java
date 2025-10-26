package edu.wsu.ict711.mms.ui.cli;
import edu.wsu.ict711.mms.model.*; import edu.wsu.ict711.mms.repo.MemberRepository; import edu.wsu.ict711.mms.service.MMSService; import edu.wsu.ict711.mms.algorithms.Comparators;
import java.time.*; import java.util.*; import java.util.Scanner;
public class CLIApp {
  private final MMSService service; private final Scanner scanner = new Scanner(System.in);
  public CLIApp(MMSService service){ this.service = service; }
  public void run(){
    System.out.println("=== MMS (Text Mode) ===");
    while(true){
      System.out.println("\nChoose: 1) Add 2) Delete 3) List 4) SearchById 5) RecordPerf 6) RecordFee 7) SortByName 0) Exit");
      String choice = scanner.nextLine().trim();
      try{
        switch(choice){
          case "1": add(); break; case "2": delete(); break; case "3": list(); break;
          case "4": search(); break; case "5": recordPerf(); break; case "6": recordFee(); break;
          case "7": sortByName(); break; case "0": return; default: System.out.println("Unknown option");
        }
      }catch(Exception e){ System.out.println("Error: "+e.getMessage()); }
    }
  }
  private void add(){ System.out.print("ID: "); String id=scanner.nextLine();
    System.out.print("Name: "); String name=scanner.nextLine();
    System.out.print("Email: "); String email=scanner.nextLine();
    System.out.print("Phone: "); String phone=scanner.nextLine();
    System.out.print("Join date (yyyy-mm-dd): "); LocalDate jd = LocalDate.parse(scanner.nextLine());
    System.out.print("Membership (BASIC, PREMIUM, VIP): "); MembershipType mt = MembershipType.valueOf(scanner.nextLine().toUpperCase());
    service.addMember(new Member(id,name,email,phone,jd,mt)); System.out.println("Added.");
  }
  private void delete(){ System.out.print("ID to delete: "); System.out.println(service.deleteMember(scanner.nextLine()) ? "Deleted." : "Not found."); }
  private void list(){ var list = service.allMembers(); list.forEach(System.out::println); System.out.println(list.size()+" total."); }
  private void search(){ System.out.print("ID to search: "); System.out.println(service.binarySearchById(scanner.nextLine()).map(Object::toString).orElse("Not found.")); }
  private void recordPerf(){ System.out.print("Member id: "); String id=scanner.nextLine(); System.out.print("Year-Month (yyyy-mm): "); YearMonth ym=YearMonth.parse(scanner.nextLine()); System.out.print("Achieved? (true/false): "); boolean b=Boolean.parseBoolean(scanner.nextLine()); service.recordPerformance(id,ym,b); System.out.println("Recorded."); }
  private void recordFee(){ System.out.print("Member id: "); String id=scanner.nextLine(); System.out.print("Year-Month (yyyy-mm): "); YearMonth ym=YearMonth.parse(scanner.nextLine()); System.out.print("Amount: "); double a=Double.parseDouble(scanner.nextLine()); service.recordFee(id,ym,a); System.out.println("Recorded."); }
  private void sortByName(){ service.sortMembers(Comparators.BY_NAME).forEach(System.out::println); }
  public static void main(String[] args){ var repo=new MemberRepository(); var svc=new MMSService(repo); new CLIApp(svc).run(); }
}