package edu.wsu.ict711.mms.service;
import edu.wsu.ict711.mms.algorithms.*; import edu.wsu.ict711.mms.model.Member; import edu.wsu.ict711.mms.repo.MemberRepository;
import java.time.YearMonth; import java.util.*;
public class MMSService {
  private final MemberRepository repo;
  public MMSService(MemberRepository repo){ this.repo = repo; }
  public void addMember(Member m){ repo.add(m); }
  public boolean deleteMember(String id){ return repo.removeById(id); }
  public Optional<Member> getMember(String id){ return repo.getById(id); }
  public List<Member> allMembers(){ return new ArrayList<>(repo.getAll()); }
  public void recordPerformance(String memberId, YearMonth ym, boolean a){ var m = repo.getById(memberId).orElseThrow(()->new IllegalArgumentException("Member not found")); m.recordPerformance(ym,a); }
  public void recordFee(String memberId, YearMonth ym, double amt){ var m = repo.getById(memberId).orElseThrow(()->new IllegalArgumentException("Member not found")); m.recordFee(ym,amt); }
  public List<Member> sortMembers(Comparator<Member> c){ return MergeSort.sort(repo.getAll(), c); }
  public Optional<Member> binarySearchById(String id){
    List<Member> sorted = sortMembers(Comparators.BY_ID);
    int lo=0, hi=sorted.size()-1;
    while(lo<=hi){ int mid = lo+(hi-lo)/2; int cmp = sorted.get(mid).getId().compareToIgnoreCase(id);
      if(cmp==0) return Optional.of(sorted.get(mid)); if(cmp<0) lo=mid+1; else hi=mid-1; }
    return Optional.empty();
  }
}