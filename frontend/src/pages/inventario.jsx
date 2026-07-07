import { useEffect, useState } from "react"
import { useNavigate } from "react-router-dom"
import NavBar from "../components/navbar"
import { deleteInventory, listInventories } from "../services/inventories"
import { adaptInventoryResponse } from "../services/adapters"

export default function Inventario() {
    const [inventarios, setInventarios] = useState([])
    const [selecionadoId, setSelecionadoId] = useState(null)
    const navigate = useNavigate()

    useEffect(() => {
        buscarInventarios()
    }, [])

    function buscarInventarios() {
        listInventories()
            .then(data => {
                const lista = Array.isArray(data) ? data : data?.content || [];
                setInventarios(lista.map(adaptInventoryResponse))
            })
            .catch(err => console.error("Erro ao buscar inventários:", err))
    }

    function handleExcluir() {
        if (!selecionadoId) {
            alert("Por favor, selecione um inventário para excluir.")
            return
        }

        if (window.confirm("Tem certeza que deseja excluir este inventário?")) {

            deleteInventory(selecionadoId)
                .then(() => {
                    alert("Inventário excluído com sucesso!")
                    setSelecionadoId(null)
                    buscarInventarios()
                })
                .catch(err => {
                    console.error("Erro ao excluir inventário:", err)
                    alert("Erro ao excluir inventário.")
                })
        }
    }

    function handleEntrarInventario() {
         if (!selecionadoId) {
            alert("Por favor, selecione um inventário para 'Ver Detalhes'.")
            return
        }
       
        navigate(`/inventario/${selecionadoId}/itens`)
    }


    return (
        <div className='h-screen w-full flex flex-col bg-[#f1fdff]'>
            <NavBar />

           
            <div className="flex-1 flex flex-col items-center justify-start p-10 w-full">
                
                
                <div className="bg-white w-full max-w-5xl rounded-lg shadow-xl p-10">
                    
                   
                    <div className="flex justify-between items-center mb-6">
                        <h1 className="text-slate-600 font-bold text-[1.8rem]">
                            Inventários Cadastrados
                        </h1>
                        
                        <div className="flex gap-4">
                            <button 
                                onClick={() => navigate('/cadastro-inventario')} 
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
                            </button> */}

                           
                            <button 
                                onClick={handleEntrarInventario}
                                disabled={!selecionadoId} 
                                className={`h-10 w-32 bg-blue-500 rounded-lg text-white font-bold cursor-pointer hover:bg-blue-600 ${!selecionadoId && 'opacity-50 cursor-not-allowed'}`}
                            >
                               Abrir Inventário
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
                    
                  
                    {inventarios.length === 0 ? (
                        <p className="text-slate-500 text-center">Nenhum inventário cadastrado.</p>
                    ) : (
                        <ul className="space-y-3">
                            {inventarios.map((inv) => (
                                <li
                                    key={inv.id}
                                    onClick={() => setSelecionadoId(inv.id)}
                                    
                                    className={`cursor-pointer p-4 rounded-lg border ${
                                        selecionadoId === inv.id
                                            ? "bg-[#e0f7fa] border-2 border-[#289FB7]"
                                            : "bg-[#f9f9f9] hover:bg-[#f0f0f0]"
                                        }`}
                                >
                                    <div>
                                        <p className="font-semibold text-lg">{inv.name}</p>
                                        <p className="text-sm text-slate-500">{inv.type}</p>
                                    </div>
                                </li>
                            ))}
                        </ul>
                    )}
                </div>
            </div>
           
        </div>
    )
}
