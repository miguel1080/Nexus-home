

import { useEffect, useState } from "react";
import { useNavigate, useParams } from "react-router-dom";
import NavBar from "../components/navbar";
import Api from "../api";


function DetalheLinha({ label, valor }) {
  return (
    <div className="mb-4">
      <p className="text-sm font-medium text-gray-500">{label}</p>
      <p className="text-lg text-gray-900">{valor || "Não informado"}</p>
    </div>
  );
}


function formatarData(dataString) {
  if (!dataString) return "Não informada";
  const data = dataString.split("T")[0].split('-');
  return `${data[2]}/${data[1]}/${data[0]}`;
}


export default function DetalhesTitulo() {
  const [titulo, setTitulo] = useState(null);
  const navigate = useNavigate();
  const { id } = useParams(); 

  
  useEffect(() => {
   
    Api.get(`/titles/${id}`)
      .then((res) => {
        setTitulo(res.data);
      })
      .catch((err) => {
        console.error("Erro ao buscar detalhes do título:", err);
        alert("Não foi possível carregar os detalhes.");
        navigate("/titulos");
      });
  }, [id, navigate]);


  if (!titulo) {
    return (
      <div className="h-screen w-full flex flex-col bg-[#f1fdff]">
        <NavBar />
        <div className="flex-1 flex justify-center items-center">
          <p className="text-lg">Carregando detalhes...</p>
        </div>
      </div>
    );
  }


  const valorFormatado = new Intl.NumberFormat('pt-BR', {
        style: 'currency',
        currency: 'BRL'
    }).format(titulo.value || 0);


  return (
    <div className="h-screen w-full flex flex-col bg-[#f1fdff]">
      <NavBar />
      <div className="flex-1 flex justify-center items-start p-10">
        <div className="bg-white w-full max-w-2xl rounded-lg shadow-xl p-10 flex flex-col">
          <h1 className="text-slate-600 font-bold text-[1.8rem] mb-8 border-b pb-4">
            Detalhes do Título
          </h1>

       
          <DetalheLinha label="Descrição" valor={titulo.description} />
          <div className="grid grid-cols-2 gap-6">
            <DetalheLinha label="Valor" valor={valorFormatado} />
            <DetalheLinha label="Data de Vencimento" valor={formatarData(titulo.vality)} />
          </div>
          <div className="grid grid-cols-2 gap-6">
            <DetalheLinha label="Situação" valor={titulo.situation} />
            <DetalheLinha label="Tipo" valor={titulo.type} />
          </div>
         
          <div className="flex justify-end gap-4 mt-8">
            <button
              type="button"
              onClick={() => navigate("/titulos")}
              className="h-10 w-40 bg-gray-400 rounded-lg text-white font-bold cursor-pointer hover:bg-gray-500"
            >
              Voltar
            </button>
          </div>
        </div>
      </div>
    </div>
  );
}