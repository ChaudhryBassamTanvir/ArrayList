import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
class ArrayLists{
public static void main(String[] args) {
    //add,get, modify,delete and remove, Iterate/operation
    // Integer | Float | String | Boolean arraylist use objects
    
    ArrayList<Integer> list = new ArrayList<>();
    ArrayList<String> list1 = new ArrayList<>();
    //add elements
    list.add(1);    
    list.add(2);    
    list.add(3);
    
    System.out.println("The add number "+ list);

//get
System.out.println(list.get(0));;
System.out.println(list.get(2));;



//add in between 
list.add(1,5);
System.out.println(list);

//set element replace, element at index 
list.set(0, 9);
System.out.println(list);


//delete element
list.remove(3);
System.out.println(list);


//count , size of arraylist
System.out.println(list.size());



//loops
for (int i = 0; i < list.size(); i++) {
    System.out.println(list.get(i));
}


//sorting
Collections.sort(list);
System.out.println(list);
}
}