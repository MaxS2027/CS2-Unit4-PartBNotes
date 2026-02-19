public class Main {

   public static void main(String []args) {
      // in older versions of Java (still OK on the AP exam)
Integer i = new Integer(2); // create an object with 2 in it
Double d = new Double(3.5); // create an object with 3.5 in it

// in newer versions of Java (9+)
Integer fancierInt = 2;
System.out.println(fancierInt);
int regularInt = fancierInt;

System.out.println(Integer.MIN_VALUE);
System.out.println(Integer.MAX_VALUE);
String stringyNums = "9.0";
double parser = Double.parseDouble(stringyNums);
int parser2 = Integer.parseInt(stringyNums2);
System.out.println(parser);
System.out.println(parser2);


   }
}
