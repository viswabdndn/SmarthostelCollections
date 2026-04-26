package model;

public class Admin {

    private String username = "admin";
    private String password = "123";

    public boolean login(String u, String p) {
        return username.equals(u) && password.equals(p);
    }
}