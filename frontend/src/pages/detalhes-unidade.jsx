

import { useEffect, useState } from "react";
import { useNavigate, useParams } from "react-router-dom";
import NavBar from "../components/navbar";
import { getUnit } from "../services/units";
import { adaptUnitResponse } from "../services/adapters";


function DetalheLinha({ label, valor }) {
  return (
    <div className="mb-4">
      <p className="text-sm font-medium text-gray-500">{label}</p>
      <p className="text-lg text-gray-900">{valor || "Não informado"}</p>
    </div>
  );
}


export default function DetalhesUnidade() {

  const [unidade, setUnidade] = useState(null);
  const navigate = useNavigate();
  const { id } = useParams(); 

 
  useEffect(() => {

    getUnit(id)
      .then((data) => {
        setUnidade(adaptUnitResponse(data));
      })
      .catch((err) => {
        console.error("Erro ao buscar detalhes da unidade:", err);
        alert("Não foi possível carregar os detalhes.");
        navigate("/unidade");
      });
  }, [id, navigate]);


  if (!unidade) {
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
            Detalhes da Unidade
          </h1>

         
          <div className="grid grid-cols-2 gap-6">
            <DetalheLinha label="Número" valor={unidade.num} />
            <DetalheLinha label="Rua" valor={unidade.street} />
            <DetalheLinha label="Bloco" valor={unidade.block} />
            <DetalheLinha label="Situação" valor={unidade.situation} />
          </div>

          <hr className="my-4" />
          
          <DetalheLinha
            label="Morador Vinculado"
           
            valor={unidade.resident ? unidade.resident.person.name : "Nenhum morador vinculado"}
          />

        
          <div className="flex justify-end gap-4 mt-8">
            <button
              type="button"
              onClick={() => navigate("/unidade")}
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
