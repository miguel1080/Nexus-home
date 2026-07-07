
import { useForm } from "react-hook-form";
import { useNavigate, useParams } from "react-router-dom";
import { useState, useEffect } from "react";
import Input from "../components/input";
import NavBar from "../components/navbar";
import TituloInput from "../components/titulo_input";
import {
  getDependent,
  getEmployee,
  getResident,
  updateDependent,
  updateEmployee,
  updatePerson,
  listResidents,
} from "../services/people";
import { formatDateISO, parseInteger } from "../utils/format";
import {
  adaptDependentResponse,
  adaptDependentToBackend,
  adaptEmployeeResponse,
  adaptEmployeeToBackend,
  adaptPersonToBackend,
  adaptResidentResponse,
} from "../services/adapters";

const urlMap = {
  resident: "residents",
  employee: "employees",
  dependent: "dependents",
};

function adaptByType(tipo, data) {
  if (tipo === "resident") return adaptResidentResponse(data);
  if (tipo === "employee") return adaptEmployeeResponse(data);
  return adaptDependentResponse(data);
}

export default function EditarPessoa() {
  const { register, handleSubmit, reset } = useForm();
  const navigate = useNavigate();
  const { tipo, id } = useParams();
  const [personId, setPersonId] = useState(null);
  const [residentes, setResidentes] = useState([]);
  const [carregando, setCarregando] = useState(true);

  useEffect(() => {
    const endpoint = urlMap[tipo];
    if (!endpoint) {
      alert("Tipo de pessoa inválido.");
      navigate("/pessoa");
      return;
    }

    Promise.all([
      endpoint === "residents" ? getResident(id) : endpoint === "employees" ? getEmployee(id) : getDependent(id),
      listResidents(),
    ])
      .then(([rawPessoa, rawResidentes]) => {
        const dadosPessoa = adaptByType(tipo, rawPessoa);
        const dadosResidentes = (Array.isArray(rawResidentes) ? rawResidentes : rawResidentes?.content || []).map(adaptResidentResponse);

        setResidentes(dadosResidentes);
        setPersonId(dadosPessoa.person?.id);
        reset({
          name: dadosPessoa.person?.name,
          cpf: dadosPessoa.person?.cpf,
          email: dadosPessoa.person?.email,
          date: formatDateISO(dadosPessoa.person?.date || dadosPessoa.person?.dateOfBirth),
          wage: dadosPessoa.wage,
          function: dadosPessoa.function,
          description: dadosPessoa.description,
          classification: dadosPessoa.classification,
          residentId: dadosPessoa.residentId ?? dadosPessoa.resident?.id,
        });
        setCarregando(false);
      })
      .catch((err) => {
        console.error("Erro ao carregar dados:", err);
        alert("Não foi possível carregar os dados para edição.");
        navigate("/pessoa");
      });
  }, [id, tipo, reset, navigate]);

  async function onSubmit(data) {
    setCarregando(true);

    try {
      const dadosPessoa = {
        id: parseInteger(personId),
        ...adaptPersonToBackend(data),
      };
      const pessoaAtualizada = await updatePerson(dadosPessoa);

      if (tipo === "employee") {
        await updateEmployee(parseInteger(id), adaptEmployeeToBackend(pessoaAtualizada.id, data));
      } else if (tipo === "dependent") {
        await updateDependent(parseInteger(id), adaptDependentToBackend(pessoaAtualizada.id, data));
      }

      alert("Pessoa atualizada com sucesso!");
      navigate("/pessoa");

    } catch (err) {
      console.error("Erro ao atualizar pessoa:", err);
      alert("Erro ao atualizar pessoa. Verifique os dados.");
    } finally {
      setCarregando(false);
    }
  }

  
  const FormularioPadrao = () => (
    <>
      <label htmlFor="name" className="flex flex-col gap-2 col-span-2">
        <TituloInput>Nome</TituloInput>
        <Input {...register("name")} type="text" id="name" required />
      </label>
      <label htmlFor="date" className="flex flex-col gap-2">
        <TituloInput>Data de Nascimento</TituloInput>
        <Input {...register("date")} type="date" id="date" required />
      </label>
      <label htmlFor="cpf" className="flex flex-col gap-2">
        <TituloInput>CPF</TituloInput>
        <Input {...register("cpf")} type="text" id="cpf" required />
      </label>
      <label htmlFor="email" className="flex flex-col gap-2 col-span-2">
        <TituloInput>Email</TituloInput>
        <Input {...register("email")} type="email" id="email" required />
      </label>
    </>
  );

  const FormularioFuncionario = () => (
    <>
      <hr className="col-span-3 my-4" />
      <label className="flex flex-col gap-2">
        <TituloInput>Salário (R$)</TituloInput>
        <Input {...register("wage")} type="number" step="0.01" required />
      </label>
      <label className="flex flex-col gap-2">
        <TituloInput>Função</TituloInput>
        <select {...register("function")} className="border border-slate-600 rounded-lg p-3" required>
          <option value="ZELADOR">Zelador</option>
          <option value="PORTEIRO">Porteiro</option>
          <option value="VIGILANTE">Vigilante</option>
          <option value="SECRETARIO">Secretário(a)</option>
          <option value="JARDINEIRO">Jardineiro</option>
          <option value="OUTRO">Outro</option>
        </select>
      </label>
      <label className="flex flex-col gap-2 col-span-2">
        <TituloInput>Descrição (Opcional)</TituloInput>
        <Input {...register("description")} type="text" />
      </label>
    </>
  );

  const FormularioDependente = () => (
    <>
      <hr className="col-span-3 my-4" />
      <label className="flex flex-col gap-2">
        <TituloInput>Residente Responsável</TituloInput>
        <select {...register("residentId")} className="border border-slate-600 rounded-lg p-3" required>
          <option value="">Selecione o residente</option>
          {residentes.map((res) => (
            <option key={res.id} value={res.id}>
              {res.person.name}
            </option>
          ))}
        </select>
      </label>
      <label className="flex flex-col gap-2">
        <TituloInput>Classificação</TituloInput>
        <select {...register("classification")} className="border border-slate-600 rounded-lg p-3" required>
          <option value="FILHO">Filho(a)</option>
          <option value="MAE">Mãe</option>
          <option value="PAI">Pai</option>
          <option value="IRMÃO">Irmão/Irmã</option>
          <option value="AMIGO">Amigo(a)</option>
          <option value="EMPREGADO">Empregado(a)</option>
          <option value="OUTRO">Outro</option>
        </select>
      </label>
    </>
  );

  return (
    <div className="h-screen w-full flex flex-col bg-[#f1fdff]">
      <NavBar />
      <div className="flex-1 flex justify-center items-start p-10">
        <form
          onSubmit={handleSubmit(onSubmit)}
          className="bg-white w-full max-w-4xl rounded-lg shadow-xl p-10 flex flex-col"
        >
          <h1 className="text-slate-600 font-bold text-[1.8rem] mb-6">
            Editar Pessoa
          </h1>
          {carregando ? (
            <p>Carregando dados...</p>
          ) : (
            <>
              <div className="w-full grid grid-cols-3 gap-x-5 gap-y-6">
                <FormularioPadrao />
                {tipo === "employee" && <FormularioFuncionario />}
                {tipo === "dependent" && <FormularioDependente />}
              </div>
              <div className="flex justify-end gap-4 mt-8">
                <button
                  type="button"
                  onClick={() => navigate("/pessoa")}
                  className="h-10 w-40 bg-gray-400 rounded-lg text-white font-bold cursor-pointer hover:bg-gray-500"
                  disabled={carregando}
                >
                  Cancelar
                </button>
                <button
                  type="submit"
                  className="h-10 w-40 bg-[#289FB7] rounded-lg text-white font-bold cursor-pointer hover:bg-[#2890a5]"
                  disabled={carregando}
                >
                  {carregando ? "Salvando..." : "Salvar Alterações"}
                </button>
              </div>
            </>
          )}
        </form>
      </div>
    </div>
  );
}
