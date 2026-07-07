import http from "./http";

export const listUnits = async () => (await http.get("/units")).data;
export const getUnit = async (id) => (await http.get(`/units/${id}`)).data;
export const createUnit = async (payload) => (await http.post("/units", payload)).data;
export const updateUnit = async (id, payload) => (await http.put(`/units/${id}`, payload)).data;
export const deleteUnit = async (id) => (await http.delete(`/units/${id}`)).data;
