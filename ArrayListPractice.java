import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class ArrayListPractice {
    public static void main(String[] args) {

        //Q1
        
        ArrayList<String> city = new ArrayList<>();
city.add("FSD");
city.add("LHR");
city.add("ISB");
city.add("KR");
city.add("GH");

for (int i = 0; i < city.size(); i++) {
    System.out.println(city.get(i));
}

System.out.println("The total number of cities are "+ city.size());

System.out.println();
//Maximum and Minimum Values
ArrayList<Integer> numbers = new ArrayList<>(); 
    Scanner sc = new Scanner(System.in);
    System.out.println("Please add 8 Random numbers");
    for (int i = 0; i < 8; i++) {
       numbers.add(sc.nextInt());

}
System.out.println("The greatest number you enter in list is "+Collections.max(numbers));
System.out.println("The minimum6 number you enter in list is "+Collections.min(numbers));

}

}
