// Em frontend/src/pages/inicio.jsx

import { useEffect, useState } from "react";
import NavBar from "../components/navbar";
import {
  PieChart,
  Pie,
  Cell,
  BarChart,
  Bar,
  XAxis,
  YAxis,
  CartesianGrid,
  Tooltip,
  ResponsiveContainer,
  Legend,
} from "recharts";
import { loadDashboard } from "../services/dashboard";
import { formatCurrency } from "../utils/format"; 



function KpiCard({ titulo, valor, emoji }) {
  return (
    <div className="bg-white rounded-lg shadow-lg p-6 flex items-center gap-4">
      <div className="text-4xl">{emoji}</div>
      <div>
        <p className="text-2xl font-bold text-slate-700">{valor}</p>
        <p className="text-gray-500 text-sm">{titulo}</p>
      </div>
    </div>
  );
}

function ChartContainer({ titulo, children }) {
  return (
    <div className="bg-white rounded-lg shadow-lg p-6 h-[400px] flex flex-col">
      <h2 className="text-slate-600 font-bold mb-4 text-lg">{titulo}</h2>
      <div className="flex-1 w-full h-full">{children}</div>
    </div>
  );
}

export default function Inicio() {
  const [loading, setLoading] = useState(true);
  const [stats, setStats] = useState({
    totalResidentes: 0,
    ocorrenciasAbertas: 0,
    aReceber: 0,
    aPagar: 0,
    ocorrenciasPorTipo: [],
    unidadesPorSituacao: [],
    alertasInventario: [],
    despesasPorTipo: [], 
  });

  const COLORS_TIPO = ["#50C4C9", "#FFBB28", "#FF8042"];
  const COLORS_UNIDADE = ["#289FB7", "#50C4C9", "#B2EBF2", "#80DEEA", "#0097A7", "#006064"];

  useEffect(() => {
    async function fetchDashboardData() {
      setLoading(true);
      try {
        const dashboard = await loadDashboard();
        setStats(dashboard);

      } catch (error) {
        console.error("Falha ao carregar dados do dashboard:", error);
        alert("Não foi possível carregar os dados do dashboard.");
      } finally {
        setLoading(false);
      }
    }

    fetchDashboardData();
  }, []);

  return (
    <div className="min-h-screen w-full flex flex-col bg-[#f1fdff]">
      <NavBar />
      
      <div className="flex-1 flex flex-col items-center justify-start p-10 w-full">
        <div className="w-full max-w-7xl flex flex-col gap-8">
          
          <h1 className="text-slate-700 font-bold text-3xl">Dashboard</h1>

          {loading ? (
             <p className="text-gray-500 text-center">Carregando dados...</p>
          ) : (
            <>
              
              <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-4 gap-6">
                <KpiCard titulo="Total de Residentes" valor={stats.totalResidentes} emoji="🏠"/>
                <KpiCard titulo="Ocorrências Abertas" valor={stats.ocorrenciasAbertas} emoji="⚠️"/>
                <KpiCard titulo="Contas a Receber (Mês)" valor={formatCurrency(stats.aReceber)} emoji="💰"/>
                <KpiCard titulo="Contas a Pagar (Mês)" valor={formatCurrency(stats.aPagar)} emoji="💸"/>
              </div>

             
              <div className="grid grid-cols-1 lg:grid-cols-2 gap-6">
                <ChartContainer titulo="Ocorrências por Tipo">
                  <ResponsiveContainer width="100%" height="100%">
                    <PieChart>
                      <Pie data={stats.ocorrenciasPorTipo} dataKey="value" nameKey="name" cx="50%" cy="50%" outerRadius={120} label>
                        {stats.ocorrenciasPorTipo.map((entry, index) => (
                          <Cell key={`cell-${index}`} fill={COLORS_TIPO[index % COLORS_TIPO.length]} />
                        ))}
                      </Pie>
                      <Tooltip />
                      <Legend />
                    </PieChart>
                  </ResponsiveContainer>
                </ChartContainer>

                <ChartContainer titulo="Situação das Unidades">
                  <ResponsiveContainer width="100%" height="100%">
                    <PieChart>
                      <Pie data={stats.unidadesPorSituacao} dataKey="value" nameKey="name" cx="50%" cy="50%" outerRadius={120} label>
                        {stats.unidadesPorSituacao.map((entry, index) => (
                          <Cell key={`cell-${index}`} fill={COLORS_UNIDADE[index % COLORS_UNIDADE.length]} />
                        ))}
                      </Pie>
                      <Tooltip />
                      <Legend />
                    </PieChart>
                  </ResponsiveContainer>
                </ChartContainer>
              </div>

             
              <div className="grid grid-cols-1 lg:grid-cols-3 gap-6">
                
              
                <div className="lg:col-span-2">
                  <ChartContainer titulo="Despesas por Tipo (Títulos Pagos)">
                    <ResponsiveContainer width="100%" height="100%">
                      <BarChart data={stats.despesasPorTipo}>
                        <CartesianGrid strokeDasharray="3 3" />
                        <XAxis dataKey="name" />
                        <YAxis />
                        <Tooltip formatter={(value) => formatCurrency(value)} />
                        <Legend />
                        <Bar dataKey="value" name="Total Pago" fill="#FF8042" />
                      </BarChart>
                    </ResponsiveContainer>
                  </ChartContainer>
                </div>

                
                <div className="bg-white rounded-lg shadow-lg p-6">
                  <h2 className="text-slate-600 font-bold mb-4 text-lg">Alertas de Inventário</h2>
                  {stats.alertasInventario.length === 0 ? (
                    <p className="text-gray-500 text-center">Nenhum alerta de inventário.</p>
                  ) : (
                    <ul className="flex flex-col gap-3">
                      {stats.alertasInventario.map((item) => (
                        <li key={item.id} className="flex justify-between items-center bg-gray-50 border border-gray-200 rounded-md p-3">
                          <span>{item.name}</span>
                          <span className={`px-3 py-1 rounded-md text-sm font-medium ${
                              item.situation === "AVARIADO" || item.situation === "RUIM"
                                ? "bg-red-100 text-red-700"
                                : "bg-yellow-100 text-yellow-700"
                            }`}
                          >
                            {item.situation}
                          </span>
                        </li>
                      ))}
                    </ul>
                  )}
                </div>
              </div>
            </>
          )}
        </div>
      </div>
    </div>
  );
}
