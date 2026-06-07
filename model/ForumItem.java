package sistemforumdiskusi_19.model;

import java.time.LocalDateTime;

// SOLID - Single Responsibility Principle (SRP): Kelas ini hanya bertanggung jawab untuk mengelola data dasar dari sebuah item forum (id, content, author, timestamp).
// OOP Pilar - Abstraction: Kelas dideklarasikan sebagai `abstract class` karena merupakan representasi umum (template) yang tidak bisa diinstansiasi secara langsung.
// Kelas ini mengabstraksikan konsep item forum sebelum dispesifikasikan menjadi Post atau Comment.
public abstract class ForumItem implements Displayable {
    // OOP Pilar - Encapsulation: Menggunakan modifier `private` pada variabel instance untuk menyembunyikan detail data internal dari akses langsung dari luar kelas.
    private int id;
    private String content;
    private User author;
    private LocalDateTime timestamp;

    // OOP Pilar - Encapsulation: Constructor digunakan untuk menginisialisasi objek ForumItem dengan cara yang terkontrol.
    public ForumItem(String content, User author) {
        this.content = content;
        this.author = author;
        this.timestamp = LocalDateTime.now();
    }
    
    // OOP Pilar - Encapsulation (Overloading Constructor): Menyediakan alternatif inisialisasi ketika data sudah lengkap dari database.
    public ForumItem(int id, String content, User author, LocalDateTime timestamp) {
        this.id = id;
        this.content = content;
        this.author = author;
        this.timestamp = timestamp;
    }

    // OOP Pilar - Encapsulation (Getter): Method publik untuk membaca nilai dari field `id` yang di-encapsulate secara aman.
    public int getId() {
        return id;
    }

    // OOP Pilar - Encapsulation (Setter): Method publik untuk memvalidasi/mengubah nilai field `id` secara terkontrol.
    public void setId(int id) {
        this.id = id;
    }
    
    // OOP Pilar - Encapsulation (Getter): Method publik untuk membaca nilai dari field `content`.
    public String getContent() {
        return content;
    }

    // OOP Pilar - Encapsulation (Setter): Method publik untuk mengubah nilai field `content`.
    public void setContent(String content) {
        this.content = content;
    }

    // OOP Pilar - Encapsulation (Getter): Method publik untuk membaca nilai dari field `author`.
    public User getAuthor() {
        return author;
    }

    // OOP Pilar - Encapsulation (Setter): Method publik untuk mengubah nilai field `author`.
    public void setAuthor(User author) {
        this.author = author;
    }

    // OOP Pilar - Encapsulation (Getter): Method publik untuk membaca nilai dari field `timestamp`.
    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    // OOP Pilar - Encapsulation (Setter): Method publik untuk mengubah nilai field `timestamp`.
    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    // OOP Pilar - Abstraction & Polymorphism: Mendeklarasikan abstract method getDisplayText() tanpa implementasi body.
    // Menjadi kontrak bagi subclass (Post, Comment) untuk menerapkan implementasi spesifiknya masing-masing (Polymorphism).
    public abstract String getDisplayText();
}
