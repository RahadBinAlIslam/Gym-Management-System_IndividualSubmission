package edu.wsu.ict711.mms.model;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
public class Member {
    private String id, name, email, phone;
    private LocalDate joinDate;
    private MembershipType membershipType;
    private Map<YearMonth, Boolean> performance = new HashMap<>();
    private Map<YearMonth, Double> fees = new HashMap<>();
    public Member(String id, String name, String email, String phone, LocalDate joinDate, MembershipType membershipType) {
        this.id=id; this.name=name; this.email=email; this.phone=phone; this.joinDate=joinDate; this.membershipType=membershipType;
    }
    public String getId(){return id;} public String getName(){return name;} public void setName(String n){name=n;}
    public String getEmail(){return email;} public void setEmail(String e){email=e;} public String getPhone(){return phone;}
    public void setPhone(String p){phone=p;} public LocalDate getJoinDate(){return joinDate;} public void setJoinDate(LocalDate d){joinDate=d;}
    public MembershipType getMembershipType(){return membershipType;} public void setMembershipType(MembershipType t){membershipType=t;}
    public Map<YearMonth, Boolean> getPerformance(){return performance;} public Map<YearMonth, Double> getFees(){return fees;}
    public void recordPerformance(YearMonth ym, boolean a){performance.put(ym,a);} public void recordFee(YearMonth ym,double amt){fees.put(ym,amt);}
    public boolean getPerformanceOrDefault(YearMonth ym){return performance.getOrDefault(ym,false);}
    public Double getFeeOrDefault(YearMonth ym){return fees.getOrDefault(ym,0.0);}
    @Override public boolean equals(Object o){ if(this==o) return true; if(!(o instanceof Member)) return false; Member m=(Member)o; return Objects.equals(id,m.id); }
    @Override public int hashCode(){return Objects.hash(id);}
    @Override public String toString(){return String.format("Member{id='%s', name='%s', email='%s', phone='%s', joinDate=%s, type=%s}",id,name,email,phone,joinDate,membershipType);}
}