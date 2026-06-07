package sistemforumdiskusi_19.controller;

import sistemforumdiskusi_19.model.Post;
import sistemforumdiskusi_19.model.User;
import java.util.List;

// SOLID - Dependency Inversion Principle (DIP): Menyediakan interface (abstraksi) sehingga modul tingkat tinggi (seperti Controller) tidak bergantung langsung pada modul tingkat rendah (implementasi database/ForumService).
// SOLID - Interface Segregation Principle (ISP): Interface ini dirancang khusus untuk memisahkan kontrak layanan forum dari urusan UI atau konfigurasi database.
// OOP Pilar - Abstraction: Digunakan untuk mendefinisikan interface yang berisi kontrak method tanpa body. Klien hanya berinteraksi melalui interface ini tanpa tahu detail di belakangnya.
public interface IForumService {
    // OOP Pilar - Abstraction: Kontrak method untuk autentikasi user.
    User loginUser(String username);
    
    // OOP Pilar - Abstraction: Kontrak method untuk mendaftarkan user baru.
    User registerUser(String username, String email);
    
    // OOP Pilar - Abstraction: Kontrak method untuk mengambil user lama atau membuat user baru secara dinamis.
    User getOrCreateUser(String username, String email);
    
    // OOP Pilar - Abstraction: Kontrak method untuk membuat postingan baru.
    void createPost(String title, String content, User author);
    
    // OOP Pilar - Abstraction: Kontrak method untuk menambahkan komentar baru ke postingan.
    void addCommentToPost(int postId, String content, User author);
    
    // OOP Pilar - Abstraction: Kontrak method untuk mengedit judul dan konten postingan.
    void editPost(int postId, String title, String content);
    
    // OOP Pilar - Abstraction: Kontrak method untuk menghapus komentar berdasarkan ID-nya.
    void deleteComment(int commentId);
    
    // OOP Pilar - Abstraction: Kontrak method untuk memuat list semua postingan yang ada.
    List<Post> getPosts();
    
    // OOP Pilar - Abstraction: Kontrak method untuk mendeteksi ketersediaan username di sistem.
    boolean usernameExists(String username);
}
