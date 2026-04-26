public abstract class User {
    protected int id;
    protected String username;
    protected String password;
    protected String name;
    protected String email;

    public User(int id, String username, String password, String name, String email) {
        this.id = id;
        this.username = username;
        this.password = password;
        this.name = name;
        this.email = email;
    }

    // Getters
    public int getId() { return id; }
    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public String getName() { return name; }
    public String getEmail() { return email; }

    // Setters (id and username are NOT editable)
    public void setPassword(String password) { this.password = password; }
    public void setName(String name) { this.name = name; }
    public void setEmail(String email) { this.email = email; }

    @Override
    public String toString() {
        return "ID: " + id + "\n"
                + "Username: " + username + "\n"
                + "Name: " + name + "\n"
                + "Email: " + email + "\n";
    }
}
