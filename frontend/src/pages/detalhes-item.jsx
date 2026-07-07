

import { useEffect, useState } from "react"
import { useNavigate, useParams } from "react-router-dom"
import NavBar from "../components/navbar"
import { getInventoryItem } from "../services/inventories"
import { formatCurrency } from "../utils/format"
import { adaptInventoryItemResponse } from "../services/adapters"


function DetalheLinha({ label, valor }) {
    return (
        <div className="mb-4">
            <p className="text-sm font-medium text-gray-500">{label}</p>
            <p className="text-lg text-gray-900">{valor || "Não informado"}</p>
        </div>
    )
}


export default function DetalhesItem() {
    

    const [item, setItem] = useState(null)
    const navigate = useNavigate()
    const { itemId } = useParams() 

   
    useEffect(() => {
        getInventoryItem(itemId)
            .then(data => {
                setItem(adaptInventoryItemResponse(data))
            })
            .catch(err => {
                console.error("Erro ao buscar detalhes do item:", err)
                alert("Não foi possível carregar os detalhes do item.")
                navigate(-1)
            })
    }, [itemId, navigate])

    
    if (!item) {
        return (
            <div className='h-screen w-full flex flex-col bg-[#f1fdff]'>
                <NavBar />
                <div className="flex-1 flex justify-center items-center">
                    <p className="text-lg">Carregando detalhes...</p>
                </div>
            </div>
        )
    }

 
    return (
        <div className='h-screen w-full flex flex-col bg-[#f1fdff]'>
            <NavBar />

            <div className="flex-1 flex justify-center items-start p-10">
                <div className="bg-white w-full max-w-2xl rounded-lg shadow-xl p-10 flex flex-col">
                    
                    <h1 className="text-slate-600 font-bold text-[1.8rem] mb-8 border-b pb-4">
                        Detalhes do Item
                    </h1>
                    
                    
                    <DetalheLinha label="Nome do Item" valor={item.name} />
                    <DetalheLinha label="Descrição" valor={item.description} />
                    
                    <div className="grid grid-cols-2 gap-6">
                        <DetalheLinha label="Quantidade" valor={item.quantity} />
                        <DetalheLinha label="Valor Unitário" valor={formatCurrency(item.value)} />
                    </div>
                    
                    <DetalheLinha label="Situação" valor={item.situation} />
                    
                  
                    <div className="flex justify-end gap-4 mt-8">
                        <button 
                          type="button" 
                          onClick={() => navigate(`/inventario/${item.inventory.id}/itens`)} 
                          className="h-10 w-40 bg-gray-400 rounded-lg text-white font-bold cursor-pointer hover:bg-gray-500"
                        >
                          Voltar
                        </button>
                    </div>
                </div>
            </div>
        </div>
    )
}
