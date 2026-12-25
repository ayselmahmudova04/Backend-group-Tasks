import notification.EmailNotification;
import notification.SmsNotification;
import shape.Circle;
import shape.Rectangle;
import shape.Shape;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
//TASK 1
//        for (int i = 1; i <= 20; i++) {
//            System.out.println(i);
//        }
//TASK 2
//        int a = 0;
//        for (int i = 2; i <= 100; i += 2) {
//            a += i;
//        }
//        System.out.println(a);
//
//        for (int i = 1; i <= 100; i++) {
//            if (i % 2 == 0) {
//                a += i;
//            }
//        }
//        System.out.println(a);
//        TASK 3
//        int b = 1;
//        for (int i = 1; i <= 20; i+=2) {
//                b *= i;
//
//        }
//        System.out.println(b);
//        TASK 4
//        for (int i = 10; i>=1 ; i--) {
//            System.out.println(i);
//        }
//        TASK 5
//        int c = 0;
//        for (int i = 1; i <=100 ; i++) {
//            c+=(i*i);
//        }
//        System.out.println(c);
//        TASK 6
//        System.out.println("Please enter the number: ");
//        int d = new Scanner(System.in).nextInt();
//        int a = 1;
//        for (int i = 1; i <= d; i++) {
//            a *= i;
//        }
//        System.out.println(a);
//        TASK 7
//        System.out.println("Please enter the number: ");
//        int number =  new Scanner(System.in).nextInt();
//        int n = number;
//        int reverseNumber = 0;
//        while (number > 0){
//            int remainder = number % 10;
//            reverseNumber = reverseNumber * 10 + remainder;
//            number = number / 10;
//        }
//        if (reverseNumber == n){
//            System.out.println("This number is palindrome");
//        }else {
//            System.out.println("This number isn't palindrome");
//        }
//     TASK 8
//        System.out.println("Please enter the number: ");
//        int number = new Scanner(System.in).nextInt();
//        boolean isPrime = true;
//        for (int i = 2; i * i <= number; i++) {
//            if (number % i == 0 && number != 2) {
//                isPrime = false;
//                break;
//            }
//        }
//        if (isPrime && number>1) {
//            System.out.println("YES");
//
//        } else {
//            System.out.println("NO");
//
//        }
//        TASK 9
//        int a = 0;
//        for (int i = 1; i <= 1000; i++) {
//            int b = i;
//            while (b>0) {
//                int remainder = b%10;
//                if (remainder == 7 ){
//                    a++;
//                }
//                 b = b/10;
//            }
//        }
//        System.out.println(a);
//        TASK 10
//        System.out.println("Please enter the number: ");
//        int number = new Scanner(System.in).nextInt();
//        int max = number % 10;
//        int min = number % 10;
//        while (number>0){
//            int remainder = number % 10;
//            number = number /10;
//            if (max<remainder){
//                max = remainder;
//            }
//            if (min > remainder){
//                min = remainder;
//            }
//
//        }
//
//        System.out.println("The Biggest: " + max + ", The Smallest: " + min);


//Announcement announcement = new Announcement("Baku","BMW", "M3", 2023,"Black",
//        42800, "3.0L", false, "Automatic", "5",
//        "Damaged", "America");
//Announcement announcement1 = new Announcement("Ganja","Mercedes","C300",2018,"Burgundy",
//        138423, "2.0L", true, "Automatic", "5",
//        "Damaged", "America");
//
//        System.out.println(announcement);
//        System.out.println(announcement1);


//        Vehicle vehicle = new Vehicle(
//                "Mercedes", "Actros", "2020",
//                50000, "Baku", "100000 km"
//        );
//
//        Truck truck = new Truck(
//                "Volvo", "FH16", "2022",
//                120000, "Baku", "50000 km",
//                "40 ton", "6"
//        );
//
//        Motorcycle motorcycle = new Motorcycle(
//                "Yamaha", "R1", "2023",
//                25000, "Baku", "10000 km",
//                "1000 cc", "Yes"
//        );
//
//        Car car = new Car(
//                "BMW", "M5", "2024",
//                150000, "Baku", "5000 km",
//                "4", "Petrol", "Automatic"
//        );
//        ElectricCar electricCar = new ElectricCar(
//                "Tesla", "Model S", "2024",
//                90000, "Baku", "20000 km",
//                "4", "Electric", "Automatic",
//                "100 kWh", "600 km"
//        );
//
//        Vehicle[] vehicles = {vehicle, car, truck, motorcycle, electricCar};

//        for (int i = 1; i < vehicles.length; i++) {
//            System.out.println(vehicles[i].showInfo());
//        }

//        for (Vehicle i : vehicles){
//            System.out.println(i.showInfo());
//        }
//        SmsNotification sms = new SmsNotification(
//                "Zakir",
//                "Hello"
//        );
//        sms.send();
//
//        EmailNotification email = new EmailNotification(
//                "Murad Necefov",
//                "Bye bye"
//        );
//        sms.send();
//        email.send();

        Shape circle = new Circle(5);
        Shape rectangle = new Rectangle(10, 20);

        rectangle.showInfo();
        circle.showInfo();

    }
}