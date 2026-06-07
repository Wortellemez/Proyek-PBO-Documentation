package sistemforumdiskusi_19.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

// SOLID - Single Responsibility Principle (SRP): Kelas ini hanya bertanggung jawab mengelola koneksi database dan inisialisasi skema tabel.
// Tidak ada logika bisnis di sini — hanya tugas infrastruktur database (koneksi & pembuatan tabel).
// OOP Pilar - Encapsulation: Detail konfigurasi database (URL) disembunyikan sebagai field private static — tidak bisa diubah dari luar.
public class DatabaseHelper {

    // OOP Pilar - Encapsulation: String URL koneksi SQLite dijaga sebagai private static final (konstanta internal).
    // Alasan: Agar tidak ada kelas lain yang dapat mengubah atau mengakses detail koneksi secara langsung.
    private static final String URL = "jdbc:sqlite:forum.db";

    // OOP Pilar - Encapsulation (Static Factory Method): Menyediakan satu titik akses terkontrol untuk mendapatkan koneksi database.
    // Kelas luar cukup memanggil DatabaseHelper.getConnection() tanpa perlu tahu cara kerja internal JDBC.
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL);
    }

    // OOP Pilar - Encapsulation (Behavioral Method): Mengenkapsulasi seluruh proses inisialisasi tabel database dalam satu method.
    // SOLID - SRP: Method ini hanya melakukan satu hal — memastikan skema database (tabel users, posts, comments) sudah ada.
    public static void initializeDatabase() {

        // Membuat DDL SQL untuk tabel `users` — menyimpan data akun pengguna.
        String createUsersTable = "CREATE TABLE IF NOT EXISTS users ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT,"
                + "username TEXT UNIQUE NOT NULL,"
                + "email TEXT NOT NULL"
                + ");";

        // Membuat DDL SQL untuk tabel `posts` — menyimpan postingan forum beserta relasi ke user (author).
        String createPostsTable = "CREATE TABLE IF NOT EXISTS posts ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT,"
                + "title TEXT NOT NULL,"
                + "content TEXT NOT NULL,"
                + "author_id INTEGER NOT NULL,"
                + "timestamp DATETIME DEFAULT CURRENT_TIMESTAMP,"
                + "FOREIGN KEY(author_id) REFERENCES users(id)"  // Relasi referensial ke tabel users.
                + ");";

        // Membuat DDL SQL untuk tabel `comments` — menyimpan komentar yang terhubung ke post dan user.
        String createCommentsTable = "CREATE TABLE IF NOT EXISTS comments ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT,"
                + "post_id INTEGER NOT NULL,"
                + "content TEXT NOT NULL,"
                + "author_id INTEGER NOT NULL,"
                + "timestamp DATETIME DEFAULT CURRENT_TIMESTAMP,"
                + "FOREIGN KEY(post_id) REFERENCES posts(id),"     // Relasi ke tabel posts.
                + "FOREIGN KEY(author_id) REFERENCES users(id)"    // Relasi ke tabel users.
                + ");";

        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement()) {
            
            // Mengaktifkan foreign key constraint SQLite — agar integritas relasi antar tabel dijaga.
            stmt.execute("PRAGMA foreign_keys = ON;");
            
            // Mengeksekusi pembuatan tabel users jika belum ada.
            stmt.execute(createUsersTable);
            
            // Mengeksekusi pembuatan tabel posts jika belum ada.
            stmt.execute(createPostsTable);
            
            // Mengeksekusi pembuatan tabel comments jika belum ada.
            stmt.execute(createCommentsTable);
            
            System.out.println("Database SQLite berhasil diinisialisasi.");
        } catch (SQLException e) {
            System.out.println("Error saat inisialisasi database: " + e.getMessage());
        }
    }
}
