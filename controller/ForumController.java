package sistemforumdiskusi_19.controller;

import sistemforumdiskusi_19.model.Post;
import sistemforumdiskusi_19.model.User;

import java.util.List;

// OOP Pilar - Encapsulation: ForumController menjadi satu pintu masuk (Facade) terpusat bagi seluruh komponen GUI.
// Menyembunyikan kompleksitas internal dengan mendelegasikan tugas ke sub-controller dan service yang sesuai.
// SOLID - Open/Closed Principle (OCP): Kelas ini terbuka untuk perluasan (tambah fitur baru di service/controller spesifik),
// tetapi tertutup untuk modifikasi (kelas GUI yang ada tidak perlu diubah jika ada fitur baru).
// SOLID - Single Responsibility Principle (SRP): ForumController bertanggung jawab sebagai mediator/fasade — bukan mengerjakan logika sendiri.
public class ForumController {

    // OOP Pilar - Encapsulation: Menyimpan tiga sub-komponen sebagai field private untuk memisahkan domain tanggung jawab.
    private final ControllerLogin controllerLogin; // Mengelola autentikasi (login, register, logout)
    private final ControllerMain  controllerMain;  // Mengelola navigasi antar frame UI
    private final IForumService   forumService;    // Mengelola operasi forum (post, komentar, edit)

    // OOP Pilar - Encapsulation (Constructor): Menginisialisasi seluruh sub-controller dan service secara terpusat.
    // SOLID - DIP: forumService dideklarasikan sebagai tipe interface IForumService, bukan implementasi konkret.
    public ForumController() {
        this.forumService    = new ForumService();           // Implementasi konkret — hanya disini yang "tahu" tentang ForumService.
        this.controllerLogin = new ControllerLogin(forumService); // Dependency Injection ke ControllerLogin.
        this.controllerMain  = new ControllerMain(this);         // ControllerMain menerima ForumController ini sebagai referensi.
    }

    // --- Delegasi ke ControllerLogin (Domain: Autentikasi) ---

    // OOP Pilar - Encapsulation (Delegation): Menyembunyikan detail proses login di dalam ControllerLogin.
    public boolean login(String username) {
        return controllerLogin.login(username);
    }

    // OOP Pilar - Encapsulation (Delegation): Menyembunyikan detail proses registrasi di dalam ControllerLogin.
    public boolean register(String username, String email) {
        return controllerLogin.register(username, email);
    }

    // OOP Pilar - Encapsulation (Delegation): Menyembunyikan proses logout dan navigasi kembali ke login.
    public void logout() {
        controllerLogin.logout();        // Reset sesi user.
        controllerMain.backToLogin();    // Navigasi kembali ke halaman login.
    }

    // OOP Pilar - Encapsulation (Getter via Delegation): Mengambil user aktif dari sesi ControllerLogin.
    public User getCurrentUser() {
        return controllerLogin.getCurrentUser();
    }

    // OOP Pilar - Encapsulation: Mengecek apakah user saat ini telah login melalui ControllerLogin.
    public boolean isLoggedIn() {
        return controllerLogin.isLoggedIn();
    }

    // --- Delegasi ke ControllerMain (Domain: Navigasi Frame) ---

    // OOP Pilar - Encapsulation (Delegation): Membuka MainFrame setelah login sukses melalui ControllerMain.
    public void openMainFrame() {
        controllerMain.openMainFrame();
    }

    // OOP Pilar - Encapsulation (Delegation): Membuka LoginFrame sebagai tampilan awal melalui ControllerMain.
    public void openLoginFrame() {
        controllerMain.openLoginFrame();
    }

    // OOP Pilar - Encapsulation: Titik masuk utama aplikasi — memanggil openLoginFrame lewat ControllerMain.
    public void startApplication() {
        controllerMain.openLoginFrame();
    }

    // --- Delegasi ke ForumService (Domain: Operasi Forum) ---

    // OOP Pilar - Encapsulation (Delegation): Mendelegasikan pembuatan post ke service dan otomatis menyertakan user aktif.
    public void createPost(String title, String content) {
        forumService.createPost(title, content, getCurrentUser());
    }

    // OOP Pilar - Encapsulation (Delegation): Mendelegasikan pengeditan post ke service berdasarkan ID.
    public void editPost(int postId, String title, String content) {
        forumService.editPost(postId, title, content);
    }

    // OOP Pilar - Encapsulation (Delegation): Mendelegasikan pemuatan semua postingan ke service.
    public List<Post> getAllPosts() {
        return forumService.getPosts();
    }

    // OOP Pilar - Encapsulation (Delegation): Mendelegasikan penambahan komentar ke service dan otomatis menyertakan user aktif.
    public void addCommentToPost(int postId, String content) {
        forumService.addCommentToPost(postId, content, getCurrentUser());
    }

    // OOP Pilar - Encapsulation (Delegation): Mendelegasikan pengecekan ketersediaan username ke service.
    public boolean usernameExists(String username) {
        return forumService.usernameExists(username);
    }
    
    // OOP Pilar - Encapsulation (Delegation): Mendelegasikan penghapusan komentar ke service berdasarkan ID.
    public void deleteComment(int commentId) {
        forumService.deleteComment(commentId);
    }
}
