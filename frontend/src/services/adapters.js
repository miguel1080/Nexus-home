import { parseDecimal, parseInteger } from "../utils/format";

const DEFAULTS = {
  CONDOMINIUM_ID: 1,
  UNIT_TYPE: "RESIDENCIAL",
  UNIT_PERMILLAGE: 0,
  UNIT_CODE_PREFIX: "U",
  EXPENSE_BUDGET_ID: 1,
  EXPENSE_CATEGORY_ID: 1,
  ACTIVE: true,
};

function toCents(value) {
  if (value === undefined || value === null || value === "") return 0;
  return Math.round(Number(value) * 100);
}

function fromCents(value) {
  if (value === undefined || value === null) return 0;
  return Number(value) / 100;
}

function buildUnitCode(num) {
  const n = num ?? "S_N";
  return `${DEFAULTS.UNIT_CODE_PREFIX}-${n}`;
}

export function adaptUnitToBackend(formData) {
  return {
    code: buildUnitCode(formData.num),
    num: parseInteger(formData.num),
    street: formData.street || "",
    block: formData.block || "BLOCO_A",
    situation: formData.situation || "MORADIA",
    permillage: DEFAULTS.UNIT_PERMILLAGE,
    active: DEFAULTS.ACTIVE,
    type: DEFAULTS.UNIT_TYPE,
    condominiumId: parseInteger(formData.condominiumId) ?? DEFAULTS.CONDOMINIUM_ID,
    residentId: formData.resident ? parseInteger(formData.resident) : null,
  };
}

export function adaptUnitResponse(unit) {
  if (!unit) return unit;
  return {
    ...unit,
    resident: unit.residentId
      ? {
          id: unit.residentId,
          person: {
            name: unit.residentName,
            cpf: unit.residentCpf,
          },
        }
      : null,
  };
}

export function adaptUnitToForm(unit) {
  if (!unit) return unit;
  return {
    ...unit,
    resident: unit.residentId ?? "",
  };
}

export function adaptPersonToBackend(formData) {
  return {
    name: formData.name || "",
    email: formData.email || "",
    cpf: formData.cpf || "",
    dateOfBirth: formData.date || null,
  };
}

export function adaptResidentToBackend(personId) {
  return { personId: parseInteger(personId) };
}

export function adaptEmployeeToBackend(personId, formData) {
  return {
    personId: parseInteger(personId),
    function: formData.function || "OUTRO",
    wage: parseDecimal(formData.wage) ?? 0,
    description: formData.description || "",
  };
}

export function adaptDependentToBackend(personId, formData) {
  return {
    residentId: parseInteger(formData.residentId),
    personId: parseInteger(personId),
    classification: formData.classification || "OUTRO",
  };
}

export function adaptResidentResponse(resident) {
  if (!resident) return resident;
  return {
    ...resident,
    person: {
      id: resident.personId,
      name: resident.personName,
      cpf: resident.personCpf,
      email: resident.personEmail,
      date: null,
    },
  };
}

export function adaptEmployeeResponse(employee) {
  if (!employee) return employee;
  return {
    ...employee,
    person: {
      id: employee.personId,
      name: employee.personName,
    },
  };
}

export function adaptDependentResponse(dependent) {
  if (!dependent) return dependent;
  return {
    ...dependent,
    person: {
      id: dependent.personId,
      name: dependent.personName,
    },
    resident: dependent.residentId ? { id: dependent.residentId } : null,
  };
}

export function adaptPersonToForm(person) {
  if (!person) return person;
  return {
    ...person,
    date: person.dateOfBirth,
  };
}

export function adaptTitleToBackend(formData) {
  return {
    budgetId: parseInteger(formData.budgetId) ?? DEFAULTS.EXPENSE_BUDGET_ID,
    categoryId: parseInteger(formData.categoryId) ?? DEFAULTS.EXPENSE_CATEGORY_ID,
    description: formData.description || "",
    amountCents: toCents(formData.value),
    expenseDate: formData.vality || null,
  };
}

export function adaptTitleResponse(expense) {
  if (!expense) return expense;
  return {
    id: expense.id,
    description: expense.description,
    value: fromCents(expense.amountCents),
    vality: expense.expenseDate,
    situation: "A_PAGAR",
    type: expense.categoryName || "DESPESA",
  };
}

export function adaptTitleToForm(expense) {
  if (!expense) return expense;
  return {
    ...expense,
    value: fromCents(expense.amountCents),
    vality: expense.expenseDate,
  };
}

export function adaptOccurrenceToBackend(formData) {
  return {
    name: formData.name || "",
    description: formData.description || "",
    vality: formData.vality || null,
    type: formData.type || "LEVE",
  };
}

export function adaptOccurrenceResponse(occurrence) {
  return occurrence;
}

export function adaptInventoryToBackend(formData) {
  return {
    name: formData.name || "",
    type: formData.type || "CONSUMIVEIS",
  };
}

export function adaptInventoryResponse(inventory) {
  return inventory;
}

export function adaptInventoryItemToBackend(formData, inventoryId) {
  return {
    name: formData.name || "",
    description: formData.description || "",
    quantity: parseInteger(formData.quantity) ?? 0,
    value: parseDecimal(formData.value) ?? 0,
    situation: formData.situation || "BOM",
    inventoryId: parseInteger(inventoryId) ?? parseInteger(formData.inventoryId),
  };
}

export function adaptInventoryItemResponse(item) {
  if (!item) return item;
  return {
    ...item,
    inventory: item.inventoryId
      ? { id: item.inventoryId, name: item.inventoryName }
      : null,
  };
}

export function adaptInventoryItemToForm(item) {
  if (!item) return item;
  return item;
}

export function adaptListResponse(list, adapter) {
  if (!Array.isArray(list)) return [];
  return list.map(adapter);
}
