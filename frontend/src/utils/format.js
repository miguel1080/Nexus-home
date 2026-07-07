export function formatCurrency(value) {
  return new Intl.NumberFormat("pt-BR", {
    style: "currency",
    currency: "BRL",
  }).format(Number(value || 0));
}

export function parseDecimal(value) {
  if (value === undefined || value === null || value === "") return undefined;
  const parsed = Number(value);
  return Number.isNaN(parsed) ? undefined : parsed;
}

export function parseInteger(value) {
  if (value === undefined || value === null || value === "") return undefined;
  const parsed = Number.parseInt(value, 10);
  return Number.isNaN(parsed) ? undefined : parsed;
}

export function formatDateISO(value) {
  if (!value) return "";
  return String(value).split("T")[0];
}

export function formatDateBR(value) {
  if (!value) return "Não informada";
  const [year, month, day] = String(value).split("T")[0].split("-");
  if (!year || !month || !day) return "Não informada";
  return `${day}/${month}/${year}`;
}
