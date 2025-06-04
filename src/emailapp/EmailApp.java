package emailapp;

import java.util.Scanner;

public class EmailApp {

    public static void main(String[] args) {
        System.out.print("Enter your firstname: ");
        Scanner in = new Scanner(System.in);
        String name = in.nextLine();
        System.out.print("Enter your lastname: ");
        String surname = in.nextLine();
       Email myEmail = new Email(name, surname);
        System.out.println(myEmail.showInfo());
    }
}
