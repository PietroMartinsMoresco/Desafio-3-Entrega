# 🌍 Travel Agency API — Spring Boot + PostgreSQL + Spring Security

API REST para agência de viagens com autenticação JWT, autorização por perfil e persistência em banco de dados PostgreSQL.

---

## 🏗️ Arquitetura do Projeto

```
src/main/java/com/agencia/viagens/
├── TravelAgencyApplication.java        ← Classe principal
├── config/
│   ├── SecurityConfig.java             ← Configuração do Spring Security + JWT
│   ├── GlobalExceptionHandler.java     ← Tratamento global de erros
│   └── DataInitializer.java            ← Carga inicial de dados (usuários padrão)
├── security/
│   ├── JwtUtil.java                    ← Geração e validação de tokens JWT
│   └── JwtAuthFilter.java              ← Filtro de autenticação JWT
├── entity/
│   ├── Usuario.java                    ← Entidade + UserDetails (Spring Security)
│   ├── Perfil.java                     ← Enum de perfis de acesso
│   ├── Destino.java                    ← Entidade destino turístico
│   ├── Hotel.java                      ← Entidade hotel
│   ├── PacoteViagem.java               ← Entidade pacote de viagem
│   └── AtividadeTuristica.java         ← Entidade atividade turística
├── repository/
│   ├── UsuarioRepository.java          ← Spring Data JPA
│   ├── DestinoRepository.java
│   ├── HotelRepository.java
│   ├── PacoteViagemRepository.java     ← Inclui queries JPQL customizadas
│   └── AtividadeTuristicaRepository.java
├── service/
│   ├── AuthService.java                ← Lógica de autenticação
│   ├── UsuarioService.java             ← UserDetailsService (Spring Security)
│   ├── DestinoService.java
│   ├── HotelService.java
│   ├── PacoteViagemService.java
│   └── AtividadeTuristicaService.java
├── controller/
│   ├── AuthController.java             ← POST /api/auth/login
│   ├── UsuarioController.java
│   ├── DestinoController.java
│   ├── HotelController.java
│   ├── PacoteViagemController.java
│   └── AtividadeTuristicaController.java
└── dto/
    ├── LoginRequestDTO.java / LoginResponseDTO.java
    ├── UsuarioRequestDTO.java / UsuarioResponseDTO.java
    ├── DestinoDTO.java
    ├── HotelDTO.java
    ├── PacoteViagemDTO.java
    └── AtividadeTuristicaDTO.java
```

---

## ⚙️ Configuração

### 1. Pré-requisitos
- Java 17+
- Maven 3.8+
- PostgreSQL 14+

### 2. Criar o banco de dados
```sql
CREATE DATABASE agencia_viagens;
```

### 3. Configurar `application.properties`
```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/agencia_viagens
spring.datasource.username=postgres
spring.datasource.password=SUA_SENHA
```

### 4. Executar
```bash
mvn spring-boot:run
```

As tabelas são criadas automaticamente pelo Hibernate (`ddl-auto=update`).

---

## 👥 Usuários padrão (criados na inicialização)

| Email | Senha | Perfil |
|-------|-------|--------|
| admin@agencia.com | admin123 | ROLE_ADMIN |
| funcionario@agencia.com | func123 | ROLE_FUNCIONARIO |
| cliente@agencia.com | cliente123 | ROLE_CLIENTE |

---

## 🔐 Fluxo de Autenticação

```
1. POST /api/auth/login → recebe JWT
2. Usar JWT no header: Authorization: Bearer <token>
3. Spring Security valida o token em cada requisição
```

---

## 📋 Tabela de Permissões por Perfil

| Endpoint | Método | CLIENTE | FUNCIONARIO | ADMIN |
|----------|--------|---------|-------------|-------|
| /api/auth/login | POST | ✅ | ✅ | ✅ |
| /api/destinos | GET | ✅ | ✅ | ✅ |
| /api/destinos | POST | ❌ | ✅ | ✅ |
| /api/destinos/{id} | PUT | ❌ | ✅ | ✅ |
| /api/destinos/{id} | DELETE | ❌ | ❌ | ✅ |
| /api/hoteis | GET | ✅ | ✅ | ✅ |
| /api/hoteis | POST | ❌ | ✅ | ✅ |
| /api/hoteis/{id} | DELETE | ❌ | ❌ | ✅ |
| /api/pacotes | GET | ✅ | ✅ | ✅ |
| /api/pacotes | POST | ❌ | ✅ | ✅ |
| /api/atividades | GET | ✅ | ✅ | ✅ |
| /api/atividades | POST | ❌ | ✅ | ✅ |
| /api/usuarios/** | ALL | ❌ | ❌ | ✅ |

---

## 🧪 Exemplos de Requisição (cURL)

### Login
```bash
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"email": "admin@agencia.com", "senha": "admin123"}'
```

### Listar Destinos (público)
```bash
curl http://localhost:8080/api/destinos
```

### Criar Destino (requer FUNCIONARIO ou ADMIN)
```bash
curl -X POST http://localhost:8080/api/destinos \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer SEU_TOKEN_JWT" \
  -d '{
    "nome": "Paris",
    "pais": "França",
    "descricao": "Cidade Luz, capital da França",
    "temperaturaMedia": 15.0
  }'
```

### Criar Usuário (requer ADMIN)
```bash
curl -X POST http://localhost:8080/api/usuarios \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer SEU_TOKEN_JWT" \
  -d '{
    "nome": "Novo Funcionário",
    "email": "novo@agencia.com",
    "senha": "senha123",
    "perfil": "ROLE_FUNCIONARIO"
  }'
```

---

## 🔑 Tecnologias Utilizadas

| Tecnologia | Versão | Finalidade |
|------------|--------|------------|
| Spring Boot | 3.2.0 | Framework principal |
| Spring Data JPA | 3.2.0 | Integração com banco de dados |
| Spring Security | 3.2.0 | Autenticação e autorização |
| PostgreSQL | 14+ | Banco de dados relacional |
| JWT (jjwt) | 0.11.5 | Tokens de autenticação stateless |
| Lombok | - | Redução de boilerplate |
| Hibernate | 6.x | ORM / mapeamento objeto-relacional |

---

## ✅ Critérios do Desafio Atendidos

- [x] **Spring Data JPA** integrado com todas as entidades
- [x] **application.properties** configurado corretamente para PostgreSQL
- [x] **Entidades** implementadas com mapeamentos JPA corretos
- [x] **Repositories** implementados com queries customizadas
- [x] **Spring Security** configurado com filtro JWT
- [x] **Permissões de acesso** configuradas por perfil (CLIENTE/FUNCIONARIO/ADMIN)
- [x] **Autenticação via banco de dados** com `UserDetailsService`
