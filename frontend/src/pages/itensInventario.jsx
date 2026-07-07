
import { useEffect, useState } from "react"

import { useNavigate, useParams } from "react-router-dom"
import NavBar from "../components/navbar"
import { deleteInventoryItem, listItemsByInventoryId } from "../services/inventories"
import { adaptInventoryItemResponse } from "../services/adapters"

export default function ItensInventario() {
    const [itens, setItens] = useState([])
    const [selecionadoId, setSelecionadoId] = useState(null)
    const navigate = useNavigate()


    const { inventoryId } = useParams()


    useEffect(() => {
        buscarItens()
    }, [inventoryId])

    function buscarItens() {
        listItemsByInventoryId(inventoryId)
            .then(data => {
                const lista = Array.isArray(data) ? data : data?.content || [];
                setItens(lista.map(adaptInventoryItemResponse))
            })
            .catch(err => {
                console.error("Erro ao buscar itens:", err)
                setItens([])
            })
    }

   
    function handleExcluir() {
        if (!selecionadoId) {
            alert("Por favor, selecione um item para excluir.")
            return
        }

        if (window.confirm("Tem certeza que deseja excluir este item?")) {
            
            deleteInventoryItem(selecionadoId)
                .then(() => {
                    alert("Item excluído com sucesso!")
                    setSelecionadoId(null) 
                    buscarItens() 
                })
                .catch(err => {
                    console.error("Erro ao excluir item:", err)
                    alert("Erro ao excluir item.")
                })
        }
    }

    
    function handleAdicionar() {
        navigate(`/inventario/${inventoryId}/itens/novo`)
    }

    function handleVerDetalhes() {
         if (!selecionadoId) {
            alert("Por favor, selecione um item para ver os detalhes.")
            return
        }
        
        navigate(`/itens/${selecionadoId}`)
    }


    return (
        <div className='h-screen w-full flex flex-col bg-[#f1fdff]'>
            <NavBar />

            <div className="flex-1 flex justify-center items-start p-10">
              
                <div className="bg-white w-full max-w-4xl rounded-lg shadow-xl p-10 overflow-y-auto">
                    
                    <div className="flex justify-between items-center mb-6">
                        <h1 className="text-slate-600 font-bold text-[1.8rem]">
                            Itens do Inventário
                        </h1>
                        
                       
                        <div className="flex gap-4">
                            <button 
                                onClick={handleAdicionar}
                                className="h-10 w-32 bg-green-500 rounded-lg text-white font-bold cursor-pointer hover:bg-green-600"
                            >
                                Adicionar
                            </button>


                            {/*
                            <button 
                                onClick={handleEditar}
                                disabled={!selecionadoId} 
                                className={`h-10 w-32 bg-yellow-400 rounded-lg text-white font-bold cursor-pointer hover:bg-yellow-500 ${!selecionadoId && 'opacity-50 cursor-not-allowed'}`}
                            >
                                Editar
                            </button>
                            */}   

                            
                             <button 
                                onClick={handleVerDetalhes}
                                disabled={!selecionadoId} 
                                className={`h-10 w-32 bg-blue-500 rounded-lg text-white font-bold cursor-pointer hover:bg-blue-600 ${!selecionadoId && 'opacity-50 cursor-not-allowed'}`}
                            >
                                Ver Detalhes
                            </button>
                            <button 
                                onClick={handleExcluir}
                                disabled={!selecionadoId} 
                                className={`h-10 w-32 bg-red-500 rounded-lg text-white font-bold cursor-pointer hover:bg-red-600 ${!selecionadoId && 'opacity-50 cursor-not-allowed'}`}
                            >
                                Excluir
                            </button>
                        </div>
                    </div>

                   
                    {itens.length === 0 ? (
                        <p className="text-slate-500 text-center">Nenhum item cadastrado neste inventário.</p>
                    ) : (
                        <ul className="space-y-3">
                            {itens.map((item) => (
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
                                    <p className="text-sm text-slate-500">
                                        Situação: {item.situation} 
                                    </p>
                                </li>
                            ))}
                        </ul>
                    )}
                </div>
            </div>
        </div>
    )
}
