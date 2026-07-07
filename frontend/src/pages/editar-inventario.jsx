
import { useForm } from "react-hook-form"

import { useNavigate, useParams } from "react-router-dom"
import { useEffect } from "react"
import Input from "../components/input"
import NavBar from "../components/navbar"
import TituloInput from "../components/titulo_input"
import { getInventory, updateInventory } from "../services/inventories"
import { adaptInventoryResponse, adaptInventoryToBackend } from "../services/adapters"

export default function EditarInventario() {


    const { register, handleSubmit, reset } = useForm()
    const navigate = useNavigate()
    const { id } = useParams()


    useEffect(() => {
        getInventory(id)
            .then(data => {
                reset(adaptInventoryResponse(data))
            })
            .catch(err => {
                console.error("Erro ao buscar dados do inventário:", err)
                alert("Não foi possível carregar os dados para edição.")
                navigate('/inventario')
            })
    }, [id, reset, navigate])


    function atualizarInventario(data) {

        const payload = adaptInventoryToBackend(data)


        updateInventory(id, payload)
            .then(res => {
                console.log("Inventário atualizado:", res.data)
                alert("Inventário atualizado com sucesso!")
                navigate('/inventario');
            })
            .catch(err => {
                console.error("Erro ao atualizar inventário:", err)
                alert("Erro ao atualizar inventário.")
            })
    }

    return (
        <div className='h-screen w-full flex flex-col bg-[#f1fdff]'>
            <NavBar />

            <div className="flex-1 flex justify-center items-start p-10">
               
                <form 
                    onSubmit={handleSubmit(atualizarInventario)} 
                    className="bg-white w-full max-w-2xl rounded-lg shadow-xl p-10 flex flex-col"
                >
                    
                    <h1 className="text-slate-600 font-bold text-[1.8rem] mb-6">
                        Editar Inventário
                    </h1>
                    
                    <div className="flex flex-col gap-6">
                        <label htmlFor="nome" className="flex flex-col gap-2">
                            <TituloInput>Nome do Inventário</TituloInput>
                           
                           <Input {...register("name")} type="text" id="name" name="name" required />
                        </label>

                        <label htmlFor="tipo" className="flex flex-col gap-2">
                            <TituloInput>Tipo</TituloInput>
                            <select 
                                {...register("type")} 
                                id="type" 
                                name="type" 
                                className="border border-slate-600 rounded-lg p-3"
                                required
                            >
                                <option value="" disabled>Selecione o tipo</option>
                                <option value="CONSUMIVEIS">Consumíveis</option>
                                <option value="RECORRENTES">Recorrentes</option>
                                <option value="BENS_DURAVEIS">Bens Duráveis</option>
                            </select>
                        </label>
                    </div>

                    <div className="flex justify-end gap-4 mt-8">
                         <button 
                            type="button"
                            onClick={() => navigate('/inventario')}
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
