package HACKATHON;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;
class InvalidExpenseException extends Exception{
  public InvalidExpenseException(String msg) {
    super(msg);
  }
}
class Expense{
  protected String category;
  protected double amount;
  protected String date;
  public Expense(String category,double amount,String date) {
    this.category=category;
    this.amount=amount;
    this.date=date;
  }
  public String toString() {
    return "Date: "+date+" | Category: "+category+" | Amount: "+amount;
  }
}
class ExpenseTracker{
  Expense expenses[]=new Expense [100];
  int count=0;
  public void addExpense(String category,double amount,String date) throws InvalidExpenseException {
    if(category==null) 
      throw new InvalidExpenseException("Please provide category");
    if(amount<=0)
      throw new InvalidExpenseException("Amount should be greater than zero");
    if(date.length()!=10)
      throw new InvalidExpenseException("Date should be in dd-mm-yyyy format");
    if(count<expenses.length) {
      expenses[count]=new Expense(category,amount,date);
      count++;
    }
    else
      throw new InvalidExpenseException("Storage full!");
  }
  public void showExpenses() {
        System.out.println("\n--- All Expenses ---");
        for (int i=0;i<count;i++) {
            System.out.println(expenses[i]);
        }
    }
   public double dailyExpense(String date) {
       double sum=0;
       for (int i=0;i<count;i++) {
           if (expenses[i].date.equals(date)) {
               sum+=expenses[i].amount;
           }
       }
         return sum;
   }
   public double categoryTotal(String category) {
         double sum=0;
         for (int i=0;i<count;i++) {
             if (expenses[i].category.equalsIgnoreCase(category)) {
                 sum+=expenses[i].amount;
             }
         }
          return sum;
   }
   public double monthlySummary(String month, String year) {
          double sum=0;
          for (int i=0;i<count;i++) {
              String d=expenses[i].date;
              String m=d.substring(3, 5);
              String y=d.substring(6, 10);
              if (m.equals(month) && y.equals(year)) {
                  sum+=expenses[i].amount;
              }
          }
          return sum;
      }
   public void fileWriter(String filename) {
          try {
              FileWriter fw=new FileWriter(filename);
              for(int i=0;i<count;i++) {
                  fw.append(expenses[i].category + "," +
                             expenses[i].amount + "," +
                             expenses[i].date+"\n");
              }
              fw.close();
              System.out.println("Expenses saved successfully.");
          } 
          catch (IOException e) {
              System.out.println("Error saving file: " +e.getMessage());
          }
   }
   public void fileReader(String filename) {
          try {
            FileReader file=new FileReader(filename);
              Scanner sc=new Scanner(file);
              count=0;
              while (sc.hasNextLine()) {
                  String line=sc.nextLine();
                  String[] parts=line.split(",");
                  if (parts.length==3) {
                      String category=parts[0];
                      double amount=Double.parseDouble(parts[1]);
                      String date=parts[2];
                      addExpense(category, amount, date);
                  }
              }
              sc.close();
              System.out.println("Expenses loaded successfully.");
          } 
          catch (FileNotFoundException f) {
              System.out.println(f.getMessage());
          }
          catch (InvalidExpenseException e) {
              System.out.println("Invalid data in file: "+e.getMessage());
          }
          catch (Exception e) {
         System.out.println("Error loading file: "+e.getMessage());
       }
    }
}
public class DailyExpense{
  public static void main(String[]args) {
	  Scanner sc=new Scanner(System.in);
	    ExpenseTracker et=new ExpenseTracker();
	    int ch;
	    System.out.println("Choices are:\n1.Add Expense");
	        System.out.println("2.View All Expenses");
	        System.out.println("3.Daily Total");
	        System.out.println("4.Category-wise Total");
	        System.out.println("5.Monthly Summary");
	        System.out.println("6.Save to File");
	        System.out.println("7.Load from File");
	        System.out.println("8.Exit");
	    do {
	      System.out.println("Enter choice:");
	            ch=sc.nextInt();
	       switch(ch) {
	       case 1:
	                try {
	                System.out.println("Enter the category name:");
	                String category=sc.next();
	                System.out.println("Enter the amount:");
	                double amount=sc.nextDouble();
	                System.out.println("Enter the date(dd-mm-yyyy):");
	                String date=sc.next();
	                et.addExpense(category,amount,date);
	                }
	                catch(InvalidExpenseException e) {
	                  System.out.println(e.getMessage());
	                }
	              break;
	       case 2:
	                et.showExpenses();
	                break;
	       case 3:
	                System.out.println("Enter the date(dd-mm-yyyy):");
	                System.out.println("Daily total: "+et.dailyExpense(sc.next()));
	                break;
	       case 4:
	                System.out.println("Enter the category name:");
	            System.out.println("Category total: "+et.categoryTotal(sc.next()));
	            break;
	       case 5:
	                System.out.println("Enter the month(mm) and year(yyyy):");
	            System.out.println("Monthly total: "+et.monthlySummary(sc.next(),sc.next()));
	            break;
	       case 6:
	                et.fileWriter("Expense.txt");
	                break;
	       case 7:
	                et.fileReader("Expense.txt");
	            break;
	       case 8:
	                System.out.println("End of the program");
	                break;
	         default:
	              System.out.println("Invalid input.Please enter again");
	        }
	      }while(ch!=8);
	  }
	}