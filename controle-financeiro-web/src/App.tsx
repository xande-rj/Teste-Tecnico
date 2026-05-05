import { useState, useEffect } from 'react'
import './App.css'

interface Transaction {
  id: number
  title: string
  amount: number
  type: 'INCOME' | 'EXPENSE'
  category: string
  createAt: string
}
interface Summary{
    balance: number
    }

function App() {
  const [transactions, setTransactions] = useState<Transaction[]>([])
  const [summary, setSummary] = useState<Summary>()
  const [formVisible, setFormVisible] = useState(false)
  const [newTransaction, setNewTransaction] = useState<Omit<Transaction, 'id'>>({
    title: '',
    amount: 0,
    type: 'INCOME',
    category: ''
  })
  const [error, setError] = useState<string | null>(null)
  const [loading, setLoading] = useState(false)

  // Fetch transactions from API
  useEffect(() => {
    fetchTransactions()
    fetchSummary()
  }, [])

  const fetchTransactions = async () => {
    setLoading(true)
    try {
      const response = await fetch('http://localhost:3333/transactions')
      if (!response.ok) {
        throw new Error('Failed to fetch transactions')
      }
      const data: Transaction[] = await response.json()
      setTransactions(data)

    } catch (err) {
      setError(err instanceof Error ? err.message : 'An error occurred')
    } finally {
      setLoading(false)
    }
  }

const fetchSummary = async () => {
    setLoading(true)
    try {
      const response = await fetch('http://localhost:3333/summary')
      if (!response.ok) {
        throw new Error('Failed to fetch summary')
      }
      const data: Summary = await response.json()
      setSummary(data)
    } catch (err) {
      setError(err instanceof Error ? err.message : 'An error occurred')
    } finally {
      setLoading(false)
    }
  }

  // Handle form input change
  const handleInputChange = (e: React.ChangeEvent<HTMLInputElement | HTMLSelectElement>) => {
    const { name, value, type } = e.target
    setNewTransaction(prev => ({
      ...prev,
      [name]: type === 'number' ? parseFloat(value) : value
    }))
  }

  // Handle form submission
  const handleSubmit = async (e: React.FormEvent) => {
    e.preventDefault()
    setLoading(true)
      const formattedTransaction = {
          ...newTransaction,
          amount:
            newTransaction.type === 'EXPENSE'
              ? -Math.abs(newTransaction.amount)
              : Math.abs(newTransaction.amount)
        }
    try {
      const response = await fetch('http://localhost:3333/transactions', {
        method: 'POST',
        headers: {
          'Content-Type': 'application/json'
        },
        body: JSON.stringify(formattedTransaction)
      })

      if (!response.ok) {
        throw new Error('Failed to create transaction')
      }

      const createdTransaction: Transaction = await response.json()
      setTransactions(prev => [...prev, createdTransaction])
      setNewTransaction({
        title: '',
        amount: 0,
        type: 'INCOME',
        category: ''
      })
  fetchSummary()
      setFormVisible(false)
    } catch (err) {
      setError(err instanceof Error ? err.message : 'An error occurred')
    } finally {
      setLoading(false)
    }
  }

  // Handle delete transaction
  const handleDelete = async (id: number) => {
    if (!window.confirm('Are you sure you want to delete this transaction?')) {
      return
    }

    try {
      const response = await fetch(`http://localhost:3333/transactions/${id}`, {
        method: 'DELETE'
      })

      if (!response.ok) {
        throw new Error('Failed to delete transaction')
      }
  fetchSummary()
      setTransactions(prev => prev.filter(t => t.id !== id))
    } catch (err) {
      setError(err instanceof Error ? err.message : 'An error occurred')
    }
  }

  // Calculate totals
  const totalIncome = transactions
    .filter(t => t.type === 'RECEITA')
    .reduce((sum, t) => sum + t.amount, 0)

  const totalExpense = transactions
    .filter(t => t.type === 'DESPESA')
    .reduce((sum, t) => sum + t.amount, 0)


  return (
    <div className="app">
      <header className="app-header">
        <h1>Controle Financeiro</h1>
        <button
          className="btn-add"
          onClick={() => setFormVisible(true)}
        >
          + Nova Transação
        </button>
      </header>
      {/* Error Message */}
      {error && <div className="error-message">{error}</div>}

      {/* Summary Cards */}
      <div className="summary-cards">
        <div className="card income-card">
          <h3>Total de Receitas</h3>
          <p className="amount">R$ {totalIncome.toFixed(2)}</p>
        </div>
        <div className="card expense-card">
          <h3>Total de Despesas</h3>
          <p className="amount">R$ {totalExpense.toFixed(2)}</p>
        </div>
        <div className="card balance-card">
          <h3>Saldo Atual</h3>
          <p className="amount">
            {summary?.balance !== undefined
              ? `${summary.balance >= 0 ? 'R$ ' : '- R$ '}${Math.abs(summary.balance).toFixed(2)}`
              : 'Carregando...'}
          </p>
        </div>
      </div>

      {/* Transactions Table */}
      <section className="transactions-section">
        <h2>Transações</h2>
        {loading ? (
          <p>Carregando transações...</p>
        ) : transactions.length === 0 ? (
          <p>Nenhuma transação cadastrada.</p>
        ) : (
          <table className="transactions-table">
            <thead>
              <tr>
                <th>Titulo</th>
                <th>Valor</th>
                <th>Tipo</th>
                <th>Categoria</th>
                <th>Ações</th>
              </tr>
            </thead>
            <tbody>
              {transactions.map(transaction => (
                <tr key={transaction.id}>
                  <td>{transaction.title}</td>

                  <td className={transaction.type === 'RECEITA' ? 'RECEITA' : 'expense'}>
                    R$ {transaction.amount.toFixed(2)}
                  </td>

                  <td>{transaction.type === 'RECEITA' ? 'Receita' : 'Despesa'}</td>
                  <td>{transaction.category}</td>
                  <td>
                    <button
                      className="btn-delete"
                      onClick={() => handleDelete(transaction.id)}
                    >
                      Excluir
                    </button>
                  </td>
                </tr>
              ))}
            </tbody>
          </table>
        )}
      </section>

      {/* Add Transaction Form (Modal) */}
      {formVisible && (
        <div className="modal-overlay" onClick={(e) => {
          if (e.target === e.currentTarget) setFormVisible(false)
        }}>
          <div className="modal-content">
            <h2>Nova Transação</h2>
            <form onSubmit={handleSubmit}>
              <div className="form-group">
                <label htmlFor="title">Título:</label>
                <input
                  type="text"
                  id="title"
                  name="title"
                  value={newTransaction.title}
                  onChange={handleInputChange}
                  required
                />
              </div>

              <div className="form-group">
                <label htmlFor="amount">Valor (R$):</label>
                <input
                  type="number"
                  id="amount"
                  name="amount"
                  value={newTransaction.amount}
                  onChange={handleInputChange}
                  step="0.01"
                  min="0"
                  required
                />

              </div>

              <div className="form-group">
                <label htmlFor="type">Tipo:</label>
                <select
                  id="type"
                  name="type"
                  value={newTransaction.type}
                  onChange={handleInputChange}
                >
                  <option value="INCOME">Receita</option>
                  <option value="EXPENSE">Despesa</option>
                </select>
              </div>

              <div className="form-group">
                <label htmlFor="category">Categoria:</label>
                <input
                  type="text"
                  id="category"
                  name="category"
                  value={newTransaction.category}
                  onChange={handleInputChange}
                  required
                />
              </div>

              <div className="form-actions">
                <button
                  type="button"
                  onClick={() => setFormVisible(false)}
                  className="btn-cancel"
                >
                  Cancelar
                </button>
                <button
                  type="submit"
                  disabled={loading}
                  className="btn-submit"

                >
                  {loading ? 'Salvando...' : 'Salvar'}
                </button>
              </div>
            </form>
          </div>
        </div>
      )}
    </div>
  )
}

export default App