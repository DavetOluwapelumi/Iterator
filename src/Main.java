import java.util.*;

public class Main {
    static void main() {
        ArrayList<String> myArr1 = new ArrayList<>();
        myArr1.add("David");
        myArr1.add("Oluwapelumi");
        myArr1.add("Dominion");
        myArr1.add("Excel");

        Iterator<String> iterator = myArr1.iterator();
        while (iterator.hasNext()){
            System.out.println(iterator.next());
        }

    }
}