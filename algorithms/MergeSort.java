package edu.wsu.ict711.mms.algorithms;
import java.util.*; 
public class MergeSort {
  public static <T> List<T> sort(List<T> input, Comparator<T> comp){
    if(input.size()<=1) return new ArrayList<>(input);
    int mid = input.size()/2;
    List<T> left = sort(input.subList(0,mid), comp);
    List<T> right = sort(input.subList(mid,input.size()), comp);
    return merge(left,right,comp);
  }
  private static <T> List<T> merge(List<T> l, List<T> r, Comparator<T> c){
    List<T> out = new ArrayList<>(l.size()+r.size()); int i=0,j=0;
    while(i<l.size() && j<r.size()){ if(c.compare(l.get(i), r.get(j))<=0) out.add(l.get(i++)); else out.add(r.get(j++)); }
    while(i<l.size()) out.add(l.get(i++)); while(j<r.size()) out.add(r.get(j++)); return out;
  }
}