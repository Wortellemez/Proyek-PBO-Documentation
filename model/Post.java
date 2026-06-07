package sistemforumdiskusi_19.model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

// SOLID - Single Responsibility Principle (SRP): Kelas ini khusus bertanggung jawab mengelola struktur data postingan (Post) beserta komentar-komentarnya.
// SOLID - Liskov Substitution Principle (LSP): Objek Post dapat menggantikan ForumItem secara penuh tanpa mengubah kebenaran perilaku program.
// OOP Pilar - Inheritance: Kelas ini mewarisi (extends) dari kelas abstrak ForumItem. Mewarisi seluruh atribut umum seperti content, author, dan timestamp.
public class Post extends ForumItem {
    // OOP Pilar - Encapsulation: Field private agar variabel internal hanya dapat diakses melalui method getter/setter publik.
    private String title;
    // OOP Hubungan - Composition: Menunjukkan hubungan di mana satu Post berisi daftar (list) komentar.
    private List<Comment> comments;

    // OOP Pilar - Inheritance (super): Memanggil constructor superclass (ForumItem) untuk menginisialisasi properti dasar yang diwarisi.
    public Post(String title, String content, User author) {
        super(content, author);
        this.title = title;
        this.comments = new ArrayList<>();
    }

    // OOP Pilar - Inheritance (super): Memanggil constructor database milik superclass (ForumItem) untuk merekonstruksi data postingan dari SQLite.
    public Post(int id, String title, String content, User author, LocalDateTime timestamp) {
        super(id, content, author, timestamp);
        this.title = title;
        this.comments = new ArrayList<>();
    }

    // OOP Pilar - Encapsulation (Method Interface): Menyediakan fungsi terkontrol untuk memanipulasi list komentar internal.
    public void addComment(Comment comment) {
        comments.add(comment);
    }

    // OOP Pilar - Encapsulation (Getter): Mengembalikan nilai title.
    public String getTitle() {
        return title;
    }

    // OOP Pilar - Encapsulation (Setter): Mengubah nilai title dengan aman.
    public void setTitle(String title) {
        this.title = title;
    }

    // OOP Pilar - Encapsulation (Getter): Mengembalikan referensi daftar komentar.
    public List<Comment> getComments() {
        return comments;
    }

    // OOP Pilar - Polymorphism (Method Overriding): Mengimplementasikan/mengoverride method getDisplayText() dari superclass/interface.
    // Menghasilkan representasi teks yang spesifik untuk postingan forum.
    @Override
    public String getDisplayText() {
        return "Post: " + title + " - " + getContent() + " (by " + getAuthor().getUsername() + ")";
    }
}
