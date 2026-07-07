
import { useEffect, useState } from "react";
import { useNavigate, useParams } from "react-router-dom";
import NavBar from "../components/navbar";
import { getOccurrence } from "../services/occurrences";
import { formatDateBR } from "../utils/format";
import { adaptOccurrenceResponse } from "../services/adapters";


function DetalheLinha({ label, valor }) {
  return (
    <div className="mb-4">
      <p className="text-sm font-medium text-gray-500">{label}</p>
      <p className="text-lg text-gray-900">{valor || "Não informado"}</p>
    </div>
  );
}


export default function DetalhesOcorrencia() {
  
  const [ocorrencia, setOcorrencia] = useState(null);
  const navigate = useNavigate();
  const { id } = useParams(); 


  useEffect(() => {
    getOccurrence(id)
      .then((data) => {
        setOcorrencia(adaptOccurrenceResponse(data));
      })
      .catch((err) => {
        console.error("Erro ao buscar detalhes da ocorrência:", err);
        alert("Não foi possível carregar os detalhes.");
        navigate("/ocorrencia");
      });
  }, [id, navigate]);

 
  if (!ocorrencia) {
    return (
      <div className="h-screen w-full flex flex-col bg-[#f1fdff]">
        <NavBar />
        <div className="flex-1 flex justify-center items-center">
          <p className="text-lg">Carregando detalhes...</p>
        </div>
      </div>
    );
  }

  
  return (
    <div className="h-screen w-full flex flex-col bg-[#f1fdff]">
      <NavBar />

      <div className="flex-1 flex justify-center items-start p-10">
        <div className="bg-white w-full max-w-2xl rounded-lg shadow-xl p-10 flex flex-col">
          <h1 className="text-slate-600 font-bold text-[1.8rem] mb-8 border-b pb-4">
            Detalhes da Ocorrência
          </h1>

          
          <DetalheLinha label="Nome" valor={ocorrencia.name} />
          <DetalheLinha label="Descrição" valor={ocorrencia.description} />
          <DetalheLinha
            label="Tipo (Gravidade)"
            valor={ocorrencia.type}
          />
          <DetalheLinha
            label="Data da Ocorrência"
            valor={formatDateBR(ocorrencia.vality)}
          />
        


         
          <div className="flex justify-end gap-4 mt-8">
            <button
              type="button"
              onClick={() => navigate("/ocorrencia")}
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
