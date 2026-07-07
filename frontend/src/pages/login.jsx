import React, { useState } from 'react';
import { useNavigate } from 'react-router-dom';
import api from '../services/api';

export default function Login() {
  const [email, setEmail] = useState('');
  const [password, setPassword] = useState('');
  const [error, setError] = useState('');
  const [loading, setLoading] = useState(false);
  const navigate = useNavigate();

  async function handleLogin(event) {
    event.preventDefault();
    setError('');
    setLoading(true);

    try {
  
      const response = await api.post('/auth/login', { email, password });

      if (response.data && response.data.token) {
        localStorage.setItem('@NexusHome:token', response.data.token);
        navigate('/inicio');
      } else {
        setError('Falha de comunicação: Token não recebido.');
      }
    } catch (err) {
      console.error(err);
      setError(err.response?.data?.message || 'E-mail ou senha inválidos.');
    } finally {
      setLoading(false);
    }
  }

  return (
    <div className="flex min-h-screen bg-[#289FB7]">
      <div className="flex-1 flex items-center justify-center p-8">
        <img
          src="/logo_calouros(1).svg"
          alt="Nexus Home Logo Branca"
          className="w-96 md:w-128"
        />
      </div>

      <div className="flex-1 flex items-center justify-center p-8">
        <form
          className="bg-white p-12 rounded-lg shadow-xl w-full max-w-lg"
          onSubmit={handleLogin}
        >
          <div className="flex justify-center mt-1 mb-8">
            <img
              src="/logo_calouros(2).svg"
              alt="Nexus Home Logo Preta"
              className="w-40 md:w-72 invert"
            />
          </div>

          <h2 className="text-3xl font-bold text-gray-800 text-center mb-2">
            Login
          </h2>

          <label className="block text-sm font-medium text-gray-700 mb-1">E-mail</label>
          <input
            type="email"
            placeholder="seuemail@exemplo.com"
            value={email}
            onChange={(e) => setEmail(e.target.value)}
            required
            className="w-full border border-gray-300 rounded-lg p-3 focus:outline-none focus:ring-2 focus:ring-[#289FB7]"
          />

          <label className="block text-sm font-medium text-gray-700 mt-4 mb-1">Senha</label>
          <input
            type="password"
            placeholder="Sua senha"
            value={password}
            onChange={(e) => setPassword(e.target.value)}
            required
            className="w-full border border-gray-300 rounded-lg p-3 focus:outline-none focus:ring-2 focus:ring-[#289FB7]"
          />

          {error && (
            <p className="text-red-500 text-sm text-center mt-4">{error}</p>
          )}

          <button
            type="submit"
            disabled={loading}
            className="w-full bg-[#289FB7] text-white font-bold py-3 px-4 rounded-lg hover:bg-opacity-90 transition-colors duration-200 mt-8 hover:bg-[#228B9F] disabled:opacity-50"
          >
            {loading ? 'Entrando...' : 'Entrar'}
          </button>
        </form>
      </div>
    </div>
  );
}