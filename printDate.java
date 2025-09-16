
/**
 * Write a description of class Date here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.Scanner;
public class printDate
{
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        
        System.out.print("Enter day of the week: "); String day = s.nextLine();
        
        System.out.print("Enter date: "); 
        String date = s.nextLine();
        
        boolean passed = false;
        while(!passed){
            if(check(date)){
            passed = true;
        }else{
            System.out.println("Please enter a number");
            date = s.nextLine();
        }
    }
    
        System.out.print("Enter month: "); String month = s.nextLine();
        System.out.print("Enter year: "); String year = s.nextLine();
        
        passed = false;
        while(!passed){
            if(check(date)){
            passed = true;
        }else{
            System.out.println("Please enter a number");
            year = s.nextLine();
        }
    }
        
        printAmerican(day, month, Integer.parseInt(date), Integer.parseInt(year));
        printEuropean(day, month, Integer.parseInt(date), Integer.parseInt(year));
        
    }
    
    static boolean check(String s){
        try{
            Integer.parseInt(s);
          return true;
        }catch(Exception e){
            return false;
        }
    }
    
    static void printAmerican(String day, String month, int date, int year){
        System.out.println(day + ", " + month + " " + date + ", " + year);
    }
    
    static void printEuropean(String day, String month, int date, int year){
        System.out.println(day + " " + month + " " + date + " " + year);
    }
}