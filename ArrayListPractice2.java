import java.util.ArrayList;
import java.util.Scanner;

public class ArrayListPractice2 {
    public static void main(String[] args) {
                
        ArrayList<String> countryList = new ArrayList<>();
Scanner sc = new Scanner(System.in);
System.out.println("Enter 6 countries name");
for (int i = 0; i < 6; i++) {
countryList.add(sc.next());

    


}
System.out.println("Enter a country name");
String country = sc.next();
boolean found= false;
for (int i = 0; i < countryList.size(); i++) {
if (countryList.get(i).equalsIgnoreCase("Pakistan")) {
    System.out.println("Country already exits ");
   found = true;
    break;
}

    if(countryList.get(i).equalsIgnoreCase(country)){
        countryList.set(i,"Pakistan");
        found=true;
        System.out.println("Country replaced with Pakistan");
        break;
    }


}
if (!found) {
    System.out.println("Country doesn't exits");
}

System.out.println("COuntry list updated "+ countryList);

    }
}
