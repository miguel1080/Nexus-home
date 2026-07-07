
import { useEffect } from "react";
import { useForm } from "react-hook-form";
import { useNavigate, useParams } from "react-router-dom";
import NavBar from "../components/navbar";
import Input from "../components/input";
import TituloInput from "../components/titulo_input";
import { getTitle, updateTitle } from "../services/titles";
import { adaptTitleToBackend, adaptTitleToForm } from "../services/adapters";

export function EditarTitulo() {
  const { register, handleSubmit, reset } = useForm();
  const navigate = useNavigate();
  const { id } = useParams();

  useEffect(() => {
    getTitle(id)
      .then((data) => reset(adaptTitleToForm(data)))
      .catch(() => {
        alert("Erro ao carregar título.");
        navigate("/titulos");
      });
  }, [id, reset, navigate]);

  function onSubmit(data) {
    const payload = adaptTitleToBackend(data);
    updateTitle(id, payload)
      .then(() => {
        alert("Título atualizado com sucesso!");
        navigate("/titulos");
      })
      .catch((err) => {
        console.error("Erro ao atualizar título:", err);
        alert("Erro ao atualizar título.");
      });
  }

  return (
    <div className="min-h-screen w-full flex flex-col bg-[#f1fdff]">
      <NavBar />
      <div className="flex-1 flex flex-col items-center justify-start p-10 w-full">
        <form
          onSubmit={handleSubmit(onSubmit)}
          className="bg-white w-full max-w-5xl rounded-lg shadow-xl p-10 flex flex-col mb-10"
        >
          <h1 className="text-slate-600 font-bold text-[1.8rem] mb-6">
            Editar Título
          </h1>
          <div className="grid grid-cols-2 gap-x-6 gap-y-8">
            <label className="flex flex-col gap-2">
              <TituloInput>Descrição</TituloInput>
              <Input {...register("description")} type="text" required />
            </label>
            <label className="flex flex-col gap-2">
              <TituloInput>Valor</TituloInput>
              <Input {...register("value")} type="number" step="0.01" required />
            </label>
            <label className="flex flex-col gap-2">
              <TituloInput>Data de Vencimento</TituloInput>
              <Input {...register("vality")} type="date" required />
            </label>
            <label className="flex flex-col gap-2">
              <TituloInput>Situação</TituloInput>
              <select {...register("situation")} className="border border-slate-600 rounded-lg p-3" required>
                <option value="">Selecione</option>
                <option value="PAGO">PAGO</option>
                <option value="A_PAGAR">A PAGAR</option>
                <option value="RECEBIDO">RECEBIDO</option>
                <option value="A_RECEBER">A RECEBER</option>
              </select>
            </label>
            <label className="flex flex-col gap-2">
              <TituloInput>Tipo</TituloInput>
              <select {...register("type")} className="border border-slate-600 rounded-lg p-3" required>
                <option value="">Selecione</option>
                <option value="PAGAMENTO_FUNCIONARIO">PAGAMENTO FUNCIONÁRIO</option>
                <option value="CONTAS_RECORRENTES">CONTAS RECORRENTES</option>
                <option value="AQUISICAO_ITEM">AQUISIÇÃO ITEM</option>
                <option value="TAXA_CONDOMINIO">TAXA CONDOMÍNIO</option>
                <option value="TAXAS">TAXAS</option>
              </select>
            </label>
          </div>
          <div className="flex justify-end mt-8">
            <button type="submit" className="h-10 w-40 bg-[#289FB7] rounded-lg text-white font-bold hover:bg-[#2890a5]">
              Salvar Alterações
            </button>
          </div>
        </form>
      </div>
    </div>
  );
}
