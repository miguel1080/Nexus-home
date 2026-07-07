import { useForm } from "react-hook-form";

import { useNavigate, useParams } from "react-router-dom";
import { useEffect } from "react";
import Input from "../components/input";
import NavBar from "../components/navbar";
import TituloInput from "../components/titulo_input";
import { getOccurrence, updateOccurrence } from "../services/occurrences";
import { formatDateISO } from "../utils/format";
import { adaptOccurrenceResponse, adaptOccurrenceToBackend } from "../services/adapters";

export default function EditarOcorrencia() {
  const { register, handleSubmit, reset } = useForm();
  const navigate = useNavigate();

  const { id } = useParams();


  useEffect(() => {
    getOccurrence(id)
      .then((data) => {
        const adapted = adaptOccurrenceResponse(data);
        const dadosFormatados = {
          ...adapted,
          vality: formatDateISO(adapted.vality),
        };
        reset(dadosFormatados);
      })
      .catch((err) => {
        console.error("Erro ao buscar dados da ocorrência:", err);
        alert("Não foi possível carregar a ocorrência para edição.");
        navigate("/ocorrencia");
      });
  }, [id, reset, navigate]);


  function atualizarOcorrencia(data) {
    const payload = adaptOccurrenceToBackend(data);

    updateOccurrence(id, payload)
      .then(() => {
        alert("Ocorrência atualizada com sucesso!");
        navigate("/ocorrencia");
      })
      .catch((err) => {
        console.error("Erro ao atualizar ocorrência:", err);
        alert("Erro ao atualizar ocorrência.");
      });
  }

  return (
    <div className="h-screen w-full flex flex-col bg-[#f1fdff]">
      <NavBar />

      <div className="flex-1 flex justify-center items-start p-10">
       
        <form
          onSubmit={handleSubmit(atualizarOcorrencia)}
          className="bg-white w-full max-w-2xl rounded-lg shadow-xl p-10 flex flex-col"
        >
          <h1 className="text-slate-600 font-bold text-[1.8rem] mb-6">
            Editar Ocorrência
          </h1>

          <div className="flex flex-col gap-6">
           
            <label className="flex flex-col gap-2">
              <TituloInput>Nome</TituloInput>
              <Input {...register("name")} type="text" required />
            </label>

           
            <label className="flex flex-col gap-2">
              <TituloInput>Descrição</TituloInput>
              <Input {...register("description")} type="text" />
            </label>

            
            <label className="flex flex-col gap-2">
              <TituloInput>Tipo (Gravidade)</TituloInput>
              <select
                {...register("type")}
                className="border border-slate-600 rounded-lg p-3"
                required
              >
                <option value="" disabled>
                  Selecione o tipo
                </option>
                <option value="LEVE">Leve</option>
                <option value="GRAVE">Grave</option>
                <option value="CRITICA">Crítica</option>
              </select>
            </label>

            
            <label className="flex flex-col gap-2">
              <TituloInput>Data da Ocorrência</TituloInput>
              <Input {...register("vality")} type="date" required />
            </label>
          </div>

        
          <div className="flex justify-end gap-4 mt-8">
            <button
              type="button"
              onClick={() => navigate("/ocorrencia")} 
              className="h-10 w-40 bg-gray-400 rounded-lg text-white font-bold cursor-pointer hover:bg-gray-500"
            >
              Cancelar
            </button>
            <button
              type="submit"
              className="h-10 w-40 bg-[#289FB7] rounded-lg text-white font-bold cursor-pointer hover:bg-[#2890a5]"
            >
              Salvar Alterações
            </button>
          </div>
        </form>
      </div>
    </div>
  );
}
