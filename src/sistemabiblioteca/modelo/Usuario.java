package sistemabiblioteca.modelo;

public class Usuario {

    private int id;
    private String username;
    private String password;
    private boolean estado;

    public Usuario() {
    }

    public Usuario(int id, String username, String password, boolean estado) {
        this.id = id;
        this.username = username;
        this.password = password;
        this.estado = estado;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public boolean isEstado() {
        return estado;
    }

    public void setEstado(boolean estado) {
        this.estado = estado;
    }

    @Override
    public String toString() {
        return "===== Usuario =====\n"
                + "id --> " + id + "\n"
                + "username --> " + username + "\n"
                + "estado --> " + estado + "\n"
                + "====================";
    }

}
