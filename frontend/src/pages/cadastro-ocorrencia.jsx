
import { useForm } from "react-hook-form";
import { useNavigate } from "react-router-dom";
import Input from "../components/input";
import NavBar from "../components/navbar";
import TituloInput from "../components/titulo_input";
import { createOccurrence } from "../services/occurrences";
import { adaptOccurrenceToBackend } from "../services/adapters";

export default function CadastroOcorrencia() {
  const { register, handleSubmit, reset } = useForm();
  const navigate = useNavigate();

  function cadastrarOcorrencia(data) {

    const payload = adaptOccurrenceToBackend(data);

    createOccurrence(payload)
      .then(() => {
        alert("Ocorrência cadastrada com sucesso!");
        reset();
        navigate("/ocorrencia");
      })
      .catch((err) => {
        console.error("Erro ao cadastrar ocorrência:", err);
        alert("Erro ao cadastrar ocorrência.");
      });
  }

  return (
    <div className="h-screen w-full flex flex-col bg-[#f1fdff]">
      <NavBar />

      <div className="flex-1 flex justify-center items-start p-10">
      
        <form
          onSubmit={handleSubmit(cadastrarOcorrencia)}
          className="bg-white w-full max-w-2xl rounded-lg shadow-xl p-10 flex flex-col"
        >
          <h1 className="text-slate-600 font-bold text-[1.8rem] mb-6">
            Cadastrar Nova Ocorrência
          </h1>

          <div className="flex flex-col gap-6">
        
            <label className="flex flex-col gap-2">
              <TituloInput>Nome</TituloInput>
              <Input
                {...register("name")}
                type="text"
                placeholder="Ex: Vazamento no Bloco A"
                required
              />
            </label>

            <label className="flex flex-col gap-2">
              <TituloInput>Descrição</TituloInput>
              <Input
                {...register("description")}
                type="text"
                placeholder="Descreva a ocorrência"
              />
            </label>

            
            <label className="flex flex-col gap-2">
              <TituloInput>Tipo (Gravidade)</TituloInput>
              <select
                {...register("type")}
                className="border border-slate-600 rounded-lg p-3"
                defaultValue=""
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
              Cadastrar
            </button>
          </div>
        </form>
      </div>
    </div>
  );
}
