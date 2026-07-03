public class Validation{
public static void validate(String n,String c,String u){
if(n.trim().isEmpty()) throw new IllegalArgumentException("Consumer name required");
if(c.trim().isEmpty()) throw new IllegalArgumentException("Consumer number required");
try{double x = Double.parseDouble(u);if(x < 0)throw new NumberFormatException();}catch(Exception e){throw new IllegalArgumentException("Units must be a non-negative integer");}
}}