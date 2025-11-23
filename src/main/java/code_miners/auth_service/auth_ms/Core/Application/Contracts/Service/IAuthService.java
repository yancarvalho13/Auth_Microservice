package code_miners.auth_service.auth_ms.Core.Application.Contracts.Service;

public interface IAuthService {
    String login(String email, String senha);
}
