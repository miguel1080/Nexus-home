
import { useForm } from "react-hook-form"
import { useNavigate, useParams } from "react-router-dom"
import Input from "../components/input"
import NavBar from "../components/navbar"
import TituloInput from "../components/titulo_input"
import Api from "../api"

export default function CadastroItem() {
    
    const { register, handleSubmit, reset } = useForm()
    const navigate = useNavigate()
    
    const { inventoryId } = useParams() 

    function cadastrarItem(data) {
        
       
        const item = {
            name: data.name,
            description: data.description,
            quantity: parseInt(data.quantity), 
            value: parseFloat(data.value),     
            situation: data.situation,       
            
          
            inventory: {
                id: parseInt(inventoryId) 
            }
        }

        
        Api.post('/inventarios/itens', item)
            .then(res => {
                console.log("Item criado:", res.data)
                alert("Item cadastrado com sucesso!")
                reset()
                
                navigate(`/inventario/${inventoryId}/itens`) 
            })
            .catch(err => {
                console.error("Erro ao cadastrar item:", err)
                alert("Erro ao cadastrar item.")
            })
    }

    return (
        <div className='h-screen w-full flex flex-col bg-[#f1fdff]'>
            <NavBar />

            <div className="flex-1 flex justify-center items-start p-10">
                
                <form 
                    onSubmit={handleSubmit(cadastrarItem)} 
                    className="bg-white w-full max-w-2xl rounded-lg shadow-xl p-10 flex flex-col"
                >
                    <h1 className="text-slate-600 font-bold text-[1.8rem] mb-6">Cadastrar Novo Item</h1>
                  
                    <label htmlFor="name" className="flex flex-col gap-2 mb-4">
                        <TituloInput>Nome do Item</TituloInput>
                        <Input {...register("name")} type="text" id="name" name="name" placeholder="Ex: Cadeira de escritório" required />
                    </label>

                
                     <label htmlFor="description" className="flex flex-col gap-2 mb-4">
                        <TituloInput>Descrição</TituloInput>
                        <Input {...register("description")} type="text" id="description" name="description" placeholder="Ex: Cadeira giratória, cor preta, com braços" />
                    </label>

                    <div className="grid grid-cols-2 gap-6 mb-4">
                        <label htmlFor="quantity" className="flex flex-col gap-2">
                            <TituloInput>Quantidade</TituloInput>
                            <Input {...register("quantity")} type="number" id="quantity" name="quantity" defaultValue={1} required />
                        </label>
                        <label htmlFor="value" className="flex flex-col gap-2">
                            <TituloInput>Valor (R$)</TituloInput>
                            <Input {...register("value")} type="number" step="0.01" id="value" name="value" placeholder="Ex: 250.50" />
                        </label>
                    </div>

                    
                    <label htmlFor="situation" className="flex flex-col gap-2 mb-6">
                        <TituloInput>Situação</TituloInput>
                        <select 
                            {...register("situation")} 
                            id="situation" 
                            name="situation" 
                            className="border border-slate-600 rounded-lg p-3"
                            defaultValue=""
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
                            Cadastrar Item
                        </button>
                    </div>
                </form>
            </div>
        </div>
    )
}