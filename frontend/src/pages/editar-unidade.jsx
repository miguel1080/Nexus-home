
import { useEffect, useState } from "react";
import { useForm } from "react-hook-form";
import { useNavigate, useParams } from "react-router-dom";
import NavBar from "../components/navbar";
import Input from "../components/input";
import TituloInput from "../components/titulo_input";
import { getUnit, updateUnit } from "../services/units";
import { listResidents } from "../services/people";
import {
  adaptResidentResponse,
  adaptUnitResponse,
  adaptUnitToBackend,
  adaptUnitToForm,
} from "../services/adapters";

export function EditarUnidade() {
  const { register, handleSubmit, reset } = useForm();
  const navigate = useNavigate();
  const { id } = useParams();
  const [residentes, setResidentes] = useState([]);

  useEffect(() => {
    listResidents()
      .then((data) => setResidentes(data.map(adaptResidentResponse)))
      .catch((err) => console.error("Erro ao buscar residentes:", err));

    getUnit(id)
      .then((raw) => {
        const data = adaptUnitToForm(adaptUnitResponse(raw));
        reset(data);
      })
      .catch(() => {
        alert("Erro ao carregar unidade.");
        navigate("/unidade");
      });
  }, [id, reset, navigate]);

  function onSubmit(data) {
    if (
      (data.situation === "MORADIA" || data.situation === "RESIDENCIA") &&
      !data.resident
    ) {
      alert("Para a situação 'Moradia' ou 'Residência', é obrigatório vincular um morador.");
      return;
    }

    const payload = adaptUnitToBackend(data);

    updateUnit(id, payload)
      .then(() => {
        alert("Unidade atualizada com sucesso!");
        navigate("/unidade");
      })
      .catch((err) => {
        console.error("Erro ao atualizar unidade:", err);
        alert("Erro ao atualizar unidade.");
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
            Editar Unidade
          </h1>
          <div className="grid grid-cols-2 gap-x-6 gap-y-8">
            <label className="flex flex-col gap-2">
              <TituloInput>Número</TituloInput>
              <Input {...register("num")} type="number" required />
            </label>
            <label className="flex flex-col gap-2">
              <TituloInput>Rua</TituloInput>
              <Input {...register("street")} type="text" required />
            </label>
            <label className="flex flex-col gap-2">
              <TituloInput>Bloco</TituloInput>
              <select {...register("block")} className="border border-slate-600 rounded-lg p-3" required>
                <option value="">Selecione</option>
                <option value="BLOCO_A">BLOCO A</option>
                <option value="BLOCO_B">BLOCO B</option>
                <option value="BLOCO_C">BLOCO C</option>
              </select>
            </label>
            <label className="flex flex-col gap-2">
              <TituloInput>Situação</TituloInput>
              <select {...register("situation")} className="border border-slate-600 rounded-lg p-3" required>
                <option value="">Selecione</option>
                <option value="CASA_ALUGADA">CASA ALUGADA</option>
                <option value="CASA_A_VENDA">CASA À VENDA</option>
                <option value="TERRENO_A_VENDA">TERRENO À VENDA</option>
                <option value="A_CONSTRUIR">A CONSTRUIR</option>
                <option value="MORADIA">MORADIA (Ocupada)</option>
                <option value="RESIDENCIA">RESIDÊNCIA (Ocupada)</option>
              </select>
            </label>
            <label className="flex flex-col gap-2">
              <TituloInput>Morador (Opcional)</TituloInput>
              <select
                {...register("resident")}
                className="border border-slate-600 rounded-lg p-3"
               
              >
                <option value="">Selecione um morador (se aplicável)</option>
                {residentes.map((r) => (
                  <option key={r.id} value={r.id}>
                    {r.person.name}
                  </option>
                ))}
              </select>
            </label>
          </div>
          <div className="flex justify-end mt-8">
            <button
              type="submit"
              className="h-10 w-40 bg-[#289FB7] rounded-lg text-white font-bold hover:bg-[#2890a5]"
            >
              Salvar Alterações
            </button>
          </div>
        </form>
      </div>
    </div>
  );
}
