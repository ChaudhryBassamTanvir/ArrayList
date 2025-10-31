import java.util.ArrayList;

public class ArrayListPractice3 {
    public static void main(String[] args) {
        ArrayList<String> fruits= new ArrayList<>();
        ArrayList<String> vegetable= new ArrayList<>();
        ArrayList<String> groceries= new ArrayList<>();
  fruits.add("banana");
  fruits.add("mango");
  fruits.add("apple");


  vegetable.add("carrot");
  vegetable.add("tomato");
  vegetable.add("potato");
  
for (int i = 0; i < fruits.size(); i++) {
    groceries.add(fruits.get(i));
}
for (int i = 0; i < vegetable.size(); i++) {
    groceries.add(vegetable.get(i));


}



System.out.println(groceries);

  
    }
}
