# Sistema de Controle de Eventos

Aplicação Spring Boot para gerenciar eventos: categorias, atividades, blocos de horário e participantes. Inclui seed automático via `import.sql`, H2 em memória e suíte de testes completa.

## Sobre o Projeto
- Domínio: participantes inscrevem-se em atividades; cada atividade pertence a uma categoria e é dividida em blocos de horário.
- Banco: H2 em memória com carga inicial para facilitar testes, demos e desenvolvimento.
- Objetivo: demonstrar modelagem de domínio com JPA/Hibernate, relacionamentos N:1, 1:N e N:N, além de testes em múltiplos níveis.

## Tecnologias Utilizadas
- Java 21 - Linguagem de programação
- Spring Boot 3.5.5 - Framework para desenvolvimento de aplicações Java
- H2 Database - Banco de dados em memória
- Spring Data JPA - Framework para persistência de dados
- Maven - Gerenciador de dependências e build
- JUnit 5 - Framework de testes

## Modelo de Domínio
![Modelo conceitual do sistema de eventos](src/main/resources/modelo_conceitual_sistema_evento.png)
- `Categoria`: descrição; 1:N com `Atividade`.
- `Atividade`: nome, descrição, preço; N:1 com `Categoria`; 1:N com `Bloco`; N:N com `Participante`.
- `Bloco`: início/fim; vinculado a uma `Atividade`.
- `Participante`: nome, email único; pode participar de várias atividades.

## Estrutura do Projeto
```
src/
├── main/
│   ├── java/cursino/guilherme/sistemacontroleeventos/
│   │   ├── SistemaControleEventosApplication.java
│   │   └── entities/
│   └── resources/
│       ├── application.properties
│       └── import.sql
└── test/
	└── java/cursino/guilherme/sistemacontroleeventos/
		├── entities/
		├── repositories/
		└── integration/
```

## Seed de Dados (import.sql)
- Categorias: Curso, Oficina
- Atividades: Curso de HTML (R$ 80), Oficina de GitHub (R$ 50)
- Blocos: 1 bloco para o curso; 2 blocos para a oficina
- Participantes: José, Tiago, Maria, Teresa
- Inscrições: associações pré-configuradas entre atividades e participantes

## Como Executar
### Pré-requisitos
- JDK 21
- Maven 3.9+ (ou Wrapper já incluso)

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

## Testes
- 81 testes cobrindo entidades, repositórios e integrações (seed e relacionamentos).
- Profile `test` usa H2 em memória; tabelas recriadas a cada execução.
- Guia detalhado: [`TESTES.md`](TESTES.md).

## Conceitos Aplicados
- Modelagem de domínio com JPA/Hibernate
- Relacionamentos 1:N, N:1 e N:N
- Seed automatizado via `import.sql`
- Testes de unidade, repositório e integração com JUnit 5

## Autor
**Guilherme Cursino** — [@Guilherme-Cursino](https://github.com/Guilherme-Cursino)
