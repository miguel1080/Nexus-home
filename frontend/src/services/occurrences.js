import http from "./http";

export const listOccurrences = async () => (await http.get("/occurrences")).data;
export const getOccurrence = async (id) => (await http.get(`/occurrences/${id}`)).data;
export const createOccurrence = async (payload) => (await http.post("/occurrences", payload)).data;
export const updateOccurrence = async (id, payload) => (await http.put(`/occurrences/${id}`, payload)).data;
export const deleteOccurrence = async (id) => (await http.delete(`/occurrences/${id}`)).data;
