package sistemforumdiskusi_19.controller;

import sistemforumdiskusi_19.model.User;

// SOLID - Single Responsibility Principle (SRP): Kelas ini hanya bertanggung jawab mengelola logika session dan alur autentikasi (login, register, logout).
// SOLID - Dependency Inversion Principle (DIP): Bergantung pada abstraksi IForumService, bukan secara langsung pada kelas konkret ForumService.
public class ControllerLogin {

    // OOP Pilar - Encapsulation: Mengenkapsulasi dependensi service forum (IForumService) dan objek sesi pengguna (User currentUser) secara private.
    private IForumService forumService;
    private User currentUser;

    // OOP Pilar - Encapsulation (Constructor Injection): Dependency Injection digunakan untuk mengirimkan abstraksi service secara aman saat pembuatan controller.
    public ControllerLogin(IForumService forumService) {
        this.forumService = forumService;
    }

    // OOP Pilar - Encapsulation (Behavioral Method): Mengontrol proses autentikasi dan menyimpan sesi pengguna yang aktif ke state internal `currentUser`.
    public boolean login(String username) {
        if (username == null || username.trim().isEmpty()) {
            return false;
        }
        User user = forumService.loginUser(username.trim());
        if (user != null) {
            this.currentUser = user;
            return true;
        }
        return false;
    }

    // OOP Pilar - Encapsulation (Behavioral Method): Melakukan pendaftaran user baru melalui objek service eksternal yang di-inject.
    public boolean register(String username, String email) {
        if (username == null || username.trim().isEmpty()
                || email == null || email.trim().isEmpty()) {
            return false;
        }
        User user = forumService.registerUser(username.trim(), email.trim());
        return user != null;
    }

    // OOP Pilar - Encapsulation: Mereset state internal `currentUser` menjadi null untuk mengakhiri sesi pengguna secara aman.
    public void logout() {
        this.currentUser = null;
    }

    // OOP Pilar - Encapsulation (Getter): Membaca state `currentUser` yang terenkapsulasi secara aman.
    public User getCurrentUser() {
        return currentUser;
    }
    
    // OOP Pilar - Encapsulation: Memeriksa state keberadaan user aktif tanpa mengizinkan modifikasi langsung terhadap objek session.
    public boolean isLoggedIn() {
        return currentUser != null;
    }
}
