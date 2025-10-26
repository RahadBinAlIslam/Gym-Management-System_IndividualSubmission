package edu.wsu.ict711.mms.algorithms;
import edu.wsu.ict711.mms.model.Member; import java.util.Comparator;
public class Comparators {
  public static final Comparator<Member> BY_NAME = Comparator.comparing(Member::getName, String.CASE_INSENSITIVE_ORDER);
  public static final Comparator<Member> BY_JOIN_DATE = Comparator.comparing(Member::getJoinDate);
  public static final Comparator<Member> BY_MEMBERSHIP = Comparator.comparing(m -> m.getMembershipType().name());
  public static final Comparator<Member> BY_ID = Comparator.comparing(Member::getId, String.CASE_INSENSITIVE_ORDER);
}