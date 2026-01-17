package user;

public abstract class User {
    protected String username;
    protected String password;
    protected String nama;

    public User(String username, String password, String nama) {
        this.username = username;
        this.password = password;
        this.nama = nama;
    }

    public boolean login(String u, String p) {
        return username.equals(u.trim()) &&
                password.equals(p.trim());
    }

    public String getNama() {
        return nama;
    }

    public abstract void tampilMenu();
    public abstract void handleMenu(int menu);
}