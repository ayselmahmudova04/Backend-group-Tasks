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
//        System.out.println("Please enter the number: ");
//        int number = new Scanner(System.in).nextInt();
//        int[] numbers = {2, 5, 6, 8, 4, 9};
//        boolean isContain = true;
//        for (int i = 0; i < numbers.length; i++) {
//            if (number == numbers[i]) {
//                System.out.println(i);
//                isContain = false;
//                break;
//            }
//        }
//        if (isContain) {
//            System.out.println("there isn't a number in the array");
//        }

//        //        Task 1 Verilmiş array-i artan (ascending) və azalan (descending) qaydada sırala
//        int[] numbers = {2, 7, 3, 9, 1, 6, 5, 8};
//        int rookie;
//        for (int i = 0; i < numbers.length; i++) {
//            for (int j = i+1; j < numbers.length; j++) {
//                if (numbers[i] > numbers[j]) {
//                    rookie = numbers[i];
//                    numbers[i] = numbers[j];
//                    numbers[j] = rookie;
//
//                }
//            }
//        }
//
//        System.out.println(Arrays.toString(numbers));
//        AZALANDA DA < ISARESI

//        Task 2 İki indeksdəki elementlərin yerini dəyişilməsi(Swap):
//        İstifadəçidən 2 indeks al və həmin indekslərdəki qiymətlərin yerini dəyiş
//        System.out.println("Please enter the 2 number: ");
//        Scanner s = new Scanner(System.in);
//        int number1 = s.nextInt();
//        int number2 = s.nextInt();
//        int[] numbers = {2, 7, 3, 9, 1, 6, 5, 8};
//        int rookie = numbers[number1];
//         numbers[number1] = numbers[number2];
//        numbers[number2] = rookie;
//        System.out.println(Arrays.toString(numbers));

//        Task 3 Array-dən yalnız cüt ədədləri saxla, tək ədədləri sil.
//        int[] numbers = {2, 7, 3, 9, 1, 6, 5, 8};
//        int count = 0;
//        for (int i = 0; i < numbers.length; i++) {
//            if (numbers[i] % 2 == 0) {
//                count++;
//            }
//        }
//        int[] evenNumbers = new int[count];
//        int index = 0;
//        for (int i = 0; i < numbers.length; i++) {
//            if (numbers[i] % 2 == 0) {
//                evenNumbers[index] = numbers[i];
//                index++;
//
//            }
//        }
//        System.out.println(Arrays.toString(evenNumbers));


//TASK 4 İkinci ən böyük element: Tam ədədlərdən ibarət array verilib. Arrayı sıralamadan
// ikinci ən böyük elementi tapın.

//        int[] arr = {10,10,10,10};
//        int max = Integer.MIN_VALUE;
//        int secondMax = Integer.MIN_VALUE;
//        for (int i = 0; i < arr.length; i++) {
//            if (arr[i]>max){
//                secondMax=max;
//                max = arr[i];
//            } else if (arr[i]>secondMax && arr[i]<max) {
//                secondMax =arr[i];
//            }
//        }
//
//        if (secondMax == Integer.MIN_VALUE) {
//            System.out.println("İkinci ən böyük element yoxdur.");
//        } else {
//            System.out.println("İkinci ən böyük element: " + secondMax);
//        }

//        TASK 5 Dublikatları silmək: Sıralanmış arraydan təkrarlanan elementləri
//        silin və yalnız unikal elementlərdən ibarət yeni array qaytarın.
        int[] arr = {4, 6, 9, 9, 10, 10, 10, 15};
        int count = 1;

        for (int i = 0; i < arr.length-1; i++) {
            if (arr[i]!=arr[i+1]){
                count++;
            }
        }
        int [] numbers = new int[count];
        numbers[0]=arr[0];
        int index =1;
        for (int i = 0; i < arr.length-1; i++) {

                if (arr[i] != arr[i+1] ){
                    numbers[index]=arr[i+1];
                    index++;
                }

        }
        System.out.println(Arrays.toString(numbers));

    }
}
