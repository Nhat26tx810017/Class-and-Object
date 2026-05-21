public class MainBankAccount {

    public static void main(String[] args) {

        // Tạo tài khoản
        BankAccount acc1 =
                new BankAccount(
                        "123456789",
                        "Nguyen Van A",
                        5000
                );

        // Hiển thị thông tin
        System.out.println("=== THÔNG TIN TÀI KHOẢN ===");

        acc1.displayInfo();

        // Nạp tiền
        System.out.println("\n=== NẠP TIỀN ===");

        acc1.deposit(2000);

        acc1.displayInfo();

        // Rút tiền
        System.out.println("\n=== RÚT TIỀN ===");

        acc1.withdraw(3000);

        acc1.displayInfo();

        // Test lỗi nạp âm
        System.out.println("\n=== TEST LỖI ===");

        acc1.deposit(-100);

        // Test rút quá số dư
        acc1.withdraw(100000);
    }
}