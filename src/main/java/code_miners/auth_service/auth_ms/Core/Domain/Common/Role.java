package code_miners.auth_service.auth_ms.Core.Domain.Common;

public enum Role {
    ADMIN (1),
    USER(2);

    private final int code;

    Role(int code){
        this.code = code;
    }

    public int getCode(){
        return code;
    }
}
