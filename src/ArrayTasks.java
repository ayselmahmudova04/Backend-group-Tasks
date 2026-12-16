import java.util.Arrays;
import java.util.Scanner;

public class ArrayTasks {
    public static void main(String[] args) {
//Task 1 10 ölçülü array yarat, elementlərini ekrana çap et.
//        String [] cars = {"tofas", "zapi", "07", "06", "011","cruze", "elantra", "4goz", "ceska", "bmw"};
//        System.out.println(Arrays.toString(cars));
//        for (int i = 0; i < cars.length; i++) {
//            System.out.println(cars[i]);
//        }
//        Task 2  Arrayin bütün elementlərinin cəmini və ədədi ortasını tap.
//        int [] numbers = new int[] {1,2,3,4,5};
//        int total = 0;
//        for (int i = 0; i < numbers.length; i++) {
//            total += numbers[i];
//        }
//        System.out.println(total);
//        System.out.println((double) total/numbers.length);
//        Task 3 Arrayin neçə cüt, neçə tək elementi olduğunu tap.
//        int[] numbers = {2, 5, 6, 8, 4, 9};
//        int count = 0;
//        for (int i = 0; i < numbers.length; i++) {
//            if (numbers[i] % 2 == 0 && numbers[i]!=0){
//                count++;
//            }
//        }
//        System.out.println("number of even numbers: " + count);
//        System.out.println("number of odd numbers " + (numbers.length-count));
//        Task 4 Arrayin ən böyük və ən kiçik elementini tap.
//        int[] numbers = {2, 5, 6, 8, 4, 9};
//        int max = numbers[0];
//        int min = numbers[0];
//        for (int i = 1; i < numbers.length; i++) {
//            if (numbers[i]>max){
//                max = numbers[i];
//            }
//            if (numbers[i]<min){
//                min = numbers[i];
//            }
//
//        System.out.println(max);
//        System.out.println(min);
//Task 5 Arrayin elementlərini sondan əvvələ doğru çap et.
//        int[] numbers = {2, 5, 6, 8, 4, 9};
//        for (int i = numbers.length - 1; i >= 0; i--) {
//            System.out.println(numbers[i]);
//        }

//        Task 6  İstifadəçi bir ədəd daxil edir. Bu ədəd arraydadırsa indeksini, yoxdursa "Tapılmadı" yaz.
        System.out.println("Please enter the number: ");
        int number = new Scanner(System.in).nextInt();
        int[] numbers = {2, 5, 6, 8, 4, 9};
        boolean isContain = true;
        for (int i = 0; i < numbers.length; i++) {
            if (number == numbers[i]) {
                System.out.println(i);
                isContain = false;
                break;
            }
        }
        if (isContain) {
            System.out.println("there isn't a number in the array");
        }
    }
}
