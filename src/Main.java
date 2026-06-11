import java.util.Iterator;
import java.util.LinkedList;
import java.util.Scanner;

public class Main {
    static LinkedList<Person> persons  = new LinkedList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        do {
            menu();
            System.out.print("Lựa chọn của bạn: ");
            int choice = Integer.parseInt(sc.nextLine());
            switch (choice) {
                case 1:
                    addPerson();
                    break;
                case 2:
                    deletePerson();
                    break;
                case 3:
                    displayPersons();
                    break;
                case 4:
                    System.exit(0);
                    break;
                default:
                    System.out.println("lựa chọn không hợp lệ");
            }
        }while (true);
    }

    //menu
    public static void menu() {
        System.out.println("******** MENU QUẢN LÝ NGƯỜI DÙNG ********");
        System.out.println("1. Thêm người dùng");
        System.out.println("2. Xóa người dùng");
        System.out.println("3. Hiển thị danh sách người dùng");
        System.out.println("4. Thoát");
    }

    //Thêm
    public static void addPerson() {
        System.out.println("Nhập tên: ");
        String name = sc.nextLine();

        System.out.println("Nhập email: ");
        String email = sc.nextLine();

        System.out.println("Nhập SĐT: ");
        String phone = sc.nextLine();

        persons.add(new Person(name, email, phone));

        System.out.println("Thêm thành công !!");
    }

    //Xóa theo email
    public static void deletePerson () {
        System.out.println("Nhập email cần xóa: ");
        String email = sc.nextLine();

        Iterator<Person> iterator = persons.iterator();

        while(iterator.hasNext()) {
            Person person = iterator.next();
            if (person.getEmail().equalsIgnoreCase(email)) {
                iterator.remove();
                System.out.println("Xóa email thành công!!");
                return;
            }
        }
        System.out.println("Không tìm thấy email");
    }

    //Hiển thị
    public static void displayPersons() {
        System.out.println("Danh sách người dùng: ");
        for (Person person : persons) {
            System.out.println(person);
        }
    }
}
