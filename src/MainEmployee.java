public class MainEmployee {

    public static void main(String[] args) {

        // Tạo nhân viên
        Employee e1 =
                new Employee(
                        "Nguyen Van A",
                        1000
                );

        Employee e2 =
                new Employee(
                        "Tran Van B",
                        2000
                );

        Employee e3 =
                new Employee(
                        "Le Van C",
                        3000
                );

        // In id
        System.out.println("=== ID NHÂN VIÊN ===");

        System.out.println(e1.getId());
        System.out.println(e2.getId());
        System.out.println(e3.getId());

        // In tổng số nhân viên
        System.out.println("\n=== THỐNG KÊ ===");

        System.out.println(
                "Số nhân viên: "
                        + Employee.getEmployeeCount()
        );

        System.out.println(
                "Tổng lương: "
                        + Employee.getTotalSalary()
        );

        System.out.println(
                "Lương trung bình: "
                        + Employee.getAverageSalary()
        );

        // Thay đổi lương
        System.out.println("\n=== SAU KHI ĐỔI LƯƠNG ===");

        e1.setSalary(5000);

        System.out.println(
                "Tổng lương mới: "
                        + Employee.getTotalSalary()
        );

        System.out.println(
                "Lương trung bình mới: "
                        + Employee.getAverageSalary()
        );
    }
}