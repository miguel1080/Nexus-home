
import { useForm } from "react-hook-form";
import { useNavigate } from "react-router-dom";
import { useState, useEffect } from "react";
import Input from "../components/input";
import NavBar from "../components/navbar";
import TituloInput from "../components/titulo_input";
import Api from "../api";

export default function CadastroPessoa() {
  const { register, handleSubmit, reset } = useForm();
  const navigate = useNavigate();
  const [tipoPessoa, setTipoPessoa] = useState("");
  const [residentes, setResidentes] = useState([]);
  const [carregando, setCarregando] = useState(false);

  useEffect(() => {
  
    Api.get("/residents")
      .then((res) => {
        setResidentes(res.data);
      })
      .catch((err) => {
        console.error("Erro ao buscar residentes:", err);
        alert("Não foi possível carregar a lista de residentes.");
      });
  }, []);

  async function onSubmit(data) {
    setCarregando(true);
    
    const dadosPessoa = {
      name: data.name,
      date: data.date,
      cpf: data.cpf,
      email: data.email,
    };

    try {
      
      const responsePessoa = await Api.post("/people", dadosPessoa);
      const pessoaCriada = responsePessoa.data;

      if (tipoPessoa === "Residente") {
        const dadosResidente = { person: { id: pessoaCriada.id } };
        
        await Api.post("/residents", dadosResidente);
      } 
      
      else if (tipoPessoa === "Funcionario") {
        const dadosFuncionario = {
          person: { id: pessoaCriada.id },
          wage: parseFloat(data.wage),
          function: data.function,
          description: data.description,
        };
       
        await Api.post("/employees", dadosFuncionario);
      } 
      
      else if (tipoPessoa === "Dependente") {
        const dadosDependente = {
          person: { id: pessoaCriada.id },
          resident: { id: parseInt(data.residentId) },
          classification: data.classification,
        };
       
        await Api.post("/dependents", dadosDependente);
      }

      alert("Pessoa cadastrada com sucesso!");
      reset();
      navigate("/pessoa");
    
    } catch (err) {
      console.error("Erro ao cadastrar pessoa:", err);
      alert("Erro ao cadastrar pessoa. Verifique os dados e tente novamente.");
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
      <label className="flex flex-col gap-2">
        <TituloInput>Salário (R$)</TituloInput>
        <Input {...register("wage")} type="number" step="0.01" required />
      </label>
      <label className="flex flex-col gap-2">
        <TituloInput>Função</TituloInput>
        <select {...register("function")} className="border border-slate-600 rounded-lg p-3" required>
          <option value="">Selecione a função</option>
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
      <label className="flex flex-col gap-2">
        <TituloInput>Residente Responsável</TituloInput>
        <select {...register("residentId")} className="border border-slate-600 rounded-lg p-3" required>
          <option value="">Selecione o residente</option>
          {residentes.map((res) => (
            <option key={res.id} value={res.id}>
              {res.person.name} (ID: {res.id})
            </option>
          ))}
        </select>
      </label>
      <label className="flex flex-col gap-2">
        <TituloInput>Classificação</TituloInput>
        <select {...register("classification")} className="border border-slate-600 rounded-lg p-3" required>
          <option value="">Selecione a classificação</option>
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
            Adicionar Nova Pessoa
          </h1>
          <label className="flex flex-col gap-2 mb-8">
            <TituloInput>Qual o tipo de pessoa que deseja cadastrar?</TituloInput>
            <select
              value={tipoPessoa}
              onChange={(e) => setTipoPessoa(e.target.value)}
              className="border border-slate-600 rounded-lg p-3 text-lg"
              required
            >
              <option value="">Selecione o tipo...</option>
              <option value="Residente">Residente</option>
              <option value="Funcionario">Funcionário</option>
              <option value="Dependente">Dependente de Residente</option>
            </select>
          </label>
          {tipoPessoa && (
            <>
              <div className="w-full grid grid-cols-3 gap-x-5 gap-y-6">
                <FormularioPadrao />
                {tipoPessoa === "Funcionario" && <FormularioFuncionario />}
                {tipoPessoa === "Dependente" && <FormularioDependente />}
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
                  {carregando ? "Salvando..." : "Cadastrar"}
                </button>
              </div>
            </>
          )}
        </form>
      </div>
    </div>
  );
}