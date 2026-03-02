import java.util.ArrayList;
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

//4.8 Arraylists
//arrayList is a Re-sizabke collection
//you can add or remove items
//ArrayList is MUTABLE from change during run
ArrayList<String> todo = new ArrayList<String>();
//for numbers must use WRAPPER classes instead of Primitives
ArrayList<integer> = new ArrayList<integer>();
ArrayList<doubList> = new ArrayList<Double>();

int numTasks = ToDo.size
System.out.println("Number of items in the To Do list" + numTasks);

//list.add(obj) appends the obj to end of list
//returns a boolean but thats not important

toDo.add("buy food");
toDo.add("Finish reading");
toDo.add("gamble away life savings");

System.out.println("number of items after adding" + toDo.size);
System.out.println(toDo);

toDo.add("israel");
System.out.println(toDo);
String firstItem = toDo.get(0);
System.out.println("Do this first" + firstItem);
String replaceItem = toDo,set("finish HW");
System.out.println(toDo);
System.out.println("We replaced" + replaceItem);

//list.remove removes item from index, shifts everything else back one number
//also returns removed item(called E on quick ref)

String removedItem = toDo.remove(1);
System.out.println(toDo);
System.out.println("we removed the item:" + removedItem);
   }
}
