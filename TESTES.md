# Test Guide

Este projeto possui 81 testes automatizados cobrindo entidades, repositórios e integrações. Todos usam H2 em memória com o profile `test` e não exigem dependências externas.

## Como executar

```bash
# Rodar toda a suíte
./mvnw test

# Rodar testes ignorando os de integração (exemplo)
./mvnw -Dtest='*Test' test
```

## O que é coberto
- **Entidades** (`entities/*Test`): construtores, getters/setters, imutabilidade de coleções expostas e relacionamentos diretos.
- **Repositórios** (`repositories/*Test`): CRUD básico, consultas por ID/email, constraints (unicidade de email) e carregamento de relacionamentos.
- **Integração** (`integration/*Test`): seed de dados via `import.sql`, contagem de registros, vínculos bidirecionais (categoria-atividade, atividade-bloco, atividade-participante, participante-atividade) e consistência temporal dos blocos.

## Ambientes e perfis
- **test**: padrão nos testes, H2 em memória (`jdbc:h2:mem:testdb`, usuário `sa`, senha em branco). As tabelas são recriadas a cada execução e populadas via `import.sql`.

## Dicas e troubleshooting
- Falhas de LazyInitialization normalmente indicam falta de contexto transacional; os testes de integração já usam `@Transactional`.
- Se o H2 console for necessário durante testes manuais, use `http://localhost:8080/h2-console` com a mesma URL de conexão.
- Para builds rápidos sem testes: `./mvnw -DskipTests package`.
