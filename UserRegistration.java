package Exercise6;

import java.util.Scanner;

public class UserRegistration {
//    常量
    private static final double VIP_DISCOUNT_UNDER_18_BIRTHDAY = 25.0;
    private static final double VIP_DISCOUNT_UNDER_18 = 20.0;
    private static final double VIP_BASE_FEE = 100.0;
//    变量
    private String fullName;
    private String emailAddress;
    private String dateOfBirth;
    private String cardNumber;
    private String cardProvider;
    private String cardExpiryDate;
    private String cvv;
    private double feeToCharge;
    private String userType;
    private boolean emailValid;
    private boolean minorAndBirthday;
    private boolean minor;
    private boolean ageValid;
    private boolean cardNumberValid;
    private boolean cardStillValid;
    private boolean validCVV;
    public void registration(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter full name：");
        fullName = scanner.nextLine();
        System.out.println("Enter email：");
        emailAddress = scanner.nextLine();
        System.out.println("Enter date of birth:");
        dateOfBirth = scanner.nextLine();
        System.out.println("Enter card number:");
        cardNumber = scanner.nextLine();
        System.out.println("Enter card expiry:");
        cardExpiryDate = scanner.nextLine();
        System.out.println("Enter CVV");
        cvv = scanner.nextLine();
        System.out.println("Enter wser type:");
        userType = scanner.nextLine();
        analyseEmail();
        analyseAge();
        analyseCardNumber();
        analyseCardExpiryDate();
        analyseCVV();

        // 最终检查并输出结果
        finalCheckpoint();
    }
    private void analyseEmail() {
        emailValid = emailAddress.contains("@")
                && emailAddress.contains(".")
                && emailAddress.indexOf("@") > 0
                && emailAddress.indexOf("@") < emailAddress.length() - 1;
    }
    private void analyseAge() {
        ageValid = true;       // 假设年龄输入合法
        minor = false;         // 假设不是未成年人
        minorAndBirthday = false; // 假设不是未成年且生日
    }
    private void analyseCardNumber() {
        int len = cardNumber.length();
        cardNumberValid = false;
        if (len == 13 || len == 16) {
            cardProvider = "VISA";
            cardNumberValid = true;
        } else if (len == 15) {
            cardProvider = "Amex";
            cardNumberValid = true;
        }
    }
    private void analyseCardExpiryDate() {
        cardStillValid = true; // 简化：默认卡片未过期
    }

    //  CVV验证：Amex是4位，其他是3位（增加空指针保护）
    private void analyseCVV() {
        if (cardProvider == null) {
            validCVV = false;
            return;
        }
        if (cardProvider.equals("Amex")) {
            validCVV = cvv.length() == 4;
        } else {
            validCVV = cvv.length() == 3;
        }
    }
    private void finalCheckpoint() {
        if (emailValid && ageValid && cardNumberValid && cardStillValid && validCVV) {
            chargeFees();
            System.out.println("\n=== Registration SUCCESS ===");
        } else {
            System.out.println("\n=== Registration FAILED ===");
        }
    }
    private void chargeFees() {
        if (userType.equalsIgnoreCase("VIP")) {
            feeToCharge = VIP_BASE_FEE;
        } else {
            feeToCharge = 0.0;
        }
    }
    public String toString() {
        return "User Registration Info\n" +
                "Full Name: " + fullName + "\n" +
                "Email: " + emailAddress + "\n" +
                "Date of Birth: " + dateOfBirth + "\n" +
                "Card Provider: " + cardProvider + "\n" +
                "Fee to Charge: $" + feeToCharge;
    }
}
