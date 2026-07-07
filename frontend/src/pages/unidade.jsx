import { useEffect, useState } from "react";
import { useNavigate } from "react-router-dom";
import NavBar from "../components/navbar";
import { deleteUnit, listUnits } from "../services/units";
import { adaptUnitResponse } from "../services/adapters";


function UnitBlockList({ titulo, unidades, selecionadoId, setSelecionadoId }) {
  return (
    <div className="flex-1 bg-white rounded-lg shadow-xl p-6 min-h-[300px]">
      <h2 className="text-slate-600 font-bold text-[1.5rem] mb-4 border-b pb-2">
        {titulo} ({unidades.length}) 
      </h2>
      <ul className="space-y-2">
        {unidades.length === 0 ? (
          <p className="text-slate-500 text-center">Nenhum registro.</p>
        ) : (
          unidades.map((u) => (
            <li
              key={u.id}
              onClick={() => setSelecionadoId(u.id)}
              className={`p-3 bg-gray-50 rounded border cursor-pointer ${
                selecionadoId === u.id
                  ? "bg-[#e0f7fa] border-2 border-[#289FB7]"
                  : "hover:bg-gray-100"
              }`}
            >
              <p className="font-semibold">Unidade {u.num} (Rua: {u.street})</p>
              <p className="text-sm text-gray-600">Situação: {u.situation}</p>
              <p className="text-sm text-gray-500">
                Morador: {u.resident ? u.resident.person.name : "-"}
              </p>
            </li>
          ))
        )}
      </ul>
    </div>
  );
}


export default function Unidades() {
  const [selecionadoId, setSelecionadoId] = useState(null);
  const [unidadesBlocoA, setUnidadesBlocoA] = useState([]);
  const [unidadesBlocoB, setUnidadesBlocoB] = useState([]);
  const [unidadesBlocoC, setUnidadesBlocoC] = useState([]);
  const navigate = useNavigate();

  useEffect(() => {
    buscarUnidades();
  }, []);

    function buscarUnidades() {
    listUnits()
      .then((data) => {
        const unidades = (Array.isArray(data) ? data : data?.content || []).map(adaptUnitResponse);
        setUnidadesBlocoA(unidades.filter(u => u.block === "BLOCO_A"));
        setUnidadesBlocoB(unidades.filter(u => u.block === "BLOCO_B"));
        setUnidadesBlocoC(unidades.filter(u => u.block === "BLOCO_C"));
      })
      .catch((err) => console.error("Erro ao buscar unidades:", err));
  }

  function handleExcluir() {
    if (!selecionadoId) {
      alert("Selecione uma unidade para excluir.");
      return;
    }
    if (window.confirm(`Excluir a unidade selecionada (ID: ${selecionadoId})?`)) {
     
      deleteUnit(selecionadoId)
        .then(() => {
          alert("Unidade excluída com sucesso!");
          setSelecionadoId(null);
          buscarUnidades();
        })
        .catch(() => alert("Erro ao excluir unidade."));
    }
  }

  
  function handleEditar() {
    if (!selecionadoId) {
      alert("Selecione uma unidade para editar.");
      return;
    }
    navigate(`/unidade/editar/${selecionadoId}`);
  }

  function handleAdicionar() {
    navigate("/unidade/cadastro");
  }

  function handleVerDetalhes() {
    if (!selecionadoId) {
      alert("Selecione uma unidade para ver os detalhes.");
      return;
    }
    navigate(`/unidade/detalhes/${selecionadoId}`);
  }

  return (
    <div className="h-screen w-full flex flex-col bg-[#f1fdff]">
      <NavBar />
      <div className="flex-1 flex flex-col items-center justify-start p-10 w-full">
        
        <div className="bg-white w-full max-w-7xl rounded-lg shadow-xl p-6 mb-8">
          <div className="flex justify-between items-center">
            <h1 className="text-slate-600 font-bold text-[1.8rem]">
              Unidades / Lotes
            </h1>
            <div className="flex gap-4">
              <button onClick={handleAdicionar} className="h-10 w-32 bg-green-500 rounded-lg text-white font-bold hover:bg-green-600">
                Adicionar
              </button>
              <button onClick={handleEditar} disabled={!selecionadoId} className={`h-10 w-32 bg-yellow-400 rounded-lg text-white font-bold hover:bg-yellow-500 ${!selecionadoId && "opacity-50 cursor-not-allowed"}`}>
                Editar
              </button>
              <button onClick={handleVerDetalhes} disabled={!selecionadoId} className={`h-10 w-32 bg-blue-500 rounded-lg text-white font-bold hover:bg-blue-600 ${!selecionadoId && "opacity-50 cursor-not-allowed"}`}>
                Ver Detalhes
              </button>
              <button onClick={handleExcluir} disabled={!selecionadoId} className={`h-10 w-32 bg-red-500 rounded-lg text-white font-bold hover:bg-red-600 ${!selecionadoId && "opacity-50 cursor-not-allowed"}`}>
                Excluir
              </button>
            </div>
          </div>
        </div>

       
        <div className="w-full max-w-7xl flex flex-col lg:flex-row gap-8">
          <UnitBlockList
            titulo="Bloco A"
            unidades={unidadesBlocoA}
            selecionadoId={selecionadoId}
            setSelecionadoId={setSelecionadoId}
          />
          <UnitBlockList
            titulo="Bloco B"
            unidades={unidadesBlocoB}
            selecionadoId={selecionadoId}
            setSelecionadoId={setSelecionadoId}
          />
          <UnitBlockList
            titulo="Bloco C"
            unidades={unidadesBlocoC}
            selecionadoId={selecionadoId}
            setSelecionadoId={setSelecionadoId}
          />
        </div>
      </div>
    </div>
  );
}
