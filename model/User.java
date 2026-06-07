package sistemforumdiskusi_19.model;

// SOLID - Single Responsibility Principle (SRP): Kelas ini memiliki satu tanggung jawab saja, yaitu merepresentasikan dan mengelola data pengguna (User).
public class User {
    // OOP Pilar - Encapsulation: Menggunakan akses modifier `private` pada field agar data sensitif user tidak diakses langsung dari luar kelas.
    private int id;
    private String username;
    private String email;

    // OOP Pilar - Encapsulation: Constructor digunakan untuk menginisialisasi objek User baru dengan aman dan terkontrol.
    public User(String username, String email) {
        this.username = username;
        this.email = email;
    }

    // OOP Pilar - Encapsulation: Overloading Constructor untuk inisialisasi ketika menyertakan ID (misal data diambil dari database).
    public User(int id, String username, String email) {
        this.id = id;
        this.username = username;
        this.email = email;
    }

    // OOP Pilar - Encapsulation (Getter): Method publik untuk membaca nilai ID secara terkontrol.
    public int getId() {
        return id;
    }
    
    // OOP Pilar - Encapsulation (Setter): Method publik untuk menetapkan atau memperbarui nilai ID secara terkontrol.
    public void setId(int id) {
        this.id = id;
    }

    // OOP Pilar - Encapsulation (Getter): Method publik untuk mendapatkan username.
    public String getUsername() {
        return username;
    }

    // OOP Pilar - Encapsulation (Setter): Method publik untuk mengubah username.
    public void setUsername(String username) {
        this.username = username;
    }

    // OOP Pilar - Encapsulation (Getter): Method publik untuk mendapatkan email.
    public String getEmail() {
        return email;
    }

    // OOP Pilar - Encapsulation (Setter): Method publik untuk mengubah email.
    public void setEmail(String email) {
        this.email = email;
    }
}
