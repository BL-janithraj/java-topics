package Core_Java;

import java.util.Arrays;
import java.util.Scanner;

public class ArraysPrograms {
    public static void main(String[] args) {
        // one way
        int arr[] = {2,3,4,5,6};
        // 2nd way
        int [] arr1 = {4,5,6,7};

        int [] arr2 = new int[3];
        arr2[0] = 2;
        arr2[1] = 5;
        arr2[2] = 4;
        System.out.println(Arrays.toString(arr2));
        System.out.println(Arrays.toString(arr));

//        Scanner sc1 = new Scanner(System.in);
//        System.out.println ("enter your array size");
//        int size = sc1.nextInt();
//        int newArray [] = new int [size];
//        for (int i = 0; i < newArray.length; i++ ) {
//            System.out.println("the index values "+ (i +1) + " = " );
//            newArray[i] = sc1.nextInt();
//        }
//        System.out.println("the value are ");
//        for(int i =0; i< newArray.length; i++) {
//
//            System.out.println(newArray[i]);
//        }


        int a1 [] [] = {{1,2,3,4,5}, {6,7,8,9,10}};


        for(int i = 0; i< a1.length; i++) {
            for(int j = 0; j<a1[i].length; j++ ) {
                System.out.print(a1[i][j] + " ");
            }
            System.out.println();
        }


    }
}
