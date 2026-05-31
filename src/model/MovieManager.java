package model;

import java.util.ArrayList;
import java.util.List;

public class MovieManager<T extends Movie> {
    private List<T> movies = new ArrayList<>();

    public void addMovie(T movie) {
        movies.add(movie);
        System.out.println("Thêm phim mới thành công!");
    }

    public void updateMovie(String id, T updatedMovie) {
        int index = findIndexById(id);
        if (index != -1) {
            movies.set(index, updatedMovie);
            System.out.println("Đã cập nhật thông tin phim thành công!");
        } else {
            System.out.println("Lỗi: Không tìm thấy phim có ID = " + id);
        }
    }

    public void deleteMovie(String id) {
        int index = findIndexById(id);
        if (index != -1) {
            movies.remove(index);
            System.out.println("Đã xóa phim thành công!");
        } else {
            System.out.println("Lỗi: Không tìm thấy phim có ID = " + id);
        }
    }

    public void displayMovies() {
        if (movies.isEmpty()) {
            System.out.println("Danh sách phim đang trống!");
            return;
        }
        System.out.println("\n--- DANH SÁCH PHIM ---");
        for (T movie : movies) {
            System.out.println(movie.toString());
        }
    }

    public void searchByName(String title) {
        boolean found = false;
        System.out.println("\n--- KẾT QUẢ TÌM KIẾM ---");
        for (T movie : movies) {
            if (movie.getTitle().toLowerCase().contains(title.toLowerCase())) {
                System.out.println(movie.toString());
                found = true;
            }
        }
        if (!found) {
            System.out.println("Không tìm thấy phim phù hợp.");
        }
    }

    public void filterByRating() {
        boolean found = false;
        System.out.println("\n--- PHIM CÓ RATING > 8.0 ---");
        for (T movie : movies) {
            if (movie.getRating() > 8.0) {
                System.out.println(movie.toString());
                found = true;
            }
        }
        if (!found) {
            System.out.println("Không có phim nào đạt rating > 8.0");
        }
    }

    public int findIndexById(String id) {
        for (int i = 0; i < movies.size(); i++) {
            if (movies.get(i).getId().equalsIgnoreCase(id)) {
                return i;
            }
        }
        return -1;
    }
}
