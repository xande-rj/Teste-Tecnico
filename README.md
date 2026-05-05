# Teste Técnico — FullStack Júnior

---
## O que você vai construir

Um sistema simples de controle financeiro pessoal. O usuário registra receitas e despesas, vê o saldo atual e consulta o histórico de transações.

Nada de autenticação, nada de complexidade desnecessária. O foco é ver como você organiza o código e resolve problemas básicos do dia a dia de desenvolvimento.


A API precisa ter os seguintes endpoints:

Método -	Rota -	O que faz-

GET -	/transactions 	- Lista todas as transações

POST -	/transactions 	- Cria uma nova transação

DELETE- /transactions/:id -	Remove uma transação

GET - /summary - Retorna o saldo (receitas - despesas)

Cada transação deve ter:

    id — gerado pelo back-end
    title — descrição
    amount — valor (positivo = receita, negativo = despesa)
    category — categoria livre (ex: alimentação, salário)
    createdAt — data de criação

Os dados podem ficar em memória, num array mesmo. Banco de dados não é obrigatório.

Valide os campos no POST. Se chegar algo incompleto, retorne um erro com mensagem clara.
Front-end — Next.js + React + TypeScript

A tela principal precisa mostrar:

    Três cards: total de receitas, total de despesas e saldo atual
    Lista ou tabela com as transações cadastradas
    Botão para abrir o formulário de nova transação
    Opção de excluir cada transação

O formulário de cadastro precisa ter:

    Título
    Valor
    Tipo: receita ou despesa
    Categoria

Consuma a API que você criou no back-end.
