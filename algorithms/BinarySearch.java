package edu.wsu.ict711.mms.algorithms;
import java.util.*;
public class BinarySearch {
  public static <T> int search(List<T> sorted, T key, Comparator<T> comp){
    int lo=0, hi=sorted.size()-1;
    while(lo<=hi){ int mid = lo+(hi-lo)/2; int cmp = comp.compare(sorted.get(mid), key);
      if(cmp==0) return mid; if(cmp<0) lo=mid+1; else hi=mid-1; }
    return -1;
  }
}