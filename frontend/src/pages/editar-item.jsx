
import { useForm } from "react-hook-form"

import { useNavigate, useParams } from "react-router-dom"
import { useEffect, useState } from "react" 
import Input from "../components/input"
import NavBar from "../components/navbar"
import TituloInput from "../components/titulo_input"
import Api from "../api"

export default function EditarItem() {
    
    const { register, handleSubmit, reset } = useForm()
    const navigate = useNavigate()
   
    const { itemId } = useParams() 
    
    
    const [inventoryId, setInventoryId] = useState(null)

  
    useEffect(() => {
        
        Api.get(`/inventarios/itens/${itemId}`)
            .then(res => {
               
                reset(res.data) 
              
                setInventoryId(res.data.inventory.id) 
            })
            .catch(err => {
                console.error("Erro ao buscar dados do item:", err)
                alert("Não foi possível carregar o item para edição.")
                navigate(-1) 
            })
    }, [itemId, reset, navigate]) 


    function atualizarItem(data) {
        
       
        const itemAtualizado = {
            id: parseInt(itemId), 
            name: data.name,
            description: data.description,
            quantity: parseInt(data.quantity),
            value: parseFloat(data.value),
            situation: data.situation,
            
          
            inventory: {
                id: parseInt(inventoryId)
            }
        }

        
        Api.put('/inventarios/itens', itemAtualizado)
            .then(res => {
                console.log("Item atualizado:", res.data)
                alert("Item atualizado com sucesso!")
                
                window.location.href = `/inventario/${inventoryId}/itens`; 
            })
            .catch(err => {
                console.error("Erro ao atualizar item:", err)
                alert("Erro ao atualizar item.")
            })
    }

    return (
        <div className='h-screen w-full flex flex-col bg-[#f1fdff]'>
            <NavBar />

            <div className="flex-1 flex justify-center items-start p-10">
                <form 
                    onSubmit={handleSubmit(atualizarItem)} 
                    className="bg-white w-full max-w-2xl rounded-lg shadow-xl p-10 flex flex-col"
                >
                    <h1 className="text-slate-600 font-bold text-[1.8rem] mb-6">Editar Item</h1>
                    
                    
                    <label htmlFor="name" className="flex flex-col gap-2 mb-4">
                        <TituloInput>Nome do Item</TituloInput>
                        <Input {...register("name")} type="text" id="name" name="name" required />
                    </label>

                   
                     <label htmlFor="description" className="flex flex-col gap-2 mb-4">
                        <TituloInput>Descrição</TituloInput>
                        <Input {...register("description")} type="text" id="description" name="description" />
                    </label>

                   
                    <div className="grid grid-cols-2 gap-6 mb-4">
                        <label htmlFor="quantity" className="flex flex-col gap-2">
                            <TituloInput>Quantidade</TituloInput>
                            <Input {...register("quantity")} type="number" id="quantity" name="quantity" required />
                        </label>
                        <label htmlFor="value" className="flex flex-col gap-2">
                            <TituloInput>Valor (R$)</TituloInput>
                            <Input {...register("value")} type="number" step="0.01" id="value" name="value" />
                        </label>
                    </div>

                    
                    <label htmlFor="situation" className="flex flex-col gap-2 mb-6">
                        <TituloInput>Situação</TituloInput>
                        <select 
                            {...register("situation")} 
                            id="situation" 
                            name="situation" 
                            className="border border-slate-600 rounded-lg p-3"
                            required
                        >
                            <option value="" disabled>Selecione a situação</option>
                            <option value="BOM">Bom</option>
                            <option value="EXCELENTE">Excelente</option>
                            <option value="RUIM">Ruim</option>
                            <option value="AVARIADO">Avariado</option>
                            <option value="EM_MANUTENÇÃO">Em Manutenção</option>
                        </select>
                    </label>

                   
                    <div className="flex justify-end gap-4 mt-8">
                         <button 
                            type="button" 
                            onClick={() => navigate(`/inventario/${inventoryId}/itens`)} 
                            className="h-10 w-40 bg-gray-400 rounded-lg text-white font-bold cursor-pointer hover:bg-gray-500"
                        >
                            Cancelar
                        </button>
                        <button 
                            type="submit"
                            className="h-10 w-40 bg-[#289FB7] rounded-lg text-white font-bold cursor-pointer hover:bg-[#2890a5]"
                        >
                            Salvar Alterações
                        </button>
                    </div>
                </form>
            </div>
        </div>
    )
}