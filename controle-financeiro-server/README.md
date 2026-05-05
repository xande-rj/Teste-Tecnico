Teste Técnico — FullStack Júnior

Prazo: 7 dias a partir do recebimento deste documento.
O que você vai construir

Um sistema simples de controle financeiro pessoal. O usuário registra receitas e despesas, vê o saldo atual e consulta o histórico de transações.

Nada de autenticação, nada de complexidade desnecessária. O foco é ver como você organiza o código e resolve problemas básicos do dia a dia de desenvolvimento.
Back-end — Node.js + Express + TypeScript

A API precisa ter os seguintes endpoints:
Método 	Rota 	O que faz
GET 	/transactions 	Lista todas as transações
POST 	/transactions 	Cria uma nova transação
DELETE 	/transactions/:id 	Remove uma transação
GET 	/summary 	Retorna o saldo (receitas - despesas)

Cada transação deve ter:

    id — gerado pelo back-end
    title — descrição
    amount — valor (positivo = receita, negativo = despesa)
    category — categoria livre (ex: alimentação, salário)
    createdAt — data de criação

Os dados podem ficar em memória, num array mesmo. Banco de dados não é obrigatório.

Valide os campos no POST. Se chegar algo incompleto, retorne um erro com mensagem clara.

Não é obrigatório, mas conta

    Filtro por tipo ou categoria
    Persistência com banco de dados (SQLite já resolve)
    Testes (Jest ou Vitest)
    Interface responsiva
