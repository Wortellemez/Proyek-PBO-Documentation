package sistemforumdiskusi_19.controller;

import sistemforumdiskusi_19.model.*;
import sistemforumdiskusi_19.database.DatabaseHelper;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

// SOLID - Single Responsibility Principle (SRP): Kelas ini bertanggung jawab secara eksklusif untuk menangani logika bisnis forum dan operasi data (CRUD ke database SQLite).
// SOLID - Dependency Inversion Principle (DIP): Kelas ini mengimplementasikan interface IForumService untuk menyediakan implementasi konkret dari abstraksi yang dibutuhkan pengontrol.
// OOP Pilar - Polymorphism: Menggunakan polymorphism untuk mengimplementasikan seluruh method abstrak dari interface IForumService.
public class ForumService implements IForumService {

    // OOP Pilar - Encapsulation: Field private statis untuk memformat waktu secara internal tanpa mengekspos objek pemformat ke kelas luar.
    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public ForumService() {
    }

    // OOP Pilar - Polymorphism (Override): Mengimplementasikan method pencarian pengguna (login) dari IForumService.
    @Override
    public User loginUser(String username) {
        String sql = "SELECT id, username, email FROM users WHERE username = ?";
        try (Connection conn = DatabaseHelper.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, username);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                // OOP Pilar - Encapsulation: Mengembalikan instansiasi objek User baru dengan data terenkapsulasi dari DB.
                return new User(rs.getInt("id"), rs.getString("username"), rs.getString("email"));
            }
        } catch (SQLException e) {
            System.out.println("Error login: " + e.getMessage());
        }
        return null;
    }

    // OOP Pilar - Polymorphism (Override): Mengimplementasikan method registrasi pengguna dari IForumService.
    @Override
    public User registerUser(String username, String email) {
        String insertSql = "INSERT INTO users(username, email) VALUES(?, ?)";
        try (Connection conn = DatabaseHelper.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(insertSql, Statement.RETURN_GENERATED_KEYS)) {
            pstmt.setString(1, username);
            pstmt.setString(2, email);
            pstmt.executeUpdate();
            ResultSet rs = pstmt.getGeneratedKeys();
            if (rs.next()) {
                // OOP Pilar - Encapsulation: Mengembalikan objek User dengan ID yang digenerasi database.
                return new User(rs.getInt(1), username, email);
            }
        } catch (SQLException e) {
            System.out.println("Error register: " + e.getMessage());
        }
        return null;
    }

    // OOP Pilar - Polymorphism (Override): Mengimplementasikan method pencarian atau pembuatan user dinamis dari IForumService.
    @Override
    public User getOrCreateUser(String username, String email) {
        String selectSql = "SELECT id, username, email FROM users WHERE username = ?";
        try (Connection conn = DatabaseHelper.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(selectSql)) {
            pstmt.setString(1, username);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return new User(rs.getInt("id"), rs.getString("username"), rs.getString("email"));
            }
        } catch (SQLException e) {
            System.out.println("Error fetching user: " + e.getMessage());
        }

        String insertSql = "INSERT INTO users(username, email) VALUES(?, ?)";
        try (Connection conn = DatabaseHelper.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(insertSql, Statement.RETURN_GENERATED_KEYS)) {
            pstmt.setString(1, username);
            pstmt.setString(2, email);
            pstmt.executeUpdate();
            ResultSet rs = pstmt.getGeneratedKeys();
            if (rs.next()) {
                return new User(rs.getInt(1), username, email);
            }
        } catch (SQLException e) {
            System.out.println("Error creating user: " + e.getMessage());
        }
        return null;
    }

    // OOP Pilar - Polymorphism (Override): Mengimplementasikan method pembuatan postingan dari IForumService.
    @Override
    public void createPost(String title, String content, User author) {
        String sql = "INSERT INTO posts(title, content, author_id) VALUES(?, ?, ?)";
        try (Connection conn = DatabaseHelper.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, title);
            pstmt.setString(2, content);
            pstmt.setInt(3, author.getId()); // OOP Pilar - Encapsulation: Mengakses data terenkapsulasi dari objek User via getter.
            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error creating post: " + e.getMessage());
        }
    }

    // OOP Pilar - Polymorphism (Override): Mengimplementasikan method penambahan komentar dari IForumService.
    @Override
    public void addCommentToPost(int postId, String content, User author) {
        String sql = "INSERT INTO comments(post_id, content, author_id) VALUES(?, ?, ?)";
        try (Connection conn = DatabaseHelper.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, postId);
            pstmt.setString(2, content);
            pstmt.setInt(3, author.getId()); // OOP Pilar - Encapsulation: Mengakses author.getId().
            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error adding comment: " + e.getMessage());
        }
    }

    // OOP Pilar - Polymorphism (Override): Mengimplementasikan method pengeditan postingan dari IForumService.
    @Override
    public void editPost(int postId, String title, String content) {
        String sql = "UPDATE posts SET title = ?, content = ? WHERE id = ?";
        try (Connection conn = DatabaseHelper.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, title);
            pstmt.setString(2, content);
            pstmt.setInt(3, postId);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error editing post: " + e.getMessage());
        }
    }

    // OOP Pilar - Polymorphism (Override): Mengimplementasikan method penghapusan komentar dari IForumService.
    @Override
    public void deleteComment(int commentId) {
        String sql = "DELETE FROM comments WHERE id = ?";
        try (Connection conn = DatabaseHelper.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, commentId);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error deleting comment: " + e.getMessage());
        }
    }

    // OOP Pilar - Polymorphism (Override): Mengimplementasikan method pemuatan semua postingan dari IForumService.
    @Override
    public List<Post> getPosts() {
        List<Post> posts = new ArrayList<>();
        String sql = "SELECT p.id, p.title, p.content, p.timestamp, u.id as user_id, u.username, u.email " +
                     "FROM posts p JOIN users u ON p.author_id = u.id ORDER BY p.id ASC";
        try (Connection conn = DatabaseHelper.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                User author = new User(rs.getInt("user_id"), rs.getString("username"), rs.getString("email"));
                String tsStr = rs.getString("timestamp");
                LocalDateTime timestamp = LocalDateTime.now();
                try {
                    if (tsStr != null) {
                        timestamp = LocalDateTime.parse(tsStr, formatter);
                    }
                } catch (Exception ex) {
                    // Abaikan, gunakan fallback waktu sekarang
                }
                // OOP Pilar - Encapsulation & Inheritance: Membuat objek Post yang merangkum data postingan (turunan ForumItem).
                Post post = new Post(rs.getInt("id"), rs.getString("title"), rs.getString("content"), author, timestamp);
                
                // OOP Hubungan - Association: Memanggil helper untuk memuat relasi komentar dari postingan ini.
                loadComments(conn, post);
                
                posts.add(post);
            }
        } catch (SQLException e) {
            System.out.println("Error fetching posts: " + e.getMessage());
        }
        return posts;
    }

    // OOP Pilar - Polymorphism (Override): Mengimplementasikan method cek username dari IForumService.
    @Override
    public boolean usernameExists(String username) {
        String sql = "SELECT 1 FROM users WHERE username = ?";
        try (Connection conn = DatabaseHelper.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, username);
            ResultSet rs = pstmt.executeQuery();
            return rs.next();
        } catch (SQLException e) {
            System.out.println("Error checking username: " + e.getMessage());
        }
        return false;
    }

    // OOP Pilar - Encapsulation (Private Helper): Method pembantu internal (private) untuk mengasosiasikan komentar ke objek Post yang bersesuaian.
    private void loadComments(Connection conn, Post post) {
        String sql = "SELECT c.id, c.content, c.timestamp, u.id as user_id, u.username, u.email " +
                     "FROM comments c JOIN users u ON c.author_id = u.id WHERE c.post_id = ? ORDER BY c.id ASC";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, post.getId());
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                User author = new User(rs.getInt("user_id"), rs.getString("username"), rs.getString("email"));
                String tsStr = rs.getString("timestamp");
                LocalDateTime timestamp = LocalDateTime.now();
                try {
                    if (tsStr != null) {
                        timestamp = LocalDateTime.parse(tsStr, formatter);
                    }
                } catch (Exception ex) {
                }
                Comment comment = new Comment(rs.getInt("id"), rs.getString("content"), author, timestamp);
                // OOP Hubungan - Composition: Menambahkan objek Comment ke dalam daftar komentar Post (Post tersusun atas komentar-komentar).
                post.addComment(comment);
            }
        } catch (SQLException e) {
            System.out.println("Error fetching comments: " + e.getMessage());
        }
    }
}
