/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Safira
 */
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/**
 * Abstract class induk Staff, Member, dan GuestMember.
 * Implementasi login(), logout(), dan validatePassword() ada di sini.
 *
 * Password disimpan sebagai hash SHA-256, bukan teks asli, dan tidak ada
 * getter untuk password sehingga tidak bisa ikut tampil di halaman profil.
 */
public abstract class User implements Authenticatable {

    public static final String ROLE_STAFF = "STAFF";
    public static final String ROLE_MEMBER = "MEMBER";
    public static final String ROLE_GUEST = "GUEST";

    private String id;
    private String username;
    private String password; 
    private String email;
    private String fullName; 
    private String phone;    
    private boolean loggedIn; 

    public User(String id, String username, String password, String email) {
        requireText(id, "ID");
        requireText(username, "Username");
        requireText(password, "Password");
        validateEmail(email);
        this.id = id;
        this.username = username.trim();
        this.password = hash(password);
        this.email = email.trim();
    }

    public User(String id, String username, String password, String email, String fullName, String phone) {
        this(id, username, password, email);
        this.fullName = fullName != null ? fullName.trim() : null;
        this.phone = phone != null ? phone.trim() : null;
    }

    protected User(String newId, User source) {
        requireText(newId, "ID");
        this.id = newId;
        this.username = source.username;
        this.password = source.password;
        this.email = source.email;
        this.fullName = source.fullName;
        this.phone = source.phone;
    }

    public String getProfile() {
        return String.format("ID: %s | Username: %s | Email: %s | Role: %s",
                id, username, email, getRole());
    }

    public void updateEmail(String email) {
        validateEmail(email);
        this.email = email.trim();
    }

    /** Abstrak: tiap turunan menentukan role-nya sendiri. */
    public abstract String getRole();

    @Override
    public boolean login() {
        loggedIn = true;
        return true;
    }

    @Override
    public void logout() {
        loggedIn = false;
    }

    @Override
    public boolean validatePassword(String password) {
        return password != null && this.password.equals(hash(password));
    }

    public String getId()       { return id; }
    public String getUsername() { return username; }
    public String getEmail()    { return email; }
    public String getFullName() { return fullName; }
    public String getPhoneNumber() { return phone; }
    public boolean isLoggedIn() { return loggedIn; }

    // ---------- helper privat ----------
    private static void requireText(String value, String label) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(label + " tidak boleh kosong.");
        }
    }

    private static void validateEmail(String email) {
        if (email == null || !email.trim().matches("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$")) {
            throw new IllegalArgumentException("Format email tidak valid.");
        }
    }

    private static String hash(String raw) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] bytes = md.digest(raw.getBytes(StandardCharsets.UTF_8));
            StringBuilder sb = new StringBuilder();
            for (byte b : bytes) {
                sb.append(String.format("%02x", b));
            }
            return sb.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("SHA-256 tidak tersedia.", e);
        }
    }
}