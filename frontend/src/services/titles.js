import http from "./http";

export const listTitles = async () => (await http.get("/finance/expenses")).data;
export const getTitle = async (id) => (await http.get(`/finance/expenses/${id}`)).data;
export const createTitle = async (payload) => (await http.post("/finance/expenses", payload)).data;
export const updateTitle = async (id, payload) => (await http.put(`/finance/expenses/${id}`, payload)).data;
export const deleteTitle = async (id) => (await http.delete(`/finance/expenses/${id}`)).data;
