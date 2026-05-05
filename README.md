# Teste Técnico — FullStack Júnior

---
## O que você vai construir

Um sistema simples de controle financeiro pessoal. O usuário registra receitas e despesas, vê o saldo atual e consulta o histórico de transações.

Nada de autenticação, nada de complexidade desnecessária. O foco é ver como você organiza o código e resolve problemas básicos do dia a dia de desenvolvimento.

---

## Tecnologias Utilizadas

### Back-end
- Java 21
- Spring Boot 4.0.6
- Spring Data JPA
- H2 Database (em memória)
- Maven
- Lombok
- Validation (Jakarta Validation)

### Front-end
- React 19
- TypeScript
- Vite
- CSS puro

---

## Como rodar

Siga os passos abaixo para colocar a aplicação em funcionamento localmente.

### Pré-requisitos

- [Java Development Kit (JDK) 21](https://adoptium.net/) ou superior
- [Node.js](https://nodejs.org/) versão 18 ou superior
- [npm](https://www.npmjs.com/) (geralmente vem com o Node.js)
- Git (opcional, para clonar o repositório)

### Passo 1: Clonar o repositório (se ainda não tiver feito)

```bash
git clone <url-do-repositorio>
cd java-12
```

### Passo 2: Configurar e iniciar o Back-end

O back-end é uma aplicação Spring Boot que roda na porta 3333.

```bash
# Acesse a pasta do servidor
cd controle-financeiro-server

# Instale as dependências (se for a primeira vez)
# O Maven Wrapper já está incluído no projeto
./mvnw clean install

# Inicie a aplicação
./mvnw spring-boot:run
```

O back-end estará disponível em: http://localhost:3333

Você pode testar a API diretamente:
- GET http://localhost:3333/transactions (lista transações)
- GET http://localhost:3333/summary (obtém o saldo)
- Acesse o H2 Console em http://localhost:3333/h2-console (JDBC URL: jdbc:h2:mem:testdb)

### Passo 3: Configurar e iniciar o Front-end

O front-end é uma aplicação Vite + React que roda na porta 3000.

```bash
# Em um novo terminal, acesse a pasta do web (a partir da raiz do projeto)
cd controle-financeiro-web

# Instale as dependências
npm install

# Inicie o servidor de desenvolvimento
npm run dev
```

O front-end estará disponível em: http://localhost:3000

### Passo 4: Usar a aplicação

Acesse http://localhost:3000 no seu navegador. Você verá:

1. Três cards mostrando: total de receitas, total de despesas e saldo atual
2. Uma lista vazia de transações (inicialmente)
3. Um botão "+ Nova Transação" para abrir o formulário
4. No formulário, preencha:
   - Título (obrigatório)
   - Valor (obrigatório, positivo)
   - Tipo: Receita ou Despesa
   - Categoria (obrigatória)
5. Clique em "Salvar" para adicionar a transação
6. Use o botão "Excluir" ao lado de cada transação para removê-la

### Observações importantes

- **Dados em memória**: O aplicativo usa um banco de dados H2 em memória, o que significa que todos os dados serão perdidos quando o servidor for reiniciado. Isso está de acordo com os requisitos do teste.
- **Portas**: 
  - Back-end: 3333 (configurado em `controle-financeiro-server/src/main/resources/application.properties`)
  - Front-end: 3000 (configurado em `controle-financeiro-web/vite.config.ts`)
- **CORS**: O back-end está configurado para aceitar requisições de `http://localhost:3000` (veja a anotação `@CrossOrigin` em `transactionController.java`)
- **Validação**: O back-end valida os campos obrigatórios (título, valor, categoria) usando Jakarta Validation. O front-end também tem validação básica de campos obrigatórios.

### Para parar a aplicação

- Back-end: Pressione `Ctrl+C` no terminal onde está rodando `./mvnw spring-boot:run`
- Front-end: Pressione `Ctrl+C` no terminal onde está rodando `npm run dev`

### Testes

O back-end inclui testes unitários para todas as camadas (Controller, Service, Repository). Para executá-los:

```bash
# Na pasta do back-end
./mvnw test
```

O front-end atualmente não inclui testes automatizados, mas você poderia adicionar usando Jest ou Vitest se desejar expandir o projeto.

---
*Instruções atualizadas em: 05/05/2026*