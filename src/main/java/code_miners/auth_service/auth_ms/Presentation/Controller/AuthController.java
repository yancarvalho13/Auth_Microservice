package code_miners.auth_service.auth_ms.Presentation.Controller;

import code_miners.auth_service.auth_ms.Core.Application.Dto.Auth.LoginRequest;
import code_miners.auth_service.auth_ms.Core.Application.Service.AuthService;

import com.nimbusds.jose.jwk.JWKSet;
import com.nimbusds.jose.jwk.RSAKey;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;
import java.util.Map;

@RestController
@RequestMapping("api/v1")
public class AuthController {
    private final AuthService authService;
    @Value("${spring.jwt.public.key}")
    private RSAPublicKey publicKey;
    @Value("${spring.jwt.private.key}")
    private RSAPrivateKey privateKey;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public ResponseEntity<String> Hello(@RequestBody LoginRequest request){
        try{
             var token = authService.login(request);
             return ResponseEntity.ok(token);
         }catch (Exception e){
             return ResponseEntity.badRequest().body(e.getMessage());
         }
    };


    @PostMapping("/test-professor-role")
    public ResponseEntity<String> testProfessorRole(){
        return ResponseEntity.ok("Hello");
    }

    @PostMapping("/test-admin-role")
    public ResponseEntity<String> testAdminRole(){
        return ResponseEntity.ok("Hello");
    }

    @GetMapping("/.well-know/jwk.json")
    public Map<String, Object> jwks(){
        RSAKey key = new RSAKey.Builder(publicKey)
                .privateKey(privateKey)
                .keyID("my-key")
                .build();

        return new JWKSet(key.toPublicJWK()).toJSONObject();
    }


}
