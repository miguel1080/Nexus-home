

import { useEffect, useState } from "react"
import { useNavigate } from "react-router-dom"
import NavBar from "../components/navbar"
import { deleteOccurrence, listOccurrences } from "../services/occurrences"
import { adaptOccurrenceResponse } from "../services/adapters"

export default function Ocorrencias() {
    const [ocorrencias, setOcorrencias] = useState([])
    const [selecionadoId, setSelecionadoId] = useState(null)
    const navigate = useNavigate()

    useEffect(() => {
        buscarOcorrencias()
    }, [])

    function buscarOcorrencias() {
        listOccurrences()
            .then(data => {
                const lista = Array.isArray(data) ? data : data?.content || [];
                setOcorrencias(lista.map(adaptOccurrenceResponse))
            })
            .catch(err => {
                console.error("Erro ao buscar ocorrências:", err)
                setOcorrencias([])
            })
    }

    function handleExcluir() {
        if (!selecionadoId) {
            alert("Por favor, selecione uma ocorrência para excluir.")
            return
        }

        if (window.confirm("Tem certeza que deseja excluir esta ocorrência?")) {
          
            deleteOccurrence(selecionadoId)
                .then(() => {
                    alert("Ocorrência excluída com sucesso!")
                    setSelecionadoId(null)
                    buscarOcorrencias() 
                })
                .catch(err => {
                    console.error("Erro ao excluir ocorrência:", err)
                    alert("Erro ao excluir ocorrência.")
                })
        }
    }

  
    function handleAdicionar() {
        navigate('/cadastro-ocorrencia')
    }
    
    function handleEditar() {
        if (!selecionadoId) {
            alert("Por favor, selecione uma ocorrência para editar.")
            return
        }
        navigate(`/ocorrencia/editar/${selecionadoId}`)
    }
    
    function handleVerDetalhes() {
         if (!selecionadoId) {
            alert("Por favor, selecione uma ocorrência para ver os detalhes.")
            return
        }
        navigate(`/ocorrencia/${selecionadoId}`)
    }


    return (
        <div className='h-screen w-full flex flex-col bg-[#f1fdff]'>
            <NavBar />
            <div className="flex-1 flex justify-center items-start p-10">
                
                <div className="bg-white w-full max-w-5xl rounded-lg shadow-xl p-10 overflow-y-auto">
                    
                    <div className="flex justify-between items-center mb-6">
                        <h1 className="text-slate-600 font-bold text-[1.8rem]">
                            Ocorrências Registradas
                        </h1>
                        
                       
                        <div className="flex gap-4">
                            <button onClick={handleAdicionar} className="h-10 w-32 bg-green-500 rounded-lg text-white font-bold hover:bg-green-600">
                                Adicionar
                            </button>
                            <button onClick={handleEditar} disabled={!selecionadoId} className={`h-10 w-32 bg-yellow-400 rounded-lg text-white font-bold hover:bg-yellow-500 ${!selecionadoId && 'opacity-50 cursor-not-allowed'}`}>
                                Editar
                            </button>
                             <button onClick={handleVerDetalhes} disabled={!selecionadoId} className={`h-10 w-32 bg-blue-500 rounded-lg text-white font-bold hover:bg-blue-600 ${!selecionadoId && 'opacity-50 cursor-not-allowed'}`}>
                                Ver Detalhes
                            </button>
                            <button onClick={handleExcluir} disabled={!selecionadoId} className={`h-10 w-32 bg-red-500 rounded-lg text-white font-bold hover:bg-red-600 ${!selecionadoId && 'opacity-50 cursor-not-allowed'}`}>
                                Excluir
                            </button>
                        </div>
                    </div>

                  
                    {ocorrencias.length === 0 ? (
                        <p className="text-slate-500 text-center">Nenhuma ocorrência cadastrada.</p>
                    ) : (
                        <ul className="space-y-3">
                            {ocorrencias.map((item) => (
                                <li
                                    key={item.id}
                                    onClick={() => setSelecionadoId(item.id)}
                                    className={`cursor-pointer p-4 rounded-lg border ${
                                        selecionadoId === item.id
                                            ? "bg-[#e0f7fa] border-2 border-[#289FB7]"
                                            : "bg-[#f9f9f9] hover:bg-[#f0f0f0]"
                                        }`}
                                >
                                    
                                    <p className="font-semibold text-lg">{item.name}</p>
                                    <p className="text-sm text-slate-500">Tipo: {item.type}</p>
                                    <p className="text-sm text-gray-600">Data: {item.vality}</p>
                                </li>
                            ))}
                        </ul>
                    )}
                </div>
            </div>
        </div>
    )
}
