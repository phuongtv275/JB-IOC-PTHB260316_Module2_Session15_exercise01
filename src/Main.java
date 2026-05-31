import model.Movie;
import model.MovieManager;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        MovieManager<Movie> manager = new MovieManager<>();
        boolean isRunning = true;

        while (isRunning) {
            System.out.println("\n============= QUẢN LÝ PHIM =============");
            System.out.println("1. Thêm phim mới");
            System.out.println("2. Sửa thông tin phim");
            System.out.println("3. Xóa phim");
            System.out.println("4. Hiển thị danh sách phim");
            System.out.println("5. Tìm kiếm phim theo tên");
            System.out.println("6. Lọc phim có rating > 8.0");
            System.out.println("0. Thoát");
            System.out.println("========================================");
            System.out.print("Lựa chọn của bạn: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    Movie newMovie = inputMovieData(scanner, "ADD");
                    manager.addMovie(newMovie);
                    break;

                case "2":
                    manager.displayMovies();
                    System.out.print("Nhập ID phim cần sửa: ");
                    String idUpdate = scanner.nextLine().trim();
                    if (manager.findIndexById(idUpdate) != -1) {
                        System.out.println("--- Nhập thông tin mới ---");
                        Movie updatedMovie = inputMovieData(scanner, idUpdate);
                        manager.updateMovie(idUpdate, updatedMovie);
                    } else {
                        System.out.println("Không tìm thấy phim!");
                    }
                    break;

                case "3":
                    manager.displayMovies();
                    System.out.print("Nhập ID phim cần xóa: ");
                    String idDelete = scanner.nextLine().trim();
                    manager.deleteMovie(idDelete);
                    break;

                case "4":
                    manager.displayMovies();
                    break;

                case "5":
                    System.out.print("Nhập tên phim cần tìm: ");
                    String searchTitle = scanner.nextLine().trim();
                    manager.searchByName(searchTitle);
                    break;

                case "6":
                    manager.filterByRating();
                    break;

                case "0":
                    System.out.println("Thoát chương trình. Tạm biệt!");
                    isRunning = false;
                    break;

                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        }
        scanner.close();
    }

    private static Movie inputMovieData(Scanner scanner, String currentId) {
        String id = currentId;

        if (currentId.equals("ADD")) {
            while (true) {
                System.out.print("Nhập ID phim: ");
                id = scanner.nextLine().trim();
                if (!id.isEmpty()) break;
                System.out.println("ID không được để trống!");
            }
        }

        System.out.print("Nhập tên phim: ");
        String title = scanner.nextLine().trim();

        System.out.print("Nhập tên đạo diễn: ");
        String director = scanner.nextLine().trim();

        LocalDate releaseDate = null;
        while (releaseDate == null) {
            System.out.print("Nhập ngày phát hành (yyyy-MM-dd): ");
            try {
                releaseDate = LocalDate.parse(scanner.nextLine().trim());
            } catch (DateTimeParseException e) {
                System.out.println("Lỗi: Vui lòng nhập đúng định dạng yyyy-MM-dd (VD: 2024-05-20)!");
            }
        }

        double rating = -1;
        while (rating < 0 || rating > 10) {
            System.out.print("Nhập rating (0.0 - 10.0): ");
            try {
                rating = Double.parseDouble(scanner.nextLine().trim());
                if (rating < 0 || rating > 10) {
                    System.out.println("Lỗi: Rating phải nằm trong khoảng từ 0 đến 10!");
                }
            } catch (NumberFormatException e) {
                System.out.println("Lỗi: Vui lòng nhập một số hợp lệ!");
            }
        }

        return new Movie(id, title, director, releaseDate, rating);
    }
}
