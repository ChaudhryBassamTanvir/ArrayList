import java.util.ArrayList;

public class ArrayListPractice {
    public static void main(String[] args) {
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


    }
}
