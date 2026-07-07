import { listResidents, listEmployees, listDependents } from "./people";
import { listOccurrences } from "./occurrences";
import { listTitles } from "./titles";
import { listUnits } from "./units";
import { listInventoryItems } from "./inventories";
import {
  adaptDependentResponse,
  adaptEmployeeResponse,
  adaptInventoryItemResponse,
  adaptOccurrenceResponse,
  adaptResidentResponse,
  adaptTitleResponse,
  adaptUnitResponse,
} from "./adapters";

function toCents(value) {
  return Math.round(Number(value || 0) * 100);
}

function toReais(value) {
  return Number(value || 0) / 100;
}

export async function loadDashboard() {
  const [residents, occurrences, titles, units, items, employees, dependents] = await Promise.all([
    listResidents(),
    listOccurrences(),
    listTitles(),
    listUnits(),
    listInventoryItems(),
    listEmployeesSafe(),
    listDependentsSafe(),
  ]);

  const residentsList = (Array.isArray(residents) ? residents : residents?.content || []).map(adaptResidentResponse);
  const dependentsList = (Array.isArray(dependents) ? dependents : dependents?.content || []).map(adaptDependentResponse);
  const employeesList = (Array.isArray(employees) ? employees : employees?.content || []).map(adaptEmployeeResponse);
  const occurrencesList = (Array.isArray(occurrences) ? occurrences : occurrences?.content || []).map(adaptOccurrenceResponse);
  const titlesList = (Array.isArray(titles) ? titles : titles?.content || []).map(adaptTitleResponse);
  const unitsList = (Array.isArray(units) ? units : units?.content || []).map(adaptUnitResponse);
  const itemsList = (Array.isArray(items) ? items : items?.content || []).map(adaptInventoryItemResponse);

  const aReceber = titlesList.filter((t) => t.situation === "A_RECEBER").reduce((sum, t) => sum + toCents(t.value), 0) / 100;
  const aPagar = titlesList.filter((t) => t.situation === "A_PAGAR").reduce((sum, t) => sum + toCents(t.value), 0) / 100;

  const despesasMap = new Map();
  titlesList.filter((t) => t.situation === "PAGO").forEach((t) => {
    const tipo = t.type;
    despesasMap.set(tipo, (despesasMap.get(tipo) || 0) + toCents(t.value));
  });

  const unidadesMap = new Map();
  unitsList.forEach((unit) => {
    unidadesMap.set(unit.situation, (unidadesMap.get(unit.situation) || 0) + 1);
  });

  return {
    totalResidentes: residentsList.length,
    ocorrenciasAbertas: occurrencesList.length,
    aReceber,
    aPagar,
    ocorrenciasPorTipo: [
      { name: "Leve", value: occurrencesList.filter((o) => o.type === "LEVE").length },
      { name: "Grave", value: occurrencesList.filter((o) => o.type === "GRAVE").length },
      { name: "Crítica", value: occurrencesList.filter((o) => o.type === "CRITICA").length },
    ].filter((item) => item.value > 0),
    unidadesPorSituacao: Array.from(unidadesMap, ([name, value]) => ({ name, value })),
    alertasInventario: itemsList.filter((i) => i.situation === "AVARIADO" || i.situation === "EM_MANUTENÇÃO" || i.situation === "RUIM"),
    despesasPorTipo: Array.from(despesasMap, ([name, value]) => ({ name, value: toReais(value) })),
    employees: employeesList,
    dependents: dependentsList,
  };
}

async function listEmployeesSafe() {
  try {
    return await listEmployees();
  } catch {
    return [];
  }
}

async function listDependentsSafe() {
  try {
    return await listDependents();
  } catch {
    return [];
  }
}
