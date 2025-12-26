// Em frontend/src/pages/login.jsx

import React, { useState } from 'react';
import { useNavigate, Link } from 'react-router-dom'; 
import Input from '../components/input.tsx'; 
import Api from '../api.js'; 


export default function Login() {
  const [email, setEmail] = useState('');
  const [senha, setSenha] = useState('');
  const [error, setError] = useState(''); 
  const navigate = useNavigate(); 




// função temporaria de login para "validar" o login sem backend
  async function handleLogin(event) {
    event.preventDefault(); 
    setError(''); 

    const loginSimuladoSucesso = true; 
    
    if (loginSimuladoSucesso) {
      console.log('Login simulado com sucesso. Redirecionando...');
      navigate('/inicio'); 
    } else {
      setError('Simulação: E-mail ou senha inválidos.');
    }
  }







  return (

    <div className="flex min-h-screen bg-[#289FB7]"> 


    {      /* Parte esquerda com logo branca imagem */}  
      <div className="flex-1 flex items-center justify-center p-8">
        <img 
        src="/logo_calouros(1).svg" 
        alt="Nexus Home Logo Branca" 
        className="w-96 md:w-128"
        />
      </div>

      


        {/* Formulário de login parte direita */}
    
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







          <h2 className="text-3xl font-bold text-gray-800 text-center mb-2">Login</h2>







          <label className="block text-sm font-medium text-gray-700 mb-1">E-mail</label>
          <Input
            type="email"
            placeholder="seuemail@exemplo.com"
            value={email}
            onChange={(e) => setEmail(e.target.value)}
          />

          




          <label className="block text-sm font-medium text-gray-700 mt-4 mb-1">Senha</label>
          <Input
            type="password"
            placeholder="Sua senha"
            value={senha}
            onChange={(e) => setSenha(e.target.value)}
          />







          {error && (
            <p className="text-red-500 text-sm text-center mt-4">{error}</p>
          )}





          <button 
            type="submit"
            className="w-full bg-[#289FB7] text-white font-bold py-3 px-4 rounded-lg hover:bg-opacity-90 transition-colors duration-200 mt-8 hover:bg-[#228B9F]"
          >
            Entrar
          </button>

          

        </form>
      </div>
    </div>
  );
}