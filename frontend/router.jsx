import { Route, Routes } from "react-router-dom";
import { Pages } from "./src";

export function Router (){
    return (
        <Routes>
            <Route path="/" element={<Pages.Login/>}></Route>
            <Route path="/inicio" element={<Pages.Inicio/>}></Route>


            <Route path="/inventario" element={<Pages.Inventario/>}></Route>
            <Route path="/cadastro-inventario" element={<Pages.CadastroInventario/>}></Route>
            <Route path="/inventario/editar/:id" element={<Pages.EditarInventario/>}></Route>


            <Route path="/inventario/:inventoryId/itens" element={<Pages.ItensInventario/>}></Route>
            <Route path="/inventario/:inventoryId/itens/novo" element={<Pages.CadastroItem/>}></Route>
            <Route path="/itens/:itemId/editar" element={<Pages.EditarItem/>}></Route>
            <Route path="/itens/:itemId" element={<Pages.DetalhesItem/>}></Route>



            <Route path="/ocorrencia" element={<Pages.Ocorrencia/>}></Route>
            <Route path="/cadastro-ocorrencia" element={<Pages.CadastroOcorrencia/>}></Route>
            <Route path="/ocorrencia/editar/:id" element={<Pages.EditarOcorrencia/>}></Route>
            <Route path="/ocorrencia/:id" element={<Pages.DetalhesOcorrencia/>}></Route>

            <Route path="/pessoa" element={<Pages.Pessoa/>}></Route>
            <Route path="/cadastro-pessoa" element={<Pages.CadastroPessoa/>}></Route>
            <Route path="/pessoa/editar/:tipo/:id" element={<Pages.EditarPessoa/>}></Route>
            <Route path="/pessoa/detalhes/:tipo/:id" element={<Pages.DetalhesPessoa/>}></Route>

            <Route path="/unidade" element={<Pages.Unidade/>}></Route>
            <Route path="/unidade/cadastro" element={<Pages.CadastroUnidade/>}></Route>
            <Route path="/unidade/editar/:id" element={<Pages.EditarUnidade/>}></Route>
            <Route path="/unidade/detalhes/:id" element={<Pages.DetalhesUnidade/>}></Route>

            <Route path="/titulos" element={<Pages.Titulos/>}></Route>
            <Route path="/cadastro-titulo" element={<Pages.CadastroTitulo/>}></Route>
            <Route path="/editar-titulo/:id" element={<Pages.EditarTitulo/>}></Route>
            <Route path="/titulo/detalhes/:id" element={<Pages.DetalhesTitulo/>}></Route>
        </Routes>
    )
}