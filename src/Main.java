//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
//import Java linkedlist class

import java.util.Collections;
import java.util.LinkedList;
public class Main {
    public static void main(String[] args) {

LinkedList<String> myCars = new LinkedList<>(); //created a new linkedlist for my cars
        //my 3 fav cars in order
myCars.add("BMW"); //1
myCars.add("AUDI"); //2
myCars.add("VOLVO"); //3

//add my 3 not fav car at the end
        myCars.addLast("Honda"); //4
        myCars.addLast("TOYOTA"); //5
        myCars.addLast("FORD"); //6

        //print
        System.out.println(myCars);

        // remove the first element

        myCars.removeFirst();

        //check the new first element
        System.out.println(myCars.getFirst());

        //remove last element
        myCars.removeLast();

        //check the new last element
        System.out.println(myCars.getLast());

        //Sort in alphabetical order

        Collections.sort(myCars);

        //print out sorted list
        System.out.println(myCars);

        //Sort in reverse order
        Collections.sort(myCars,Collections.reverseOrder());

        //print new ordered list
        System.out.println(myCars);
    }

}