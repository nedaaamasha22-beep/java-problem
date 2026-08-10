

import java.util.Scanner;

public class StudentInformationCard {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Full Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Age: ");
        int age = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter University: ");
        String university = sc.nextLine();

        System.out.print("Enter GPA: ");
        double gpa = sc.nextDouble();

        System.out.println("===== Student Card =====");
        System.out.println("Name       : " + name);
        System.out.println("Age        : " + age);
        System.out.println("University : " + university);
        System.out.println("GPA        : " + gpa);
        System.out.println("========================");
    }
}