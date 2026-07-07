import { useEffect, useState } from "react";
import { useNavigate } from "react-router-dom";
import NavBar from "../components/navbar";
import { deleteTitle, listTitles } from "../services/titles";
import { formatCurrency, formatDateBR } from "../utils/format";
import { adaptTitleResponse } from "../services/adapters";

export default function Titulos() {
  const [titulos, setTitulos] = useState([]);
  const [selecionadoId, setSelecionadoId] = useState(null);
  const navigate = useNavigate();

  useEffect(() => {
    buscarTitulos();
  }, []);

  function buscarTitulos() {
    listTitles()
      .then((data) => {
        const lista = Array.isArray(data) ? data : data?.content || [];
        setTitulos(lista.map(adaptTitleResponse));
      })
      .catch((err) => console.error("Erro ao buscar títulos:", err));
  }

  function handleExcluir() {
    if (!selecionadoId) {
      alert("Selecione um título para excluir.");
      return;
    }
    const tituloSelecionado = titulos.find((t) => t.id === selecionadoId);
    if (window.confirm(`Excluir o título '${tituloSelecionado?.description}'?`)) {
      
      deleteTitle(selecionadoId)
        .then(() => {
          alert("Título excluído com sucesso!");
          setSelecionadoId(null);
          buscarTitulos();
        })
        .catch(() => alert("Erro ao excluir título."));
    }
  }

  function handleEditar() {
    if (!selecionadoId) {
      alert("Selecione um título para editar.");
      return;
    }
    navigate(`/editar-titulo/${selecionadoId}`);
  }

 
  function handleVerDetalhes() {
    if (!selecionadoId) {
      alert("Selecione um título para ver os detalhes.");
      return;
    }
   
    navigate(`/titulo/detalhes/${selecionadoId}`);
  }
  
  
  return (
    <div className="min-h-screen w-full flex flex-col bg-[#f1fdff]">
      <NavBar />
      <div className="flex-1 flex flex-col items-center justify-start p-10 w-full">
        <div className="bg-white w-full max-w-5xl rounded-lg shadow-xl p-10 mb-10">
          <div className="flex justify-between items-center mb-6">
            <h1 className="text-slate-600 font-bold text-[1.8rem]">
              Títulos Financeiros
            </h1>
            <div className="flex gap-4">
              <button
                onClick={() => navigate("/cadastro-titulo")}
                className="h-10 w-32 bg-green-500 rounded-lg text-white font-bold hover:bg-green-600"
              >
                Adicionar
              </button>

             
              <button
                onClick={handleEditar}
                disabled={!selecionadoId}
                className={`h-10 w-32 bg-yellow-400 rounded-lg text-white font-bold hover:bg-yellow-500 ${
                  !selecionadoId && "opacity-50 cursor-not-allowed"
                }`}
              >
                Editar
              </button>

             
              <button
                onClick={handleVerDetalhes}
                disabled={!selecionadoId}
                className={`h-10 w-32 bg-blue-500 rounded-lg text-white font-bold hover:bg-blue-600 ${
                  !selecionadoId && "opacity-50 cursor-not-allowed"
                }`}
              >
                Ver Detalhes
              </button>

              <button
                onClick={handleExcluir}
                disabled={!selecionadoId}
                className={`h-10 w-32 bg-red-500 rounded-lg text-white font-bold hover:bg-red-600 ${
                  !selecionadoId && "opacity-50 cursor-not-allowed"
                }`}
              >
                Excluir
              </button>
            </div>
          </div>

          {titulos.length === 0 ? (
            <p className="text-gray-500 text-center">
              Nenhum título cadastrado até o momento.
            </p>
          ) : (
            <div className="overflow-x-auto">
              <table className="w-full border-collapse">
                <thead>
                  <tr className="bg-[#289FB7] text-white">
                    <th className="p-3 text-left">Descrição</th>
                    <th className="p-3 text-left">Valor</th>
                    <th className="p-3 text-left">Vencimento</th>
                    <th className="p-3 text-left">Situação</th>
                    <th className="p-3 text-left">Tipo</th>
                  </tr>
                </thead>
                <tbody>
                  {titulos.map((t) => (
                    <tr
                      key={t.id}
                      onClick={() => setSelecionadoId(t.id)}
                      className={`border-b cursor-pointer ${
                        selecionadoId === t.id ? "bg-[#e0f7fa]" : "hover:bg-[#f8f8f8]"
                      }`}
                    >
                      <td className="p-3">{t.description}</td>
                      <td className="p-3">{formatCurrency(t.value)}</td>

                      <td className="p-3">{formatDateBR(t.vality)}</td>
                      <td className="p-3">{t.situation}</td>
                      <td className="p-3">{t.type}</td>
                    </tr>
                  ))}
                </tbody>
              </table>
            </div>
          )}
        </div>
      </div>
    </div>
  );
}
