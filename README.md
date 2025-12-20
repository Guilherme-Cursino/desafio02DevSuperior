# Sistema de Controle de Eventos

[![Java](https://img.shields.io/badge/Java-21-orange.svg)](https://www.oracle.com/java/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.5.x-brightgreen.svg)](https://spring.io/projects/spring-boot)
[![Maven](https://img.shields.io/badge/Maven-4.0.0-blue.svg)](https://maven.apache.org/)

Aplicação Spring Boot para gerenciar eventos: categorias, atividades, blocos de horário e participantes. Inclui seed automático via `import.sql`, H2 em memória e suíte de testes completa.

## 📋 Sobre o Projeto
- Domínio: participantes inscrevem-se em atividades; cada atividade pertence a uma categoria e é dividida em blocos de horário.
- Banco: H2 em memória com carga inicial para facilitar testes, demos e desenvolvimento.
- Objetivo: demonstrar modelagem de domínio com JPA/Hibernate, relacionamentos N:1, 1:N e N:N, além de testes em múltiplos níveis.

## 🛠️ Tecnologias Utilizadas
- Java 21
- Spring Boot 3.5.x, Spring Data JPA
- H2 Database (memória)
- Maven Wrapper
- JUnit 5

## 📦 Modelo de Domínio
- `Categoria`: descrição; 1:N com `Atividade`.
- `Atividade`: nome, descrição, preço; N:1 com `Categoria`; 1:N com `Bloco`; N:N com `Participante`.
- `Bloco`: início/fim; vinculado a uma `Atividade`.
- `Participante`: nome, email único; pode participar de várias atividades.

## 📁 Estrutura do Projeto
```
src/
├── main/
│   ├── java/cursino/guilherme/desafio02devsuperior/
│   │   ├── Desafio02DevSuperiorApplication.java
│   │   └── entities/
│   └── resources/
│       ├── application.properties
│       └── import.sql
└── test/
	└── java/cursino/guilherme/desafio02devsuperior/
		├── entities/
		├── repositories/
		└── integration/
```

## 🔧 Seed de Dados (import.sql)
- Categorias: Curso, Oficina
- Atividades: Curso de HTML (R$ 80), Oficina de GitHub (R$ 50)
- Blocos: 1 bloco para o curso; 2 blocos para a oficina
- Participantes: José, Tiago, Maria, Teresa
- Inscrições: associações pré-configuradas entre atividades e participantes

## 🚀 Como Executar
### Pré-requisitos
- JDK 21
- Maven Wrapper já incluso (ou Maven 3.9+)

### Passos
```bash
# Rodar a aplicação (perfil padrão)
./mvnw spring-boot:run

# Rodar toda a suíte de testes
./mvnw test

# Gerar o JAR
./mvnw clean package
```

H2 Console (perfil default): `http://localhost:8080/h2-console`
- JDBC URL: `jdbc:h2:mem:testdb`
- Usuário: `sa`
- Senha: (em branco)

## 🧪 Testes
- 81 testes cobrindo entidades, repositórios e integrações (seed e relacionamentos).
- Profile `test` usa H2 em memória; tabelas recriadas a cada execução.
- Guia detalhado: `TESTS.md`.

## 📝 Conceitos Aplicados
- Modelagem de domínio com JPA/Hibernate
- Relacionamentos 1:N, N:1 e N:N
- Seed automatizado via `import.sql`
- Testes de unidade, repositório e integração com JUnit 5

## 👤 Autor
**Guilherme Cursino** — [@Guilherme-Cursino](https://github.com/Guilherme-Cursino)

## 📄 Licença
Projeto desenvolvido no treinamento Java Spring Professional da DevSuperior.
