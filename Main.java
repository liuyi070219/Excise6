package Exercise6;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        UserRegistration userReg = new UserRegistration();
        userReg.registration();
        System.out.println(userReg.toString());
    }
}