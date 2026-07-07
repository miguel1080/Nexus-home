

import { useEffect, useState } from "react";
import { useNavigate, useParams } from "react-router-dom";
import NavBar from "../components/navbar";
import { getDependent, getEmployee, getResident } from "../services/people";
import { formatCurrency, formatDateBR } from "../utils/format";
import {
  adaptDependentResponse,
  adaptEmployeeResponse,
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

function DetalheLinha({ label, valor }) {
  if (typeof valor === "number" && label.toLowerCase().includes("salário")) {
    valor = formatCurrency(valor);
  }
  if (label.toLowerCase().includes("data")) {
    valor = formatDateBR(valor);
  }
  return (
    <div className="mb-4">
      <p className="text-sm font-medium text-gray-500">{label}</p>
      <p className="text-lg text-gray-900">{valor || "Não informado"}</p>
    </div>
  );
}

export default function DetalhesPessoa() {
  const navigate = useNavigate();
  const { tipo, id } = useParams();
  const [pessoa, setPessoa] = useState(null);
  const [carregando, setCarregando] = useState(true);

  useEffect(() => {
    const endpoint = urlMap[tipo];
    if (!endpoint) {
      alert("Tipo de pessoa inválido.");
      navigate("/pessoa");
      return;
    }

    
    const request = endpoint === "residents"
      ? getResident(id)
      : endpoint === "employees"
        ? getEmployee(id)
        : getDependent(id);

    request
      .then((data) => {
        setPessoa(adaptByType(tipo, data));
        setCarregando(false);
      })
      .catch((err) => {
        console.error("Erro ao carregar dados:", err);
        alert("Não foi possível carregar os dados.");
        navigate("/pessoa");
      });
  }, [id, tipo, navigate]);

 
  const DetalhesPadrao = () => (
    <>
      <DetalheLinha label="Nome Completo" valor={pessoa.person.name} />
      <DetalheLinha label="CPF" valor={pessoa.person.cpf} />
      <DetalheLinha label="Email" valor={pessoa.person.email} />
      <DetalheLinha label="Data de Nascimento" valor={pessoa.person.date} />
    </>
  );

  const DetalhesFuncionario = () => (
    <>
      <hr className="my-4" />
      <DetalheLinha label="Função" valor={pessoa.function} />
      <DetalheLinha label="Salário (R$)" valor={pessoa.wage} />
      <DetalheLinha label="Descrição" valor={pessoa.description} />
    </>
  );

  const DetalhesDependente = () => (
    <>
      <hr className="my-4" />
      <DetalheLinha label="Classificação" valor={pessoa.classification} />
      <DetalheLinha label="Residente Responsável" valor={pessoa.resident?.person?.name || "Não vinculado"} />
    </>
  );

  return (
    <div className="h-screen w-full flex flex-col bg-[#f1fdff]">
      <NavBar />
      <div className="flex-1 flex justify-center items-start p-10">
        <div className="bg-white w-full max-w-2xl rounded-lg shadow-xl p-10 flex flex-col">
          <h1 className="text-slate-600 font-bold text-[1.8rem] mb-6 border-b pb-4">
            Detalhes da Pessoa
          </h1>
          {carregando ? (
            <p>Carregando dados...</p>
          ) : (
            <>
              {pessoa?.person && <DetalhesPadrao />}
              {tipo === "employee" && <DetalhesFuncionario />}
              {tipo === "dependent" && <DetalhesDependente />}
              <div className="flex justify-end gap-4 mt-8">
                <button
                  type="button"
                  onClick={() => navigate("/pessoa")}
                  className="h-10 w-40 bg-gray-400 rounded-lg text-white font-bold cursor-pointer hover:bg-gray-500"
                >
                  Voltar
                </button>
              </div>
            </>
          )}
        </div>
      </div>
    </div>
  );
}
