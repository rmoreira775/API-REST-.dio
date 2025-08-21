# Como aplicar o patch

## 1) Dependências no `build.gradle`
Abra o `build.gradle` e **adicione** as seções/linhas abaixo onde fizer sentido:

```gradle
plugins {
    id 'org.springframework.boot' version '3.3.1' // mantenha a sua
    id 'io.spring.dependency-management' version '1.1.5'
    id 'java'
}

dependencies {
    implementation 'org.springdoc:springdoc-openapi-starter-webmvc-ui:2.5.0' // Swagger UI
    implementation 'org.flywaydb:flyway-core'

    runtimeOnly 'org.postgresql:postgresql'
    runtimeOnly 'com.h2database:h2'

    testImplementation 'org.springframework.boot:spring-boot-starter-test'
}
```

> Se você já possui parte dessas libs, basta **não duplicar** entradas.

## 2) Arquivos novos
Todos os arquivos contidos no ZIP são **aditivos**. Copie-os para as mesmas pastas no seu projeto.

## 3) Perfis e properties
- Perfil `dev`: usa H2 (memória), cria/valida schema com JPA e também executa migrações do Flyway.
- Perfil `prod`: aponta para Postgres do `docker-compose` (ou outro que você definir por env vars).

## 4) Banco e migrações
Suba o Postgres com:
```bash
docker compose up -d
```
Ajuste usuário/senha/DB em variáveis de ambiente ou edite o `application.yml`.

## 5) Swagger / OpenAPI
Depois de subir a aplicação localmente, acesse:
```
http://localhost:8080/swagger-ui/index.html
```
e confira o grupo `SDW 2023`.

## 6) Tratamento de erros
`GlobalExceptionHandler` converte exceções em respostas JSON com campos consistentes (`timestamp`, `path`, `status`, `error`, `message`, `details`).  
Você pode lançar `ResponseStatusException` ou criar `BusinessException` próprias para aproveitar o handler.

## 7) CI no GitHub
Crie um repositório (ou use seu fork) e faça push com a pasta `.github/workflows`. A pipeline roda:
- Cache Gradle
- `./gradlew build`
- Publica artefatos de relatório (testes).

## 8) Dicas
- Use `SPRING_PROFILES_ACTIVE=prod` no deploy para apontar ao Postgres.
- Ajuste as origins permitidas no `CorsConfig`.
