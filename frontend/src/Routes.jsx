import { Route, Routes } from "react-router-dom";
import { Pages } from "./index";

export function Router() {
  return (
    <Routes>
      <Route path="/" element={<Pages.Login />} />
      <Route path="/inicio" element={<Pages.Inicio />} />

      <Route path="/inventario" element={<Pages.Inventario />} />
      <Route
        path="/cadastro-inventario"
        element={<Pages.CadastroInventario />}
      />
      <Route
        path="/inventario/editar/:id"
        element={<Pages.EditarInventario />}
      />

      <Route
        path="/inventario/:inventoryId/itens"
        element={<Pages.ItensInventario />}
      />
      <Route
        path="/inventario/:inventoryId/itens/novo"
        element={<Pages.CadastroItem />}
      />
      <Route
        path="/itens/:itemId/editar"
        element={<Pages.EditarItem />}
      />
      <Route path="/itens/:itemId" element={<Pages.DetalhesItem />} />

      <Route path="/ocorrencia" element={<Pages.Ocorrencia />} />
      <Route
        path="/cadastro-ocorrencia"
        element={<Pages.CadastroOcorrencia />}
      />
      <Route
        path="/ocorrencia/editar/:id"
        element={<Pages.EditarOcorrencia />}
      />
      <Route
        path="/ocorrencia/:id"
        element={<Pages.DetalhesOcorrencia />}
      />

      <Route path="/pessoa" element={<Pages.Pessoa />} />
      <Route
        path="/cadastro-pessoa"
        element={<Pages.CadastroPessoa />}
      />
      <Route
        path="/pessoa/editar/:tipo/:id"
        element={<Pages.EditarPessoa />}
      />
      <Route
        path="/pessoa/detalhes/:tipo/:id"
        element={<Pages.DetalhesPessoa />}
      />

      <Route path="/unidade" element={<Pages.Unidade />} />
      <Route
        path="/unidade/cadastro"
        element={<Pages.CadastroUnidade />}
      />
      <Route
        path="/unidade/editar/:id"
        element={<Pages.EditarUnidade />}
      />
      <Route
        path="/unidade/detalhes/:id"
        element={<Pages.DetalhesUnidade />}
      />

      <Route path="/titulos" element={<Pages.Titulos />} />
      <Route
        path="/cadastro-titulo"
        element={<Pages.CadastroTitulo />}
      />
      <Route
        path="/editar-titulo/:id"
        element={<Pages.EditarTitulo />}
      />
      <Route
        path="/titulo/detalhes/:id"
        element={<Pages.DetalhesTitulo />}
      />

      </Routes>
  );
}