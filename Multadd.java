
/**
 * Write a description of class Multadd here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Multadd
{
    public static void main(String[] args){
        System.out.println(multadd(1.0, 2.0, 3.0));
        
        double a = Math.sin(Math.PI/4);
        double b = Math.cos(Math.PI/4);
        
        System.out.println(multadd(b, 0.5, a));
        //log10 + log20 = log10 + log(10*2) = log10 + log10 + log2 = log10 * 2 + log2

        double c = Math.log(10) / Math.log(10);
        double d = Math.log(2) / Math.log(10);
        
        System.out.println(multadd(c, 2, d));
        System.out.println(expSum(2.0));
        
    }
    
    static double multadd(double a, double b, double c){
        return a*b+c;
    }
    
    static double expSum(double x){
        double a = x;
        double b = Math.exp(x * -1);
        double c = Math.sqrt(1-b);
        return multadd(a,b,c);
    }
}
