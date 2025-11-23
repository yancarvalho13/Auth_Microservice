package code_miners.auth_service.auth_ms.Core.Domain.Entity;

public class User extends BaseEntity{
    private String username;
    private String email;
    private String password;

    public User(){
    }

    public User(String username, String email, String password) {
        this.username = username;
        this.email = email;
        this.password = password;
    }
}
