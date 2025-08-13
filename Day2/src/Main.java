import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {        //psvm shortcut     //in the beningging
        ArrayList<Integer> list = new ArrayList<>();
        list.add(13);
        list.add(21);
        list.add(3);
        list.add(11);
        list.add(22);

        // Use of Collections
        System.out.println("ARRAYLIST");
        //Collections.sort(list);

        // ASC
        list.sort(null);  // null, I thnk it goes to default ASC
        list.sort(Comparator.naturalOrder()); //list.sort(); Parameter expect Comparator object
        // DESC
        list.sort(Collections.reverseOrder());  // Collections.reverseOrder() return Comparator Object

        for (int item: list) {
            System.out.println(item);

        }

        // Use of Streams
        System.out.println("STREAM");
        list.stream().sorted().forEach(System.out::println);       // stream.sorted() also optionally expects Comparator

        // Use of Arrays
        System.out.println("ARRAY");
        int[] listArr = {13,21,3,11,22};

        Arrays.sort(listArr);

        // Manual Sort - (Bubble Sort, Selection Sort, Insertion Sort, etc)
//        for (int i = 0; i < listArr.length; i++) {
//            for (int j = i+1; j < listArr.length; j++) {
//                if (listArr[i] > listArr[j]) {
//                    int temp = listArr[i];
//                    listArr[i] = listArr[j];
//                    listArr[j] = temp;
//                }
//            }
//        }

        // Bubble Sort
        for (int i = 0; i < listArr.length; i++) {
            for (int j = 0; j < listArr.length - i - 1; j++) {
                if (listArr[j] > listArr[j + 1]) {
                    int temp = listArr[i];
                    listArr[i] = listArr[j + 1];
                    listArr[j + 1] = temp;
                }

            }
        }

        for (int item: listArr) {
            System.out.println(item);
        }



    }
}
// package - to store related classes
// 1. Built-in - like java.util 2. User Defined - your own implementation
// Access Modifiers - controls who or where to access a class, method, properties
// public(anywhere), private(same class), protected(w/i same package or through inheritance for different package), default(w/i same package only)
// main method - entry point of execution
// if static use non-static, need to create object of the non-static even within the same class,
// if static use static, no need to create an object