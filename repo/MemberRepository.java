package edu.wsu.ict711.mms.repo;
import edu.wsu.ict711.mms.model.*; import edu.wsu.ict711.mms.util.CsvUtil;
import java.io.*; import java.nio.file.*; import java.time.*; import java.util.*;
public class MemberRepository {
  private final List<Member> members = new ArrayList<>();
  public List<Member> getAll(){ return Collections.unmodifiableList(members); }
  public Optional<Member> getById(String id){ return members.stream().filter(m->m.getId().equalsIgnoreCase(id)).findFirst(); }
  public void add(Member m){ if(getById(m.getId()).isPresent()) throw new IllegalArgumentException("Duplicate member id: "+m.getId()); members.add(m); }
  public boolean removeById(String id){ return members.removeIf(m->m.getId().equalsIgnoreCase(id)); }
  public List<Member> findByNameContains(String s){ String n=s.toLowerCase(); List<Member> out=new ArrayList<>(); for(Member m: members){ if(m.getName().toLowerCase().contains(n)) out.add(m);} return out; }
  public void loadFromCsv(Path p) throws IOException { members.clear(); if(!Files.exists(p)) return; var rows = CsvUtil.readAll(p);
    for(var row: rows){ String id=row.get("id"), name=row.get("name"), email=row.get("email"), phone=row.get("phone");
      LocalDate jd = LocalDate.parse(row.get("joinDate")); MembershipType mt = MembershipType.valueOf(row.get("membershipType"));
      members.add(new Member(id,name,email,phone,jd,mt)); } }
  public void saveToCsv(Path p) throws IOException { List<Map<String,String>> rows=new ArrayList<>();
    for(Member m: members){ Map<String,String> map=new LinkedHashMap<>(); map.put("id",m.getId()); map.put("name",m.getName()); map.put("email",m.getEmail());
      map.put("phone",m.getPhone()); map.put("joinDate",m.getJoinDate().toString()); map.put("membershipType",m.getMembershipType().name()); rows.add(map); }
    CsvUtil.writeAll(p, rows, Arrays.asList("id","name","email","phone","joinDate","membershipType")); }
}