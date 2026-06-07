package sistemforumdiskusi_19.model;

import java.time.LocalDateTime;

// SOLID - Single Responsibility Principle (SRP): Kelas ini bertanggung jawab secara eksklusif untuk merepresentasikan struktur data komentar (Comment).
// SOLID - Liskov Substitution Principle (LSP): Objek Comment mewarisi superclass ForumItem dan dapat digunakan menggantikannya tanpa merusak struktur atau aliran program.
// OOP Pilar - Inheritance: Kelas `Comment` mewarisi properti dan method dari kelas abstrak `ForumItem`.
public class Comment extends ForumItem {
    
    // OOP Pilar - Inheritance (super): Memanggil constructor superclass untuk membuat objek komentar baru dengan konten dan penulis.
    public Comment(String content, User author) {
        super(content, author);
    }
    
    // OOP Pilar - Inheritance (super): Memanggil constructor superclass untuk merekonstruksi objek komentar dari data database.
    public Comment(int id, String content, User author, LocalDateTime timestamp) {
        super(id, content, author, timestamp);
    }

    // OOP Pilar - Polymorphism (Method Overriding): Mengoverride method abstract `getDisplayText()` dari `ForumItem`.
    // Memberikan format tampilan spesifik untuk komentar yang membedakannya dengan postingan.
    @Override
    public String getDisplayText() {
        return "Comment: " + getContent() + " (by " + getAuthor().getUsername() + ")";
    }
}
