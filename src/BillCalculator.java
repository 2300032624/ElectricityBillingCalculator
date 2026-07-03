public class BillCalculator{
	public static Bill calculate(double units,int kw){
Bill b=new Bill(); double e=0; StringBuilder sb=new StringBuilder(); double r=units;
double u=Math.min(r,100); e+=u*2.5; if(u>0)sb.append("First "+u+" x 2.5 = "+(u*2.5)+"\n"); r-=u;
u=Math.min(Math.max(r,0),200); e+=u*4; if(u>0)sb.append("Next "+u+" x 4 = "+(u*4)+"\n"); r-=u;
u=Math.min(Math.max(r,0),200); e+=u*6; if(u>0)sb.append("Next "+u+" x 6 = "+(u*6)+"\n"); r-=u;
if(r>0){e+=r*8; sb.append("Above500 "+r+" x 8 = "+(r*8)+"\n");}
double f=Constants.FIXED[kw-1], fs=e*Constants.SURCHARGE, t=Math.round((e+f+fs)*100.0)/100.0;
b.setEnergy(e);b.setFixed(f);b.setFuel(fs);b.setTotal(t);b.setBreakdown(sb.toString()); return b;
}}