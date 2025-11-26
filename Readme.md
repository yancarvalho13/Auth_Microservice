---

## Informações Importantes Antes de Testar a Aplicação

Esta API recebe chamadas do Gateway e é responsável por gerar o token JWT.
Antes de iniciar os testes, siga os passos abaixo.

---

## 1. Subir o Banco de Dados com Docker Compose

Certifique-se de subir o banco configurado para o serviço.
No diretório do projeto, execute:

```
docker compose up -d
```

Isso iniciará o banco necessário para autenticação.

---

## 2. Gerar as Chaves RSA para Assinatura do JWT

As chaves devem ser geradas dentro do diretório:

```
src/main/resources
```

### 2.1 Gerar a chave privada (app.key)

```
openssl genrsa -out app.key 2048
```

### 2.2 Gerar a chave pública (app.pub)

```
openssl rsa -in app.key -pubout -out app.pub
```

---

## 3. Confirmar as Propriedades no application.yml

Exemplo:

```yaml
spring:
  jwt:
    public:
      key: classpath:app.pub
    private:
      key: classpath:app.key
```

---

Com isso, o serviço estará pronto para receber requisições do Gateway e emitir tokens JWT. 