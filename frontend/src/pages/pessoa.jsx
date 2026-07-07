import { useEffect, useState } from "react";
import { useNavigate } from "react-router-dom";
import NavBar from "../components/navbar";
import { deletePerson, listDependents, listEmployees, listResidents } from "../services/people";
import { formatCurrency } from "../utils/format";
import {
  adaptDependentResponse,
  adaptEmployeeResponse,
  adaptResidentResponse,
} from "../services/adapters";


function PessoasList({ titulo, pessoas, tipo, selecionado, setSelecionado }) {
  return (
    <div className="flex-1 bg-white rounded-lg shadow-xl p-6 min-h-[300px]">
      <h2 className="text-slate-600 font-bold text-[1.5rem] mb-4 border-b pb-2">
        {titulo}
      </h2>
      <ul className="space-y-2">
        {pessoas.length === 0 ? (
          <p className="text-slate-500 text-center">Nenhum registro.</p>
        ) : (
          pessoas.map((pessoa) => (
            <li
              key={pessoa.id}
              onClick={() =>
                setSelecionado({
                  tipo: tipo,
                  id: pessoa.id,
                  personId: pessoa.person.id, 
                })
              }
              className={`p-3 bg-gray-50 rounded border cursor-pointer ${
                selecionado.tipo === tipo && selecionado.id === pessoa.id
                  ? "bg-[#e0f7fa] border-2 border-[#289FB7]"
                  : "hover:bg-gray-100"
              }`}
            >
              <p className="font-semibold">{pessoa.person.name}</p>
              <p className="text-sm text-gray-600">
                {pessoa.function
                  ? `${pessoa.function} - ${formatCurrency(pessoa.wage)}`
                  : pessoa.classification}
              </p>
            </li>
          ))
        )}
      </ul>
    </div>
  );
}







export default function Pessoa() {
  const [residents, setResidents] = useState([]);
  const [dependents, setDependents] = useState([]);
  const [employees, setEmployees] = useState([]);
  const [selecionado, setSelecionado] = useState({ tipo: null, id: null, personId: null });
  const navigate = useNavigate();

  useEffect(() => {
    buscarTudo();
  }, []);

  function buscarTudo() {
    Promise.all([
      listResidents(),
      listDependents(),
      listEmployees(),
    ])
      .then(([resResidents, resDependents, resEmployees]) => {
        setResidents(
          (Array.isArray(resResidents) ? resResidents : resResidents?.content || []).map(adaptResidentResponse)
        );
        setDependents(
          (Array.isArray(resDependents) ? resDependents : resDependents?.content || []).map(adaptDependentResponse)
        );
        setEmployees(
          (Array.isArray(resEmployees) ? resEmployees : resEmployees?.content || []).map(adaptEmployeeResponse)
        );
      })
      .catch((err) => {
        console.error("Erro ao buscar dados de pessoas:", err);
        alert("Não foi possível carregar os dados.");
      });
  }










  

  function handleAdicionar() {
    
    navigate("/cadastro-pessoa");
  }







  function handleEditar() {
    if (!selecionado.id) {
      alert("Por favor, selecione uma pessoa de qualquer lista para editar.");
      return;
    }
    navigate(`/pessoa/editar/${selecionado.tipo}/${selecionado.id}`);
  }







  function handleDetalhes() {
    if (!selecionado.id) {
      alert("Por favor, selecione uma pessoa de qualquer lista para ver os detalhes.");
      return;
    }
    navigate(`/pessoa/detalhes/${selecionado.tipo}/${selecionado.id}`);
  }






  function handleExcluir() {
    if (!selecionado.personId) {
      alert("Por favor, selecione uma pessoa de qualquer lista para excluir.");
      return;
    }

    if (
      window.confirm("Tem certeza que deseja excluir esta pessoa? Esta ação é permanente.")
    ) {
      deletePerson(selecionado.personId)
        .then(() => {
          alert("Pessoa excluída com sucesso!");
          setSelecionado({ tipo: null, id: null, personId: null });
          buscarTudo();
        })
        .catch((err) => {
          console.error("Erro ao excluir pessoa:", err);
          alert("Erro ao excluir pessoa. Verifique se ela não está associada a outros registros.");
        });
    }
  }








  return (
    <div className="h-screen w-full flex flex-col bg-[#f1fdff]">
      <NavBar />
      <div className="flex-1 flex flex-col items-center justify-start p-10 w-full">
        
        <div className="bg-white w-full max-w-7xl rounded-lg shadow-xl p-6 mb-8">
          <div className="flex justify-between items-center">
            <h1 className="text-slate-600 font-bold text-[1.8rem]">
              Gestão de Pessoas
            </h1>
            <div className="flex gap-4">
              <button onClick={handleAdicionar} className="h-10 w-40 bg-green-500 rounded-lg text-white font-bold hover:bg-green-600">
                Adicionar
              </button>
              <button onClick={handleEditar} disabled={!selecionado.id} className={`h-10 w-32 bg-yellow-400 rounded-lg text-white font-bold hover:bg-yellow-500 ${!selecionado.id && "opacity-50 cursor-not-allowed"}`}>
                Editar
              </button>
              <button onClick={handleDetalhes} disabled={!selecionado.id} className={`h-10 w-32 bg-blue-500 rounded-lg text-white font-bold hover:bg-blue-600 ${!selecionado.id && "opacity-50 cursor-not-allowed"}`}>
                Ver Detalhes
              </button>
              <button onClick={handleExcluir} disabled={!selecionado.id} className={`h-10 w-32 bg-red-500 rounded-lg text-white font-bold hover:bg-red-600 ${!selecionado.id && "opacity-50 cursor-not-allowed"}`}>
                Excluir
              </button>
            </div>
          </div>
        </div>

        
        <div className="w-full max-w-7xl flex flex-col lg:flex-row gap-8">
          <PessoasList
            titulo="Residentes"
            pessoas={residents}
            tipo="resident"
            selecionado={selecionado}
            setSelecionado={setSelecionado}
          />


          <PessoasList
            titulo="Dependentes"
            pessoas={dependents}
            tipo="dependent"
            selecionado={selecionado}
            setSelecionado={setSelecionado}
          />


          <PessoasList
            titulo="Funcionários"
            pessoas={employees}
            tipo="employee"
            selecionado={selecionado}
            setSelecionado={setSelecionado}
          />
        </div>
      </div>
    </div>
  );
}
