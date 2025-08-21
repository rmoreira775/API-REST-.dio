# Melhorias propostas para `santander-dev-week-2023-api`

Este pacote **não substitui** o projeto original — é um _overlay_ com arquivos novos e notas de patch para você mesclar no seu fork/clone.  
Objetivos principais:
- **Qualidade**: padronização (.editorconfig), tratamento global de erros, CORS, perfis e propriedades.
- **Observabilidade & DX**: OpenAPI (springdoc) configurado, exemplos, e documentação.
- **Infra de Dev**: `docker-compose` com Postgres, Flyway com migração inicial.
- **Confiabilidade**: pipeline CI GitHub Actions (build, testes, análise básica).
- **Segurança/robustez**: respostas de erro consistentes e sanitização de CORS.
  
> Alvo: Java 17 + Spring Boot 3 + Gradle, preservando a estrutura do repo.

## Conteúdo do ZIP
- `.editorconfig`: padroniza indentação, fim de linha, charset.
- `.github/workflows/ci.yml`: pipeline CI (build/test/verify) com cache do Gradle.
- `docker-compose.yml`: Postgres pronto, com variáveis padrão e volume.
- `src/main/resources/application.yml`: perfis `dev` (H2) e `prod` (Postgres).  
- `src/main/resources/db/migration/V1__init.sql`: migração inicial (tabelas mínimas).
- `src/main/java/com/dio/sdw2023/config/OpenApiConfig.java`: metadados e agrupamento do Swagger UI.
- `src/main/java/com/dio/sdw2023/config/CorsConfig.java`: CORS restrito por perfil.
- `src/main/java/com/dio/sdw2023/exception/ApiError.java` e `GlobalExceptionHandler.java`: tratamento de erros consistente (RFC7807-like).
- `docs/PATCH-APPLY.md`: como aplicar as mudanças e ajustar `build.gradle`.

## Como aplicar rapidamente
1. Extraia o ZIP na raiz do seu clone do repositório.
2. Mescle as dependências recomendadas na seção “Patch no build.gradle” (em `docs/PATCH-APPLY.md`).
3. Suba containers (opcional): `docker compose up -d`.
4. Rode a app com perfil _dev_ (H2): `./gradlew bootRun --args='--spring.profiles.active=dev'`.
5. Acesse Swagger UI: `http://localhost:8080/swagger-ui/index.html`.

## Observações
- Os pacotes Java usam `com.dio.sdw2023`. Se seu projeto usa outro pacote base, ajuste o `package` dos arquivos adicionados.
- O script de migração (`V1__init.sql`) é **mínimo** para demonstrar Flyway; adapte para o seu modelo real.
- CORS permite `http://localhost:4200` e `http://localhost:8081` em `dev`. Ajuste conforme seu frontend.
