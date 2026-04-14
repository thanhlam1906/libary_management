package presentation;

import business.BookManagement;
import model.dto.BookDTO;

import java.math.BigDecimal;
import java.util.List;
import java.util.Scanner;


public class Menu {
    private static final Scanner scanner = new Scanner(System.in);
    private static final BookManagement bookManagement = new BookManagement();
    public static void main(String[] args) {
        int choice;
        do {
            printMenu();
            choice = readInt("Nhap lua chon: ");

            switch (choice) {
                case 1:
                    addBook();
                    break;
                case 2:
                    listBook();
                    break;
                case 3:
                    updateBook();
                    break;
                case 4:
                    deleteBook();
                    break;
                case 5:
                    findBookByAuthor();
                    break;
                case 0:
                    System.out.println("Da thoat chuong trinh.");
                    break;
                default:
                    System.out.println("Lua chon khong hop le.");
            }
        } while (choice != 0);
        scanner.close();
    }

    private static void addBook(){
        System.out.println("\n--- THEM SACH ---");
        BookDTO book = new BookDTO();
        book.setBookTitle(readRequiredString("Nhap ten sach: "));
        book.setBookAuthor(readRequiredString("Nhap tac gia: "));
        book.setBookPublishedYear(readPositiveInt("Nhap nam xuat ban: "));
        book.setPrice(readPositiveBigDecimal("Nhap gia sach: "));

        try {
            boolean result = bookManagement.addBook(book);
            System.out.println(result ? "Them sach thanh cong." : "Them sach that bai.");
        } catch (RuntimeException e) {
            printRuntimeError("Them sach", e);
        }
    }
    private static void updateBook(){
        System.out.println("\n--- CAP NHAT SACH ---");
        BookDTO book = new BookDTO();
        book.setBookId(readPositiveInt("Nhap id sach can sua: "));
        book.setBookTitle(readRequiredString("Nhap ten sach moi: "));
        book.setBookAuthor(readRequiredString("Nhap tac gia moi: "));
        book.setBookPublishedYear(readPositiveInt("Nhap nam xuat ban moi: "));
        book.setPrice(readPositiveBigDecimal("Nhap gia sach moi: "));

        try {
            boolean result = bookManagement.updateBook(book);
            System.out.println(result ? "Cap nhat sach thanh cong." : "Cap nhat sach that bai.");
        } catch (RuntimeException e) {
            printRuntimeError("Cap nhat sach", e);
        }
    }
    private static void deleteBook(){
        System.out.println("\n--- XOA SACH ---");
        int id = readPositiveInt("Nhap id sach can xoa: ");
        try {
            boolean result = bookManagement.deleteBook(id);
            System.out.println(result ? "Xoa sach thanh cong." : "Xoa sach that bai.");
        } catch (RuntimeException e) {
            printRuntimeError("Xoa sach", e);
        }
    }
    private static void listBook(){
        System.out.println("\n--- DANH SACH SACH ---");
        try {
            List<BookDTO> books = bookManagement.listAllBook();
            printBooks(books);
        } catch (RuntimeException e) {
            printRuntimeError("Liet ke sach", e);
        }
    }
    private static void findBookByAuthor(){
        System.out.println("\n--- TIM SACH THEO TAC GIA ---");
        String author = readRequiredString("Nhap ten tac gia can tim: ");
        try {
            List<BookDTO> books = bookManagement.findBookByAuthor(author);
            printBooks(books);
        } catch (RuntimeException e) {
            printRuntimeError("Tim sach", e);
        }
    }

    private static int readInt(String message) {
        while (true) {
            System.out.print(message);
            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Vui long nhap so nguyen.");
            }
        }
    }

    private static int readPositiveInt(String message) {
        while (true) {
            int value = readInt(message);
            if (value > 0) {
                return value;
            }
            System.out.println("Vui long nhap so nguyen duong.");
        }
    }

    private static BigDecimal readPositiveBigDecimal(String message) {
        while (true) {
            System.out.print(message);
            String input = scanner.nextLine().trim();
            try {
                BigDecimal value = new BigDecimal(input);
                if (value.compareTo(BigDecimal.ZERO) > 0) {
                    return value;
                }
                System.out.println("Gia sach phai lon hon 0.");
            } catch (NumberFormatException e) {
                System.out.println("Vui long nhap dung dinh dang so.");
            }
        }
    }

    private static String readRequiredString(String message) {
        while (true) {
            System.out.print(message);
            String input = scanner.nextLine().trim();
            if (!input.isEmpty()) {
                return input;
            }
            System.out.println("Du lieu khong duoc de trong.");
        }
    }

    private static void printBooks(List<BookDTO> books) {
        if (books == null || books.isEmpty()) {
            System.out.println("Khong co du lieu sach.");
            return;
        }

        System.out.printf("%-5s %-30s %-25s %-10s %-15s%n",
                "ID", "Ten sach", "Tac gia", "Nam", "Gia");
        for (BookDTO book : books) {
            System.out.printf("%-5d %-30s %-25s %-10d %-15s%n",
                    book.getBookId(),
                    book.getBookTitle(),
                    book.getBookAuthor(),
                    book.getBookPublishedYear(),
                    book.getPrice());
        }
    }

    private static void printRuntimeError(String action, RuntimeException e) {
        String message = e.getMessage();
        if (e.getCause() != null && e.getCause().getMessage() != null) {
            message = e.getCause().getMessage();
        }
        System.out.println(action + " that bai: " + message);
    }

    private static void printMenu() {
        System.out.println("\n===== MENU QUAN LY THU VIEN =====");
        System.out.println("1. Them sach");
        System.out.println("2. Liet ke sach");
        System.out.println("3. Sua thong tin sach");
        System.out.println("4. Xoa sach");
        System.out.println("5. Tim sach theo tac gia");
        System.out.println("0. Thoat");
    }
}
