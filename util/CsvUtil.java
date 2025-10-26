package edu.wsu.ict711.mms.util;
import java.io.*; import java.nio.charset.StandardCharsets; import java.nio.file.*; import java.util.*;
public class CsvUtil {
  public static List<Map<String,String>> readAll(Path path) throws IOException {
    List<Map<String,String>> out = new ArrayList<>();
    try(BufferedReader br = Files.newBufferedReader(path, StandardCharsets.UTF_8)){
      String header = br.readLine(); if(header==null) return out;
      String[] cols = header.split(",");
      for(String line; (line = br.readLine())!=null; ){
        String[] parts = line.split(",");
        Map<String,String> row = new LinkedHashMap<>();
        for(int i=0;i<cols.length && i<parts.length;i++){ row.put(cols[i], parts[i]); }
        out.add(row);
      }
    }
    return out;
  }
  public static void writeAll(Path path, List<Map<String,String>> rows, List<String> headers) throws IOException {
    try(BufferedWriter bw = Files.newBufferedWriter(path, StandardCharsets.UTF_8)){
      bw.write(String.join(",", headers)); bw.newLine();
      for(Map<String,String> r: rows){
        List<String> vals = new ArrayList<>();
        for(String h: headers){ vals.add(r.getOrDefault(h,"").replace(","," ")); }
        bw.write(String.join(",", vals)); bw.newLine();
      }
    }
  }
}