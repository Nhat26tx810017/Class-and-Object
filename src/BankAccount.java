public class BankAccount {

    // Thuộc tính private
    private String accountNumber;
    private String ownerName;
    private double balance;

    // Constructor
    public BankAccount(String accountNumber,
                       String ownerName,
                       double balance) {

        this.accountNumber = accountNumber;
        this.ownerName = ownerName;

        if (balance < 0) {

            System.out.println("Số dư không hợp lệ!");
            this.balance = 0;

        } else {

            this.balance = balance;
        }
    }

    // Getter
    public String getAccountNumber() {
        return accountNumber;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public double getBalance() {
        return balance;
    }

    // Setter cho ownerName
    public void setOwnerName(String ownerName) {

        if (ownerName != null &&
                !ownerName.trim().isEmpty()) {

            this.ownerName = ownerName;

        } else {

            System.out.println("Tên không hợp lệ!");
        }
    }

    // Nạp tiền
    public void deposit(double amount) {

        if (amount > 0) {

            balance += amount;

        } else {

            System.out.println("Số tiền nạp không hợp lệ!");
        }
    }

    // Rút tiền
    public void withdraw(double amount) {

        if (amount > 0 &&
                amount <= balance) {

            balance -= amount;

        } else {

            System.out.println("Không thể rút tiền!");
        }
    }

    // Hiển thị thông tin
    public void displayInfo() {

        String last4 =
                accountNumber.substring(
                        accountNumber.length() - 4
                );

        System.out.println("Số tài khoản: ****" + last4);
        System.out.println("Chủ tài khoản: " + ownerName);
        System.out.println("Số dư: " + balance);
    }
}