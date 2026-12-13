package CollectionFramework;

import java.awt.*;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

public class list {
    public static void main(String[] args){
        // list or collection -> interface

        //ArrayList -> concrete class
      ArrayList<Integer> arr =  new ArrayList<>();
//      Collection<Integer>  collection = new ArrayList<>();

// add
        arr.add(10);
        arr.add(20);
        arr.add(30);

        System.out.println(arr);

        arr.remove(0);
        System.out.println(arr);


        //addall

        ArrayList<Integer> arr1 = new ArrayList<>();
        arr1.add(100);
        arr1.add(101);
        System.out.println(arr1);
        arr.addAll(arr1);
        System.out.println(arr);
        // iterator for traveling any collection framework
        Iterator<Integer> iterator = arr.iterator();
        while (iterator.hasNext()){
            System.out.println("element: " +iterator.next());
        }

        ArrayList<Integer> marks = new ArrayList<>();
        marks.ensureCapacity(100);

      System.out.println(marks.isEmpty());
    }
}
// hasNext()  -->
// toArray
// contain is boolean
// clone --> salo copy
// indexOf
