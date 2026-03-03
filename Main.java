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
String stringyNums2 = "90";
int parser2 = Integer.parseInt(stringyNums2);
System.out.println(parser);
System.out.println(parser2);

//4.8 Arraylists
//arrayList is a Re-sizabke collection
//you can add or remove items
//ArrayList is MUTABLE from change during run
ArrayList<String> todo = new ArrayList<String>();
//for numbers must use WRAPPER classes instead of Primitives
ArrayList<Integer>  IntList = new ArrayList<Integer>();
ArrayList<Double> Doublist= new ArrayList<Double>();

int numTasks = ToDo.size();
System.out.println("Number of items in the To Do list" + numTasks);

//list.add(obj) appends the obj to end of list
//returns a boolean but thats not important

toDo.add("buy food");
toDo.add("Finish reading");
toDo.add("go to house");

System.out.println("number of items after adding" + toDo.size);
System.out.println(toDo);

toDo.add("israel");
System.out.println(toDo);
String firstItem = toDo.get(0);
System.out.println("Do this first" + firstItem);
String replaceItem = toDo.set("finish HW");
System.out.println(toDo);
System.out.println("We replaced" + replaceItem);

//list.remove removes item from index, shifts everything else back one number
//also returns removed item(called E on quick ref)

String removedItem = toDo.remove(1);
System.out.println(toDo);
System.out.println("we removed the item:" + removedItem);
// 4.9 traversals

ArrayList<Integer> scores = new ArrayList<Integer>();
scores.add(22);
scores.add(45);
scores.add(78);
System.out.println(scores);

for( Integer currentScores: scores    ){
   System.out.println("test scores" + currentScore);
   double sum = 0;

}
for(Integer score: scores){
   sum = sum + score; // OR sum<= score
   System.out.println("test avg" + sum);

   for(int i = 0; i   <= scores.size; i++){
      //get item at current index
      int currentItem = scores.get(i);
      int curveScore = currentItem +100;
      scores.set(i, curveScore); //replace item
      System.out.println(scores);



   }
   ArrayList<String> groceries = new ArrayList<String>;
groceries.add("banana");
groceries.add("apples");
groceries.add("pizza");
groceries.add("cheese");
boolean.found = false;
int index = 0;
while(index < groceries.sizes()){
   if("cheese".equals(groceries.get(index))){
      groceries.removeindex;
      found = true;
   }
   else{
      +;
   }
}
}
      }
}
